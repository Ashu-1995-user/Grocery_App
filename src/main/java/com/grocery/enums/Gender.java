package com.grocery.enums;

public enum Gender {
    MALE("MALE"),
    FEMALE("FEMALE"),
    OTHERS("OTHERS");

    private final String status;

    Gender(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
