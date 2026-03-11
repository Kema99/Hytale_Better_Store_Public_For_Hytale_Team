package com.example.TemplatePlugin.UI;

import com.example.TemplatePlugin.UI.MissionsFuncionality.MainPageLoader;
import com.example.TemplatePlugin.UI.SettingsEventData.EventDataMain;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.packets.interface_.CustomPageLifetime;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.entity.entities.player.pages.InteractiveCustomUIPage;
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder;
import com.hypixel.hytale.server.core.ui.builder.UIEventBuilder;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.NotificationUtil;
import com.hypixel.hytale.protocol.packets.interface_.NotificationStyle;
import com.hypixel.hytale.server.core.Message;

import javax.annotation.Nonnull;

public class MissionsMainPage extends InteractiveCustomUIPage<EventDataMain> {

    private static final String LAYOUT = "BetterStoreTrigger/MissionsMainPage.ui";
    private final PlayerRef playerRef;

    public MissionsMainPage(@Nonnull PlayerRef playerRef) {
        super(playerRef, CustomPageLifetime.CanDismiss, EventDataMain.CODEC);
        this.playerRef = playerRef;
    }

    @Override
    public void build(@Nonnull Ref<EntityStore> ref, @Nonnull UICommandBuilder cmd, @Nonnull UIEventBuilder evt, @Nonnull Store<EntityStore> store
    ) {
        cmd.append(LAYOUT);
        MainPageLoader.loadMissions(cmd, evt);
    }

    @Override
    public void handleDataEvent(@Nonnull Ref<EntityStore> ref, @Nonnull Store<EntityStore> store, @Nonnull EventDataMain data
    ) {
        if ("click".equals(data.getAction())) {

            Player player = store.getComponent(ref, Player.getComponentType());
            if (player == null) {
                NotificationUtil.sendNotification(
                        playerRef.getPacketHandler(),
                        Message.raw("Could not open info"),
                        NotificationStyle.Danger
                );
                return;
            }

            NotificationUtil.sendNotification(
                    playerRef.getPacketHandler(),
                    Message.raw("Opening Info"),
                    NotificationStyle.Default
            );

            int missionIndex = Integer.parseInt(data.getIndex());
            MissionInfoPage page = new MissionInfoPage(playerRef, missionIndex);
            player.getPageManager().openCustomPage(ref, store, page);
        }
    }
}

