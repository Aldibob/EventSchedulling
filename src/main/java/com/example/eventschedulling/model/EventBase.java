package com.example.eventschedulling.model;

public abstract class EventBase {
    private String title;

    public EventBase(String title) {
        this.title = title;
    }

    public String getTitle() { return title; }

    // Полиморфный метод
    public abstract String getEventType();

    // Ещё один полиморфный метод (чтобы было видно)
    public abstract String getDetails();
}
