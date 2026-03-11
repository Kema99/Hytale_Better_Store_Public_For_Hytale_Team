package com.example.TemplatePlugin.Klops.Spawns;


import com.example.TemplatePlugin.Klops.Builders.MerchantKlopsBuilder;
import com.example.TemplatePlugin.Klops.KlopsIdentification;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.math.vector.Vector3f;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.npc.INonPlayerCharacter;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.npc.NPCPlugin;
import it.unimi.dsi.fastutil.Pair;
import org.jetbrains.annotations.NotNull;

public class MerchantKlopsSpawner {
    private String klopsId;

    public void spawn(Store<EntityStore> store, @NotNull PlayerRef player) {
        klopsId = MerchantKlopsBuilder.build();
        Vector3d position = player.getTransform().getPosition();
        Vector3f rotation = new Vector3f(0, 0, 0);

        position.setX(position.getX() + 2);
        Pair<Ref<EntityStore>, INonPlayerCharacter> klops = NPCPlugin.get().spawnNPC(store, klopsId, null, position, rotation);
        KlopsIdentification.klopsList.add(klops.first());
    }
}
