package com.example.TemplatePlugin;


import com.example.TemplatePlugin.Commands.OpenUICommand;
import com.example.TemplatePlugin.Klops.Spawns.MerchantKlopsSpawner;
import com.example.TemplatePlugin.Klops.Watchers.KlopsHawkerDespawnWatcher;
import com.example.TemplatePlugin.Klops.Watchers.KlopsHawkerWatcher;
import com.example.TemplatePlugin.Missions.Builders.BuilderActionOpenUi;
import com.example.TemplatePlugin.TempleEntities.Spawns.MerchantsSpawner;
import com.example.TemplatePlugin.TempleEntities.Watchers.ForgottenTempleWatcher;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.npc.NPCPlugin;

import javax.annotation.Nonnull;
import java.util.logging.Level;

public class Main extends JavaPlugin {
    public Main(@Nonnull JavaPluginInit init)
    {
        super(init);
    }

    @Override
    protected  void start(){
        //getCommandRegistry().registerCommand(new OpenUICommand());
    }



    @Override
    protected void setup() {
        super.setup();

        MerchantsSpawner merchantsSpawner = new MerchantsSpawner();
        ForgottenTempleWatcher forgottenTempleWatcher = new ForgottenTempleWatcher(merchantsSpawner, this);
        forgottenTempleWatcher.start();

        MerchantKlopsSpawner merchantKlopsSpawner = new MerchantKlopsSpawner();
        KlopsHawkerWatcher klopsHawkerWatcher = new KlopsHawkerWatcher(merchantKlopsSpawner, this);
        KlopsHawkerDespawnWatcher klopsHawkerDespawnWatcher = new KlopsHawkerDespawnWatcher(this);

        klopsHawkerWatcher.start();
        klopsHawkerDespawnWatcher.start();

        NPCPlugin.get().registerCoreComponentType("OpenMissionMenu", BuilderActionOpenUi::new);
    }
}

