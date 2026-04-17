package com.example.solo.dto;

public class PassangerInfo {
    private String firstName;
    private String lastName;
    private String pnr;
    private String flightNumber;
    private String seatNumber;
    private Boolean meal;
    private Boolean checkedIn;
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
    public String getPnr() {
        return pnr;
    }
    public void setPnr(String pnr) {
        this.pnr = pnr;
    }
    public String getFlightNumber() {
        return flightNumber;
    }
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }
    public String getSeatNumber() {
        return seatNumber;
    }
    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }
    public Boolean getMeal() {
        return meal;
    }
    public void setMeal(Boolean meal) {
        this.meal = meal;
    }
    public Boolean getCheckedIn() {
        return checkedIn;
    }
    public void setCheckedIn(Boolean checkedIn) {
        this.checkedIn = checkedIn;
    }
}
