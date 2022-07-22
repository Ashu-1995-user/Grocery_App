package com.grocery.enums;

public enum IsNotification {
    DISABLE(0),
    ENABLE(1);

    private final Integer status;

    IsNotification(Integer status) {
        this.status = status;
    }

    public Integer getStatus() {
        return status;
    }
}
