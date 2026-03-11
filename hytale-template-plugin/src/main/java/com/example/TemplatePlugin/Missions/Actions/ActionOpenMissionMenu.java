package com.example.TemplatePlugin.Missions.Actions;

import com.example.TemplatePlugin.Missions.Builders.BuilderActionOpenUi;
import com.example.TemplatePlugin.UI.MissionsMainPage;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.npc.asset.builder.BuilderSupport;
import com.hypixel.hytale.server.npc.corecomponents.ActionBase;
import com.hypixel.hytale.server.npc.role.Role;
import com.hypixel.hytale.server.npc.sensorinfo.InfoProvider;

import javax.annotation.Nonnull;


public class ActionOpenMissionMenu extends ActionBase {

    public ActionOpenMissionMenu(@Nonnull BuilderActionOpenUi builder, @Nonnull BuilderSupport support) {
        super(builder);
    }

    public boolean canExecute(@Nonnull Ref<EntityStore> ref, @Nonnull Role role, InfoProvider sensorInfo, double dt, @Nonnull Store<EntityStore> store) {
        return super.canExecute(ref, role, sensorInfo, dt, store) && role.getStateSupport().getInteractionIterationTarget() != null;
    }

    @Override
    public boolean execute(
            @Nonnull Ref<EntityStore> ref,
            @Nonnull Role role,
            InfoProvider sensorInfo,
            double dt,
            @Nonnull Store<EntityStore> store
    ) {

        super.execute(ref, role, sensorInfo, dt, store);

        Ref<EntityStore> playerReference =
                role.getStateSupport().getInteractionIterationTarget();

        if (playerReference == null) {
            return false;
        }

        PlayerRef playerRef =
                store.getComponent(playerReference,
                        PlayerRef.getComponentType());

        Player player =
                store.getComponent(playerReference,
                        Player.getComponentType());

        if (playerRef == null || player == null) {
            return false;
        }

        MissionsMainPage page =
                new MissionsMainPage(playerRef);

        player.getPageManager()
                .openCustomPage(ref, store, page);

        return true;
    }
}
