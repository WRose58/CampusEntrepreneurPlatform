package com.example.campusentrepreneurplatform;

public class CollaborationModel {
    private String id;
    private String requesterId;
    private String requesterName;
    private String status; // PENDING, ACCEPTED, REJECTED

    public CollaborationModel() {}

    public CollaborationModel(String id, String requesterId, String requesterName, String status) {
        this.id = id;
        this.requesterId = requesterId;
        this.requesterName = requesterName;
        this.status = status;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRequesterId() { return requesterId; }
    public void setRequesterId(String requesterId) { this.requesterId = requesterId; }

    public String getRequesterName() { return requesterName; }
    public void setRequesterName(String requesterName) { this.requesterName = requesterName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
