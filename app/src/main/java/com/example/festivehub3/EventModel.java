package com.example.festivehub3;

public class EventModel {
    public int eventId;
    public String title, description, date, location;

    public EventModel(int eventId, String title, String description, String date, String location) {
        this.eventId = eventId;
        this.title = title;
        this.description = description;
        this.date = date;
        this.location = location;
    }
}

