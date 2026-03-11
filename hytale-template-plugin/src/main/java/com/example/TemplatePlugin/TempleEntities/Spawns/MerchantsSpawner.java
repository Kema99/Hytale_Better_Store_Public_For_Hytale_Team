package com.example.TemplatePlugin.TempleEntities.Spawns;

import com.example.TemplatePlugin.TempleEntities.Builders.MerchantsBuilder;
import com.example.TemplatePlugin.Models.GenericModels.MerchantSpawnData;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.npc.NPCPlugin;

import java.util.List;

public class MerchantsSpawner {
    private final MerchantsBuilder merchantsBuilder = new MerchantsBuilder();
    private final List<MerchantSpawnData> CUSTOM_MERCHANT_KWEEBECS = merchantsBuilder.build();

    public void spawn(Store<EntityStore> store) {
        for (MerchantSpawnData merchantSpawnData : CUSTOM_MERCHANT_KWEEBECS) {
            NPCPlugin.get().spawnNPC(store, merchantSpawnData.getId(), null, merchantSpawnData.getPosition(), merchantSpawnData.getRotation());
        }
    }
}

