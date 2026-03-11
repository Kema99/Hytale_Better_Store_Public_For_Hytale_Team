package com.example.TemplatePlugin.Klops.Watchers;

import com.example.TemplatePlugin.Klops.KlopsIdentification;
import com.example.TemplatePlugin.Main;
import com.hypixel.hytale.component.RemoveReason;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

public class KlopsHawkerDespawnWatcher {

    private final ScheduledExecutorService scheduler =
            Executors.newSingleThreadScheduledExecutor();

    private World world;

    private Main main;

    public KlopsHawkerDespawnWatcher(Main main) {
        this.main = main;
    }

    public void start() {
        scheduler.scheduleAtFixedRate(() -> {
            try{
                if ((long) KlopsIdentification.klopsList.size() == 0)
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
                    KlopsIdentification.klopsList.forEach(klopsRef -> {
                        if (klopsRef.isValid()) {
                            world.getEntityStore().getStore().removeEntity(klopsRef, RemoveReason.REMOVE);
                        }
                    });
                    KlopsIdentification.klopsList.clear();
                });
            } catch (Exception e) {
                main.getLogger().at(Level.WARNING).log("Error in scheduler task: " + e.getMessage());
            }
        }, 140, 20, TimeUnit.MINUTES);
    }
}