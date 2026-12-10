package com.yatracoders.dao;

import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.Payment;
import com.yatracoders.model.PaymentStatus;

import java.util.ArrayList;
import java.util.List;

public class PaymentDao {

    private static final String COLLECTION = "payments";

    private final Firestore db;

    public PaymentDao() {
        db = FirebaseConfig.getFirebaseStore();
    }

    // =========================================================
    // CREATE PAYMENT
    // =========================================================

    public boolean createPayment(Payment payment) {

        try {

            if (payment == null) {
                return false;
            }

            DocumentReference ref =
                    db.collection(COLLECTION).document();

            payment.setPaymentId(ref.getId());

            if (payment.getCreatedAt() == 0) {
                payment.setCreatedAt(
                        System.currentTimeMillis()
                );
            }

            ref.set(payment).get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    public List<Payment> getAllPayments() {
        List<Payment> payments = new ArrayList<>();
        try {
            QuerySnapshot result = db.collection(COLLECTION).get().get();
            for (DocumentSnapshot document : result.getDocuments()) {
                Payment payment = document.toObject(Payment.class);
                if (payment != null) payments.add(payment);
            }
        } catch (Exception e) { e.printStackTrace(); }
        payments.sort((a,b) -> Long.compare(b.getCreatedAt(), a.getCreatedAt()));
        return payments;
    }

    // =========================================================
    // GET BY ID
    // =========================================================

    public Payment getById(String paymentId) {

        try {

            if (blank(paymentId)) {
                return null;
            }

            DocumentSnapshot snapshot =
                    db.collection(COLLECTION)
                      .document(paymentId.trim())
                      .get()
                      .get();

            if (!snapshot.exists()) {
                return null;
            }

            return snapshot.toObject(Payment.class);

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    // =========================================================
    // GET PAYER PAYMENTS
    // =========================================================

    public List<Payment> getByPayerId(String payerId) {

        List<Payment> payments =
                new ArrayList<>();

        try {

            if (blank(payerId)) {
                return payments;
            }

            QuerySnapshot result =
                    db.collection(COLLECTION)
                      .whereEqualTo(
                              "payerId",
                              payerId.trim()
                      )
                      .get()
                      .get();

            for (DocumentSnapshot document
                    : result.getDocuments()) {

                Payment payment =
                        document.toObject(Payment.class);

                if (payment != null) {
                    payments.add(payment);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        payments.sort(
                (a, b) ->
                        Long.compare(
                                b.getCreatedAt(),
                                a.getCreatedAt()
                        )
        );

        return payments;
    }

    // =========================================================
    // GET RECEIVER PAYMENTS
    // =========================================================

    public List<Payment> getByReceiverId(String receiverId) {

        List<Payment> payments =
                new ArrayList<>();

        try {

            if (blank(receiverId)) {
                return payments;
            }

            QuerySnapshot result =
                    db.collection(COLLECTION)
                      .whereEqualTo(
                              "receiverId",
                              receiverId.trim()
                      )
                      .get()
                      .get();

            for (DocumentSnapshot document
                    : result.getDocuments()) {

                Payment payment =
                        document.toObject(Payment.class);

                if (payment != null) {
                    payments.add(payment);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        payments.sort(
                (a, b) ->
                        Long.compare(
                                b.getCreatedAt(),
                                a.getCreatedAt()
                        )
        );

        return payments;
    }

    // =========================================================
    // GET BY REFERENCE ID
    // =========================================================

    public List<Payment> getByReferenceId(
            String referenceId
    ) {

        List<Payment> payments =
                new ArrayList<>();

        try {

            if (blank(referenceId)) {
                return payments;
            }

            QuerySnapshot result =
                    db.collection(COLLECTION)
                      .whereEqualTo(
                              "referenceId",
                              referenceId.trim()
                      )
                      .get()
                      .get();

            for (DocumentSnapshot document
                    : result.getDocuments()) {

                Payment payment =
                        document.toObject(Payment.class);

                if (payment != null) {
                    payments.add(payment);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return payments;
    }

    // =========================================================
    // UPDATE STATUS
    // =========================================================

    public boolean updateStatus(
            String paymentId,
            PaymentStatus status
    ) {

        try {

            if (blank(paymentId) || status == null) {
                return false;
            }

            db.collection(COLLECTION)
              .document(paymentId.trim())
              .update(
                      "status",
                      status,
                      "paidAt",
                      status == PaymentStatus.SUCCESS
                              ? System.currentTimeMillis()
                              : 0L
              )
              .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // =========================================================
    // DELETE
    // =========================================================

    public boolean delete(String paymentId) {

        try {

            if (blank(paymentId)) {
                return false;
            }

            db.collection(COLLECTION)
              .document(paymentId.trim())
              .delete()
              .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // =========================================================
    // UTIL
    // =========================================================

    private boolean blank(String value) {

        return value == null
                || value.trim().isEmpty();
    }
}