package com.example.solo.dto;

import org.springframework.http.HttpStatus;

public class PassangerResponse {
    private int status;
    private String message;
    private String pnr;
    private String firstName;
    private String lastName;

    public PassangerResponse(int status, String message, String pnr, String firstName, String lastName) {
        this.status = status;
        this.message = message;
        this.pnr = pnr;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public PassangerResponse(int status, String message, String pnr){
        this.status = status;
        this.message = message;
        this.pnr = pnr;
    }

    public int getStatus() {
        return status;
    }
    public void setStatus(int status) {
        this.status = status;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public String getPnr() {
        return pnr;
    }
    public void setPnr(String pnr) {
        this.pnr = pnr;
    }
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
