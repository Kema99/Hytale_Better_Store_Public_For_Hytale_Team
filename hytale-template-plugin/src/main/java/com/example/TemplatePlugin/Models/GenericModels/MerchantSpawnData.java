package com.example.TemplatePlugin.Models.GenericModels;

import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.math.vector.Vector3f;

public class MerchantSpawnData {
    private String id;
    private Vector3d position;
    private Vector3f rotation;

    public MerchantSpawnData(String id, Vector3d position, Vector3f rotation) {
        this.id = id;
        this.position = position;
        this.rotation = rotation;
    }

    public String getId() {
        return id;
    }

    public Vector3d getPosition() {
        return position;
    }

    public Vector3f getRotation() {
        return rotation;
    }
}
