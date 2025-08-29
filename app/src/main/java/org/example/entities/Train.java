package org.example.entities;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class Train {
    private String trainId;
    private String trainNo;
    private List<List<Integer>> seats;
    private HashMap<String, String > stationTime;
    private List<String> stations;

    public Train(String trainId, String trainNo, List<List<Integer>> seats, HashMap<String, String> stationTime, List<String> stations) {
        this.trainId = trainId;
        this.trainNo = trainNo;
        this.seats = seats;
        this.stationTime = stationTime;
        this.stations = stations;
    }

    public String getTrainId() {
        return trainId;
    }

    public void setTrainId(String trainId) {
        this.trainId = trainId;
    }

    public String getTrainNo() {
        return trainNo;
    }

    public void setTrainNo(String trainNo) {
        this.trainNo = trainNo;
    }

    public List<List<Integer>> getSeats() {
        return seats;
    }

    public void setSeats(List<List<Integer>> seats) {
        this.seats = seats;
    }

    public HashMap<String, String> getStationTime() {
        return stationTime;
    }

    public void setStationTime(HashMap<String, String> stationTime) {
        this.stationTime = stationTime;
    }

    public List<String> getStations() {
        return stations;
    }

    public void setStations(List<String> stations) {
        this.stations = stations;
    }

    public String getTrainInfo(){
        return String.format("Train ID: %s Train No: %s",trainId,trainNo);
    }
}
