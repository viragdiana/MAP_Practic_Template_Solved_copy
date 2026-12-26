package org.example.model;

public class Tribute {
    private int id;
    private String name;
    private String district;
    private Status status;
    private int skillLevel;
//    {
//        "id": 1,
//            "name": "Katniss Everdeen",
//            "district": 12,
//            "status": "ALIVE",
//            "skillLevel": 9
//    },
    protected Tribute() {
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDistrict() {
        return district;
    }

    public Status getStatus() {
        return status;
    }

    public int getSkillLevel() {
        return skillLevel;
    }

    @Override
    public String toString() {
        return "%d | %s | D%s | %s | skill=%d".formatted(id, name, district, status, skillLevel);
    }
}
