package org.example.traffic.model;

public class TrafficRecord {

    private String time;
    private int trafficVolume;
    private double occupancyRate;
    private String weather;

    public TrafficRecord(String time, int trafficVolume, double occupancyRate, String weather) {
        this.time = time;
        this.trafficVolume = trafficVolume;
        this.occupancyRate = occupancyRate;
        this.weather = weather;
    }

    public String getTime() {
        return time;
    }

    public int getTrafficVolume() {
        return trafficVolume;
    }

    public double getOccupancyRate() {
        return occupancyRate;
    }

    public String getWeather() {
        return weather;
    }
}
