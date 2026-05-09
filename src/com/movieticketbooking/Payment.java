package com.movieticketbooking;

import java.io.Serializable;

public class Payment implements Serializable {

    public enum PaymentMethod { CARD, UPI, WALLET }

    public enum PaymentStatus { SUCCESS, FAILED, PENDING }

    private PaymentMethod method;
    private PaymentStatus status;
    private double amount;
    private String transactionId;

    public Payment(PaymentMethod method, double amount) {
        this.method = method;
        this.amount = amount;
        this.status = PaymentStatus.PENDING;
        this.transactionId = "TXN" + System.currentTimeMillis();
    }

    public void process() {
        if (Math.random() < 0.9) {
            this.status = PaymentStatus.SUCCESS;
        } else {
            this.status = PaymentStatus.FAILED;
        }
    }

    public PaymentStatus getStatus() { return status; }
    public PaymentMethod getMethod() { return method; }
    public double getAmount() { return amount; }
    public String getTransactionId() { return transactionId; }

    @Override
    public String toString() {
        return String.format(
            "\n  Payment Method  : %s" +
            "\n  Amount Paid     : Rs. %.2f" +
            "\n  Transaction ID  : %s" +
            "\n  Status          : %s",
            method, amount, transactionId, status
        );
    }
}