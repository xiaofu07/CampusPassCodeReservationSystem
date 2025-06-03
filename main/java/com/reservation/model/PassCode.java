package com.reservation.model;

public class PassCode {
    private int passCodeId;
    private int userId;
    private String passCode;
    private String validity;

    // Getters and Setters
    public int getPassCodeId() {
        return passCodeId;
    }

    public void setPassCodeId(int passCodeId) {
        this.passCodeId = passCodeId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getPassCode() {
        return passCode;
    }

    public void setPassCode(String passCode) {
        this.passCode = passCode;
    }

    public String getValidity() {
        return validity;
    }

    public void setValidity(String validity) {
        this.validity = validity;
    }
}