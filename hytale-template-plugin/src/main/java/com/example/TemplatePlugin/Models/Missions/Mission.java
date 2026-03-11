package com.example.TemplatePlugin.Models.Missions;

import java.util.List;

public class Mission {
    private String id;
    private String name;
    private String description;
    private String category;
    private List<ItemData> inputItems;
    private List<ItemData> outputItems;
    private boolean completed;
    private boolean active;
    private boolean accepted;

    public Mission(String id, String name, String description, String category, List<ItemData> inputItems, List<ItemData> outputItems, boolean completed, boolean active, boolean accepted) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.inputItems = inputItems;
        this.outputItems = outputItems;
        this.completed = completed;
        this.active = active;
        this.accepted = accepted;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public List<ItemData> getInputItems() {
        return inputItems;
    }

    public void setInputItems(List<ItemData> inputItems) {
        this.inputItems = inputItems;
    }

    public List<ItemData> getOutputItems() {
        return outputItems;
    }

    public void setOutputItems(List<ItemData> outputItems) {
        this.outputItems = outputItems;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isAccepted() {
        return accepted;
    }

    public void setAccepted(boolean accepted) {
        this.accepted = accepted;
    }
}
