package com.example.TemplatePlugin.Models.Missions;

public class ItemData {
    private String id;
    private int quantity;

    public ItemData(String id, int quantity) {
        this.id = id;
        this.quantity = quantity;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getCuantity() {
        return quantity;
    }

    public void setCuantity(int quantity) {
        this.quantity = quantity;
    }
}
