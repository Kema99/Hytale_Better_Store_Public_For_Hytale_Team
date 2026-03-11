package com.example.TemplatePlugin.TempleEntities.Watchers;


import com.example.TemplatePlugin.TempleEntities.Spawns.MerchantsSpawner;
import com.example.TemplatePlugin.Main;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

public class ForgottenTempleWatcher {

    private final MerchantsSpawner spawner;
    private boolean spawned = false;
    private Main main;

    private final ScheduledExecutorService scheduler =
            Executors.newSingleThreadScheduledExecutor();

    private World world;

    public ForgottenTempleWatcher(MerchantsSpawner spawner, Main main) {
        this.spawner = spawner;
        this.main = main;
    }

    public void start() {
        scheduler.scheduleAtFixedRate(() -> {
            try {
                for (World world : Universe.get().getWorlds().values()) {
                    if (world.getName().toLowerCase().contains("instance-forgotten_temple")){
                        this.world = world;
                    }
                }

                if (this.world == null){
                    return;
                }

                if (world.getPlayerCount() == 0) {
                    spawned = false;
                } else if (!spawned) {
                    world.execute(() -> {
                        Store<EntityStore> store = world.getEntityStore().getStore();
                        spawner.spawn(store);
                        spawned = true;
                    });
                }
            }catch(Exception e){
                spawned = false;
                main.getLogger().at(Level.WARNING).log("Error in scheduler task: " + e.getMessage());
            }
        }, 4, 5, TimeUnit.SECONDS);
    }
}
