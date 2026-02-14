package com.example.eventschedulling.model;

public class OfflineEvent extends EventBase {
    private String location;

    public OfflineEvent(String title, String location) {
        super(title);
        this.location = location;
    }

    public String getLocation() { return location; }

    @Override
    public String getEventType() {
        return "OFFLINE";
    }

    @Override
    public String getDetails() {
        return "Offline event at location: " + location;
    }
}
