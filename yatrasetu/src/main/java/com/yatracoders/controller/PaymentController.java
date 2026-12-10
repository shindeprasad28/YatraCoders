package com.yatracoders.controller;

import com.yatracoders.dao.PaymentDao;
import com.yatracoders.model.LoggedInUser;
import com.yatracoders.model.Payment;
import com.yatracoders.model.PaymentStatus;
import com.yatracoders.model.PaymentType;
import com.yatracoders.model.UserRole;

import java.util.List;
import java.util.UUID;

public class PaymentController {

    private final PaymentDao paymentDao;

    public PaymentController() {
        paymentDao = new PaymentDao();
    }

    // =========================================================
    // CREATE SUCCESS PAYMENT
    // =========================================================

    public Payment createSuccessfulPayment(
            LoggedInUser payer,
            String receiverId,
            UserRole receiverRole,
            double amount,
            PaymentType paymentType,
            String referenceId,
            String paymentMethod
    ) throws Exception {

        if (payer == null) {
            throw new Exception(
                    "User session not found."
            );
        }

        if (blank(payer.getUid())) {
            throw new Exception(
                    "Payer UID is missing."
            );
        }

        if (blank(receiverId)) {
            throw new Exception(
                    "Receiver UID is missing."
            );
        }

        if (receiverRole == null) {
            throw new Exception(
                    "Receiver role is missing."
            );
        }

        if (amount <= 0) {
            throw new Exception(
                    "Invalid payment amount."
            );
        }

        if (paymentType == null) {
            throw new Exception(
                    "Payment type is required."
            );
        }

        if (blank(referenceId)) {
            throw new Exception(
                    "Reference ID is required."
            );
        }

        if (blank(paymentMethod)) {
            throw new Exception(
                    "Payment method is required."
            );
        }

        Payment payment =
                new Payment();

        payment.setPayerId(
                payer.getUid()
        );

        payment.setPayerRole(
                payer.getRole()
        );

        payment.setReceiverId(
                receiverId.trim()
        );

        payment.setReceiverRole(
                receiverRole
        );

        payment.setAmount(
                amount
        );

        payment.setPaymentType(
                paymentType
        );

        payment.setReferenceId(
                referenceId.trim()
        );

        payment.setPaymentMethod(
                paymentMethod.trim()
        );

        payment.setTransactionId(
                generateTransactionId()
        );

        payment.setStatus(
                PaymentStatus.SUCCESS
        );

        payment.setCreatedAt(
                System.currentTimeMillis()
        );

        payment.setPaidAt(
                System.currentTimeMillis()
        );

        boolean saved =
                paymentDao.createPayment(payment);

        if (!saved) {

            throw new Exception(
                    "Payment could not be saved."
            );
        }

        return payment;
    }

    // =========================================================
    // FAILED PAYMENT
    // =========================================================

    public Payment createFailedPayment(
            LoggedInUser payer,
            String receiverId,
            UserRole receiverRole,
            double amount,
            PaymentType paymentType,
            String referenceId,
            String paymentMethod
    ) throws Exception {

        if (payer == null) {
            throw new Exception(
                    "User session not found."
            );
        }

        Payment payment =
                new Payment();

        payment.setPayerId(
                payer.getUid()
        );

        payment.setPayerRole(
                payer.getRole()
        );

        payment.setReceiverId(
                receiverId
        );

        payment.setReceiverRole(
                receiverRole
        );

        payment.setAmount(
                amount
        );

        payment.setPaymentType(
                paymentType
        );

        payment.setReferenceId(
                referenceId
        );

        payment.setPaymentMethod(
                paymentMethod
        );

        payment.setTransactionId(
                generateTransactionId()
        );

        payment.setStatus(
                PaymentStatus.FAILED
        );

        boolean saved =
                paymentDao.createPayment(payment);

        if (!saved) {

            throw new Exception(
                    "Failed payment could not be saved."
            );
        }

        return payment;
    }

    // =========================================================
    // QUERIES
    // =========================================================

    public Payment getPaymentById(
            String paymentId
    ) {

        return paymentDao.getById(
                paymentId
        );
    }

    public List<Payment> getPaymentsByPayer(
            String payerId
    ) {

        return paymentDao.getByPayerId(
                payerId
        );
    }

    public List<Payment> getPaymentsByReceiver(
            String receiverId
    ) {

        return paymentDao.getByReceiverId(
                receiverId
        );
    }

    public List<Payment> getPaymentsByReference(
            String referenceId
    ) {

        return paymentDao.getByReferenceId(
                referenceId
        );
    }

    // =========================================================
    // UPDATE
    // =========================================================

    public boolean updateStatus(
            String paymentId,
            PaymentStatus status
    ) {

        return paymentDao.updateStatus(
                paymentId,
                status
        );
    }

    // =========================================================
    // TRANSACTION ID
    // =========================================================

    private String generateTransactionId() {

        return "TXN-"
                + System.currentTimeMillis()
                + "-"
                + UUID.randomUUID()
                         .toString()
                         .substring(0, 8)
                         .toUpperCase();
    }

    private boolean blank(String value) {

        return value == null
                || value.trim().isEmpty();
    }
}