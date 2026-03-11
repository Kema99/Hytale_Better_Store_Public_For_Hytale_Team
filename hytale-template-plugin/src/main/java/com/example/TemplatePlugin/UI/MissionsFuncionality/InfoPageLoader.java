package com.example.TemplatePlugin.UI.MissionsFuncionality;

import com.example.TemplatePlugin.Missions.Builders.MissionsBuilder;
import com.example.TemplatePlugin.Models.Missions.ItemData;
import com.example.TemplatePlugin.Models.Missions.Mission;
import com.hypixel.hytale.protocol.packets.interface_.CustomUIEventBindingType;
import com.hypixel.hytale.server.core.ui.builder.EventData;
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder;
import com.hypixel.hytale.server.core.ui.builder.UIEventBuilder;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class InfoPageLoader {
    private static final MissionsBuilder MISSIONS_BUILDER = new MissionsBuilder();

    public static void loadMission(UICommandBuilder cmd, UIEventBuilder evt, int missionIndex){

        List<Mission> missions = MISSIONS_BUILDER.build();

            addMissionName(cmd, missions.get(missionIndex).getName());
            addMissionDescription(cmd, missions.get(missionIndex).getDescription());
            addMissionItemInputs(cmd, missions.get(missionIndex).getInputItems());
            addMissionItemOutputs(cmd, missions.get(missionIndex).getOutputItems());

            addAcceptButtonEvent(evt);
            addClaimButtonEvent(evt);
            addExitButtonEvent(evt);
    }

    private static void addMissionName(@NotNull UICommandBuilder cmd, String missionName){
        cmd.set("#MissionName.Text", missionName);
    }

    private static void addMissionDescription(@NotNull UICommandBuilder cmd, String missionDescription){
        cmd.set("#MissionDescription.Text", missionDescription);
    }

    private static void addMissionMissionDataList(UICommandBuilder cmd, @NotNull List<ItemData> missionDataList, String itemDataSelector){
        for (int i = 0; i < missionDataList.size(); i++) {
            cmd.append(itemDataSelector, "BetterStoreTrigger/MissionItemSlotButton.ui");

            cmd.set(itemDataSelector + "[" + i + "] #ItemSlot.ItemId", missionDataList.get(i).getId());
            cmd.set(itemDataSelector + "[" + i + "] #ItemSlot.Quantity", missionDataList.get(i).getCuantity());
        }
    }

    private static void addMissionItemInputs(UICommandBuilder cmd, List<ItemData> missionInputs){
        String inputItemDataSelector = "#InputList";
        addMissionMissionDataList(cmd, missionInputs, inputItemDataSelector);
    }

    private static void addMissionItemOutputs(UICommandBuilder cmd, List<ItemData> missionOutputs){
        String inputItemDataSelector = "#OutputList";
        addMissionMissionDataList(cmd, missionOutputs, inputItemDataSelector);
    }

    private static void addAcceptButtonEvent(@NotNull UIEventBuilder evt){
        evt.addEventBinding(
                CustomUIEventBindingType.Activating,
                "#Accept",
                new EventData()
                        .append("Action", "click")
                        .append("ButtonType", "Accept"),
                false
        );
    }

    private static void addClaimButtonEvent(@NotNull UIEventBuilder evt){
        evt.addEventBinding(
                CustomUIEventBindingType.Activating,
                "#Claim",
                new EventData()
                        .append("Action", "click")
                        .append("ButtonType", "Claim"),
                false
        );
    }

    private static void addExitButtonEvent(@NotNull UIEventBuilder evt){
        evt.addEventBinding(
                CustomUIEventBindingType.Activating,
                "#Exit",
                new EventData()
                        .append("Action", "click")
                        .append("ButtonType", "Exit"),
                false
        );
    }
}
