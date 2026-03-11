package com.example.TemplatePlugin.Klops.Watchers;

import com.example.TemplatePlugin.Klops.KlopsIdentification;
import com.example.TemplatePlugin.Klops.Spawns.MerchantKlopsSpawner;
import com.example.TemplatePlugin.Main;
import com.google.crypto.tink.subtle.Random;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

public class KlopsHawkerWatcher {
    private final MerchantKlopsSpawner spawner;

    private final ScheduledExecutorService scheduler =
            Executors.newSingleThreadScheduledExecutor();

    private World world;

    private Main main;

    public KlopsHawkerWatcher(MerchantKlopsSpawner spawner, Main main) {
        this.spawner = spawner;
        this.main = main;
    }

    public void start() {
        scheduler.scheduleAtFixedRate(() -> {
            try{
                if ((long) KlopsIdentification.klopsList.size() != 0)
                {
                    return;
                }
                for (World world : Universe.get().getWorlds().values()) {
                    if (world.getName().toLowerCase().contains("default")){
                        this.world = world;
                    }
                }
                if(world == null)
                {
                    return;
                }
                world.execute(() -> {
                    if (world.getPlayerCount() > 0) {
                        int randomPlayerRefIndex = Random.randInt(world.getPlayerCount());
                        PlayerRef randomPlayerRef = new ArrayList<PlayerRef>(world.getPlayerRefs()).get(randomPlayerRefIndex);
                        Store<EntityStore> store = world.getEntityStore().getStore();
                        spawner.spawn(store, randomPlayerRef);
                    }
                });
            } catch (Exception e) {
                main.getLogger().at(Level.WARNING).log("Error in scheduler task: " + e.getMessage());
            }
        }, 120, 120, TimeUnit.MINUTES);
    }
}