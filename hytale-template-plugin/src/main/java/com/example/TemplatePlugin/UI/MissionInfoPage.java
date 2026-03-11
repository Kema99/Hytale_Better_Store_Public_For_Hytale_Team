package com.example.TemplatePlugin.UI;

import com.example.TemplatePlugin.Missions.Builders.MissionsBuilder;
import com.example.TemplatePlugin.Missions.JsonUtils;
import com.example.TemplatePlugin.Models.Missions.ItemData;
import com.example.TemplatePlugin.Models.Missions.Mission;
import com.example.TemplatePlugin.UI.MissionsFuncionality.ClaimRewardFunctionality;
import com.example.TemplatePlugin.UI.MissionsFuncionality.InfoPageLoader;
import com.example.TemplatePlugin.UI.SettingsEventData.EventDataMissionInfo;
import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.packets.interface_.CustomPageLifetime;
import com.hypixel.hytale.protocol.packets.interface_.NotificationStyle;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.entity.entities.player.pages.InteractiveCustomUIPage;
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder;
import com.hypixel.hytale.server.core.ui.builder.UIEventBuilder;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.NotificationUtil;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;
import java.util.List;

public class MissionInfoPage extends InteractiveCustomUIPage<EventDataMissionInfo> {
    public static final String LAYOUT = "BetterStoreTrigger/MissionInfoPage.ui";
    private final PlayerRef playerRef;
    private int missionIndex;
    private final MissionsBuilder MISSION_BUILDER = new MissionsBuilder();
    private List<Mission> missionsList;

    public MissionInfoPage(@Nonnull PlayerRef playerRef, int missionIndex) {
        super(playerRef, CustomPageLifetime.CanDismiss, EventDataMissionInfo.CODEC);
        this.playerRef = playerRef;
        this.missionIndex = missionIndex;
        this.missionsList = MISSION_BUILDER.build();
    }

    @Override
    public void build(@Nonnull Ref<EntityStore> ref, @Nonnull UICommandBuilder cmd, @Nonnull UIEventBuilder evt, @Nonnull Store<EntityStore> store) {
        cmd.append(LAYOUT);

        InfoPageLoader.loadMission(cmd, evt, missionIndex);
    }

    @Override
    public void handleDataEvent(@Nonnull Ref<EntityStore> ref, @Nonnull Store<EntityStore> store, @Nonnull EventDataMissionInfo data) {

        if (!("click".equals(data.getAction()))) {
            return;
        }

        Player player = store.getComponent(ref, Player.getComponentType());

        if (player == null) {
            NotificationUtil.sendNotification(playerRef.getPacketHandler(), Message.raw("Could not open info"), NotificationStyle.Warning);
                return;
        }

        if(data.getButtonType().equals("Accept")) {
            onAcceptClick(ref, store, player);
        }

        if(data.getButtonType().equals("Claim")) {
            onClaimClick(ref, store, player);
        }

        if(data.getButtonType().equals("Exit")) {
            changeToMainPage(ref, store, player);
            NotificationUtil.sendNotification(playerRef.getPacketHandler(), Message.raw("Going missions Main Menu"), NotificationStyle.Default);
        }
    }

    private void onAcceptClick(Ref<EntityStore> ref, Store<EntityStore> store, @NotNull Player player){
        if(missionsList.get(missionIndex).isAccepted()){
            NotificationUtil.sendNotification(playerRef.getPacketHandler(), Message.raw("This mission has already been started"), NotificationStyle.Warning);
            return;
        }
        JsonUtils.updateMissionStatus(playerRef, missionsList.get(missionIndex).getId(), true, null);
        NotificationUtil.sendNotification(playerRef.getPacketHandler(), Message.raw("Mission Accepted"), NotificationStyle.Success);
        changeToMainPage(ref, store, player);
    }

    private void onClaimClick(Ref<EntityStore> ref, Store<EntityStore> store, @NotNull Player player){
        if(missionsList.get(missionIndex).isCompleted()){
            NotificationUtil.sendNotification(playerRef.getPacketHandler(), Message.raw("This reward has already been claimed"), NotificationStyle.Warning);
            return;
        }

        List<ItemData> inputItems = missionsList.get(missionIndex).getInputItems();
        List<ItemData> outputItems = missionsList.get(missionIndex).getOutputItems();

        boolean isClaimed = ClaimRewardFunctionality.claimButtonFunctionality(player, inputItems, outputItems, playerRef);

        NotificationUtil.sendNotification(playerRef.getPacketHandler(), Message.raw("Claimed: " + isClaimed), NotificationStyle.Success);
        if (isClaimed){
            JsonUtils.updateMissionStatus(playerRef ,missionsList.get(missionIndex).getId(), null, true);
            NotificationUtil.sendNotification(playerRef.getPacketHandler(), Message.raw("Mission claimed"), NotificationStyle.Success);
            changeToMainPage(ref, store, player);
        }
    }

    private void changeToMainPage(Ref<EntityStore> ref, Store<EntityStore> store, @NotNull Player player){
        MissionsMainPage page = new MissionsMainPage(playerRef);
        player.getPageManager().openCustomPage(ref, store, page);
    }
}

//Hacer que en los output streams se añada un nuevo itemStack con los datos del nuevo item que se añadira al inventario si no tenia ya alli
// Validaciones:
// ***Comprobar que todos los items existen en el inventario y la cantidad necesaria y restar los objetos.
// *** Inventario lleno
// *** Mas de un stack de los objetivos se restan bien
//  Al añadir si el stack esta lleno o no caben el numero de objetos de recompensa que cree otro o diga que no hay espacio
// Comprobar que si el inventario esta lleno o no caben todas las recompensas no reste los objetivos
// Probar con varios items distintos de recompensa.

// Paginar en el main
// Añadir tier de la mision con un icono en el menu principal y en el json (1-4).
// Añadir misiones de mas dificultad
// Añadir tipo de mision recoleccion, caza, (evento a futuro),
//<3


