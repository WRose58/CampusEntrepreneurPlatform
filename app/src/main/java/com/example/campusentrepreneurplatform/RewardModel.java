package com.example.campusentrepreneurplatform;

public class RewardModel {
    private String name;
    private long pointsRequired;

    public RewardModel() {}

    public RewardModel(String name, long pointsRequired) {
        this.name = name;
        this.pointsRequired = pointsRequired;
    }

    public String getName() { return name; }
    public long getPointsRequired() { return pointsRequired; }
}
