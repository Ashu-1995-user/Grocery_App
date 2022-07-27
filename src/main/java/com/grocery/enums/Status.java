package com.grocery.enums;

public enum Status {
    ACTIVE("ACTIVE"),
    INACTIVE("INACTIVE"),
    APPLIED("APPLIED"),
    EXPIRED("EXPIRED"),
    DELETED("DELETED");

    private final String status;

    Status(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
