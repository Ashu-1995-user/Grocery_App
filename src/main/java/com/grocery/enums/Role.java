package com.grocery.enums;

public enum Role {
    SUPERADMIN("superadmin"),
    ADMIN("admin"),
    CUSTOMER("customer"),
    FINANCER("financer"),
    IT("it");

    private final String status;

    Role(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
