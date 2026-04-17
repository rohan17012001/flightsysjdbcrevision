package com.example.solo.dto;

public class FlightInfo {
    private String flightNumber;
    private String airline;
    private String planeModel;
    private String origin;
    private String destination;
    private String boardingTime;
    private String arrivalTime;
    private String departureTime;

    public String getFlightNumber() {
        return flightNumber;
    }
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }
    public String getAirline() {
        return airline;
    }
    public void setAirline(String airline) {
        this.airline = airline;
    }
    public String getPlaneModel() {
        return planeModel;
    }
    public void setPlaneModel(String planeModel) {
        this.planeModel = planeModel;
    }
    public String getOrigin() {
        return origin;
    }
    public void setOrigin(String origin) {
        this.origin = origin;
    }
    public String getDestination() {
        return destination;
    }
    public void setDestination(String destination) {
        this.destination = destination;
    }
    public String getBoardingTime() {
        return boardingTime;
    }
    public void setBoardingTime(String boardingTime) {
        this.boardingTime = boardingTime;
    }
    public String getArrivalTime() {
        return arrivalTime;
    }
    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
    public String getDepartureTime() {
        return departureTime;
    }
    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

}
