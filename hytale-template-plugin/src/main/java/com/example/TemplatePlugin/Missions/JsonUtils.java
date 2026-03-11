package com.example.TemplatePlugin.Missions;

import com.example.TemplatePlugin.Models.Missions.Mission;
import com.example.TemplatePlugin.Models.Missions.Missions;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.hypixel.hytale.protocol.packets.interface_.NotificationStyle;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.util.NotificationUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class JsonUtils {
    private static Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private static @NotNull Path getMissionFile() {

        Path universePath = Universe.get()
                .getPath()
                .toAbsolutePath()
                .normalize();

        return universePath
                .resolve("Missions")
                .resolve("missions.json");
    }
    public static void updateMissionStatus(PlayerRef playerRef, String missionId, Boolean accepted, Boolean completed) {
        try {
            List<Mission> missions = getMissions();

            if (missions == null){
                NotificationUtil.sendNotification(playerRef.getPacketHandler(), Message.raw("Missions not found"), NotificationStyle.Success);
                return;
            }

            for (Mission mission : missions) {

                if (!mission.getId().equals(missionId)) {
                    continue;
                }

                if (accepted != null) {
                    mission.setAccepted(accepted);
                    break;
                }

                if (completed != null) {
                    mission.setCompleted(completed);
                    break;
                }
            }

            Missions missionsWrapper = new Missions();
            missionsWrapper.missions = missions;


            try (Writer writer = Files.newBufferedWriter(getMissionFile())) {
                gson.toJson(missionsWrapper, writer);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static @Nullable @Unmodifiable List<Mission> getMissions (){

        Missions missions = null;

        try (Reader reader = Files.newBufferedReader(getMissionFile())) {
            missions = gson.fromJson(reader, Missions.class);
        }catch (Exception e){
            e.toString();
        }

        if (missions == null || missions.missions == null) {
            return null;
        }

        return missions.missions.stream()
                .filter(Mission::isActive)
                .sorted((m1, m2) -> {
                    int state1 = m1.isCompleted() ? 2 : (m1.isAccepted() ? 1 : 0);
                    int state2 = m2.isCompleted() ? 2 : (m2.isAccepted() ? 1 : 0);
                    return Integer.compare(state1, state2);
                })
                .toList();
    }
}
