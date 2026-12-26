package org.example.model;

public class Event {
    private int id;
    private int tributeId;
    private EventType type;
    private int points;
    private int day;
//    {
//        "id": 1,
//            "tributeId": 1,
//            "type": "FOUND_SUPPLIES",
//            "points": 10,
//            "day": 1
//    },
    protected Event() {
    }

    public int getId() {
        return id;
    }

    public int getTributeId() {
        return tributeId;
    }

    public EventType getType() {
        return type;
    }

    public int getPoints() {
        return points;
    }

    public int getDay() {
        return day;
    }
}
