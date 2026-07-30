package com.example.campusentrepreneurplatform;

public class PartnerModel {
    private String id;
    private String name;

    public PartnerModel() {}

    public PartnerModel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
}
