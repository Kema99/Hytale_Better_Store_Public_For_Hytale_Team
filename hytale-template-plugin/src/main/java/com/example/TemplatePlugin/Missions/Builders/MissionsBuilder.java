package com.example.TemplatePlugin.Missions.Builders;

import com.example.TemplatePlugin.Missions.JsonUtils;
import com.example.TemplatePlugin.Models.Missions.Mission;
import com.example.TemplatePlugin.Models.Missions.Missions;
import com.google.gson.Gson;
import com.hypixel.hytale.server.core.universe.Universe;
import org.jetbrains.annotations.Nullable;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;

public class MissionsBuilder {

    private List<Mission> missionsList;

    private static final String INTERNAL_JSON_PATH = "Server/Missions/Missions.json";
    private static final String MISSIONS_FOLDER_NAME = "Missions";
    private static final String MISSIONS_FILE_NAME = "missions.json";


    public List<Mission> build() {
        ensureMissionsJsonExists();
        return JsonUtils.getMissions();
    }



    private static void ensureMissionsJsonExists() {

        try {
            Path universePath = Universe.get()
                    .getPath()
                    .toAbsolutePath()
                    .normalize();

            Path missionsDir = universePath.resolve(MISSIONS_FOLDER_NAME);
            Path missionsFile = missionsDir.resolve(MISSIONS_FILE_NAME);
            Files.createDirectories(missionsDir);

            if (Files.exists(missionsFile)) {
                return;
            }

            InputStream resourceStream =
                    MissionsBuilder.class
                            .getClassLoader()
                            .getResourceAsStream(INTERNAL_JSON_PATH);

            if (resourceStream == null) {
                throw new FileNotFoundException(
                        "Internal missions.json not found in JAR: " + INTERNAL_JSON_PATH
                );
            }

            try (InputStream in = resourceStream) {
                Files.copy(in, missionsFile, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}