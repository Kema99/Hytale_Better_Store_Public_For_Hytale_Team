package com.example.TemplatePlugin.UI.MissionsFuncionality;

import com.example.TemplatePlugin.Missions.Builders.MissionsBuilder;
import com.example.TemplatePlugin.Models.Missions.Mission;
import com.hypixel.hytale.protocol.packets.interface_.CustomUIEventBindingType;
import com.hypixel.hytale.server.core.ui.Value;
import com.hypixel.hytale.server.core.ui.builder.EventData;
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder;
import com.hypixel.hytale.server.core.ui.builder.UIEventBuilder;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class MainPageLoader {
    private static final MissionsBuilder MISSIONS_BUILDER = new MissionsBuilder();


    public static void loadMissions(UICommandBuilder cmd, UIEventBuilder evt){
        List<Mission> missions = MISSIONS_BUILDER.build();

        for (int i = 0; i < missions.size(); i++) {
            addMissionGroup(cmd, evt, i, missions.get(i));
        }
        addPaginationGroup (cmd);
    }

    private static void addMissionGroup(@NotNull UICommandBuilder cmd, UIEventBuilder evt, int missionIndex, Mission mission){
        cmd.append("#MissionList", "BetterStoreTrigger/MissionGroupComponent.ui");

        String base = "#MissionList[" + missionIndex + "]";

        addMissionName(cmd, base, mission);
        addMissionSeparator(cmd, base);
        addMissionDescription(cmd, base, mission);
        addMissionSeparator(cmd, base);
        addMissionInfoButton(cmd, evt, missionIndex, base);
    }

    private static void addMissionName(@NotNull UICommandBuilder cmd, String base, @NotNull Mission mission){
        int positionIndex = 0;
        cmd.append(base, "BetterStoreTrigger/MissionNameComponent.ui");
        cmd.set(base + "[" + positionIndex + "].Text", mission.getName());

        setButtonColor(cmd, base, mission, positionIndex);
    }

    private static void addMissionDescription(@NotNull UICommandBuilder cmd, String base, @NotNull Mission mission){
        int positionIndex = 2;
        cmd.append(base, "BetterStoreTrigger/MissionDescriptionComponent.ui");
        cmd.set(base + "[" + positionIndex + "].Text", mission.getDescription());
        setButtonColor(cmd, base, mission, positionIndex);
    }

    private static void addMissionInfoButton(@NotNull UICommandBuilder cmd, @NotNull UIEventBuilder evt, int missionIndex, String base){
        int positionIndex = 4;
        cmd.append(base, "BetterStoreTrigger/MissionButtonComponent.ui");
        String buttonSelector = base + "[" + positionIndex + "]";
        cmd.set(buttonSelector + ".Text", "Info");
        evt.addEventBinding(
                CustomUIEventBindingType.Activating,
                buttonSelector,
                new EventData()
                        .append("Action", "click")
                        .append("Index", String.valueOf(missionIndex)),
                true
        );
    }

    private static void setButtonColor(@NotNull UICommandBuilder cmd, String base, @NotNull Mission mission, int positionIndex){
        String uiStylesFile = "BetterStoreTrigger/Styles.ui";
        if (mission.isCompleted()){
            cmd.set(base + "[" + positionIndex + "].Style", Value.ref(uiStylesFile, "GreenButton"));
        } else if (mission.isAccepted()) {
            cmd.set(base + "[" + positionIndex + "].Style", Value.ref(uiStylesFile, "BlueButton"));
        } else {
            cmd.set(base + "[" + positionIndex + "].Style", Value.ref(uiStylesFile, "NormalButton"));
        }
    }

    private static void addMissionSeparator(@NotNull UICommandBuilder cmd, String base){
        cmd.append(base, "BetterStoreTrigger/MissionGroupSeparatorComponent.ui");
    }

    private static void addPaginationGroup (@NotNull UICommandBuilder cmd){
        cmd.append("#MainGroup", "BetterStoreTrigger/MissionPaginationMain.ui");
    }
}
