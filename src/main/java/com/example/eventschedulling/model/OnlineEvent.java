package com.example.eventschedulling.model;

public class OnlineEvent extends EventBase {
    private String platform; // Zoom, Google Meet, etc.

    public OnlineEvent(String title, String platform) {
        super(title);
        this.platform = platform;
    }

    public String getPlatform() { return platform; }

    @Override
    public String getEventType() {
        return "ONLINE";
    }

    @Override
    public String getDetails() {
        return "Online event on platform: " + platform;
    }
}
