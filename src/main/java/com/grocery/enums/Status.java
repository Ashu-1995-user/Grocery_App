package com.grocery.enums;

public enum Status {
    ACTIVE("ACTIVE"),
    INACTIVE("INACTIVE"),
    APPLIED("APPLIED"),
    EXPIRED("EXPIRED"),
    DELETED("DELETED"),
    ORDER_PLACED("ORDER_PLACED"),
    CONFIRMED("CONFIRMED"),
    ORDER_PROCESSED("ORDER_PROCESSED"),
    READY_TO_PICKUP("READY_TO_PICKUP"),
    DELIVERY_IN_PROGRESS("DELIVERY_IN_PROGRESS"),
    DELIVERED("DELIVERED"),
    CANCELLED("CANCELLED"),
    PENDING("PENDING"),
    PAYMENT_FAILED("PAYMENT_FAILED"),
    COMPLETED("COMPLETED"),
    NOT_DELIVERED("NOT_DELIVERED");


    private final String status;

    Status(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
