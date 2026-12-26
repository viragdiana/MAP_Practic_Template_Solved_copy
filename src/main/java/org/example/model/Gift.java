package org.example.model;

public class Gift {
    private int id;
    private int tributeId;
    private String itemName;
    private int value;
    private int day;


    protected Gift() {
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    //    {
//        "id": 1,
//            "tributeId": 1,
//            "itemName": "Bow",
//            "value": 30,
//            "day": 1
//    },

    public int getId() {
        return id;
    }

    public int getTributeId() {
        return tributeId;
    }

    public int getValue() {
        return value;
    }
}
