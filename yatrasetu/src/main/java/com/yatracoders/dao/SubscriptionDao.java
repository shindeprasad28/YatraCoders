package com.yatracoders.dao;

import com.google.cloud.firestore.*;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.*;
import java.util.*;
import java.util.concurrent.TimeUnit;

public class SubscriptionDao {
    private final Firestore db = FirebaseConfig.getFirebaseStore();

    private CollectionReference c() {
        return db.collection("subscriptions");
    }

    public Subscription get(String uid) {
        try {
            DocumentSnapshot d = c().document(uid).get().get(20, TimeUnit.SECONDS);
            return d.exists() ? d.toObject(Subscription.class) : null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean save(Subscription s) {
        try {
            c().document(s.getUid()).set(s).get(20, TimeUnit.SECONDS);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Subscription> all() {
        List<Subscription> r = new ArrayList<>();
        try {
            for (DocumentSnapshot d : c().get().get(20, TimeUnit.SECONDS).getDocuments()) {
                Subscription s = d.toObject(Subscription.class);
                if (s != null)
                    r.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return r;
    }

    public boolean saveHistory(SubscriptionHistory h) {
        try {
            db.collection("subscriptionHistory").document(h.getId()).set(h).get(20, TimeUnit.SECONDS);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
