package com.yatracoders.dao;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.Timestamp;
import com.yatracoders.config.FirebaseConfig;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

/** Live Firebase analytics for the admin dashboard. */
public class AdminAnalyticsDao {
    private final Firestore db = FirebaseConfig.getFirebaseStore();

    public Map<String, Long> counts() {
        Map<String, Long> r = new LinkedHashMap<>();
        count(r,"Travelers","travelers"); count(r,"Organizers","organizers");
        count(r,"Partners","partners"); count(r,"Brands","brands");
        count(r,"Trips","trips"); count(r,"Products","brand_products");
        count(r,"Bookings","bookings"); count(r,"Subscriptions","subscriptions");
        count(r,"Payments","payments"); return r;
    }

    public Map<String, Long> subscriptionPlans() { return groupedCount("subscriptions","plan"); }
    public Map<String, Long> bookingStatuses() { return groupedCount("bookings","status"); }
    public Map<String, Long> tripStatuses() { return groupedCount("trips","status"); }

    /** Unique users grouped by their subscription plan. */
    public Map<String, Long> subscriptionPlanUsers() {
        Map<String, Set<String>> users = new LinkedHashMap<>();
        try {
            for (DocumentSnapshot d : db.collection("subscriptions").get().get().getDocuments()) {
                String plan = text(d,"plan"); if (plan.isEmpty()) plan="Unknown";
                String uid = firstText(d,"uid","userId","userID","travelerId","customerId");
                if (uid.isEmpty()) uid = d.getId();
                users.computeIfAbsent(plan,k->new LinkedHashSet<>()).add(uid);
            }
        } catch (Exception e) { }
        Map<String, Long> result = new LinkedHashMap<>();
        users.forEach((k,v)->result.put(k,(long)v.size()));
        return result;
    }

    /** Monthly payment earnings for the last six months. */
    public Map<String, Double> monthlyEarnings() {
        Map<YearMonth, Double> months = new LinkedHashMap<>();
        YearMonth now = YearMonth.now();
        for(int i=5;i>=0;i--) months.put(now.minusMonths(i),0.0);
        try {
            for(DocumentSnapshot d : db.collection("payments").get().get().getDocuments()) {
                Double amount = number(d,"amount","totalAmount","price","paymentAmount","paidAmount","value");
                if(amount == null) continue;
                Instant instant = date(d,"createdAt","timestamp","paymentDate","date","updatedAt");
                if(instant == null) continue;
                YearMonth ym = YearMonth.from(instant.atZone(ZoneId.systemDefault()));
                if(months.containsKey(ym)) months.put(ym, months.get(ym)+amount);
            }
        } catch(Exception e) { }
        Map<String,Double> result = new LinkedHashMap<>();
        DateTimeFormatter f=DateTimeFormatter.ofPattern("MMM yyyy");
        months.forEach((k,v)->result.put(k.format(f),v));
        return result;
    }

    private void count(Map<String,Long> out,String label,String collection){
        try { out.put(label,(long)db.collection(collection).get().get().size()); }
        catch(Exception e){ out.put(label,0L); }
    }
    private Map<String,Long> groupedCount(String collection,String field){
        Map<String,Long> out=new LinkedHashMap<>();
        try { for(DocumentSnapshot d:db.collection(collection).get().get().getDocuments()){
            String v=text(d,field); if(v.isEmpty())v="Unknown"; out.put(v,out.getOrDefault(v,0L)+1L);
        }} catch(Exception e){out.put("Unavailable",0L);} return out;
    }
    private String text(DocumentSnapshot d,String field){String v=d.getString(field);return v==null?"":v.trim();}
    private String firstText(DocumentSnapshot d,String... fields){for(String f:fields){String v=text(d,f);if(!v.isEmpty())return v;}return "";}
    private Double number(DocumentSnapshot d,String... fields){
        for(String f:fields){Object v=d.get(f); if(v instanceof Number)return ((Number)v).doubleValue(); if(v instanceof String)try{return Double.parseDouble((String)v);}catch(Exception ignored){}}
        return null;
    }
    private Instant date(DocumentSnapshot d,String... fields){
        for(String f:fields){Object v=d.get(f); if(v instanceof Timestamp)return ((Timestamp)v).toDate().toInstant(); if(v instanceof Date)return ((Date)v).toInstant(); if(v instanceof String)try{return Instant.parse((String)v);}catch(Exception ignored){}}
        return null;
    }
}
