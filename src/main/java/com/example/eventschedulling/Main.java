package com.example.eventschedulling;

public class Main {
    public static void main(String[] args) {
        try {
            EventDAO.addEvent("Comic-com", "2026-05-21","Almaty",1);
            EventDAO.getEvents();
           // EventDAO.updateEventTitle(1, "Updated Conference");
           // EventDAO.deleteEvent(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
