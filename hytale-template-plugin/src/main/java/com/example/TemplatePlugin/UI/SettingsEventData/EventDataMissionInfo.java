package com.example.TemplatePlugin.UI.SettingsEventData;

import com.example.TemplatePlugin.UI.MissionInfoPage;
import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;

public class EventDataMissionInfo {
    private String action;
    private String buttonType;
    public static final BuilderCodec<EventDataMissionInfo> CODEC =
            BuilderCodec.builder(EventDataMissionInfo.class, EventDataMissionInfo::new)
                    .append(new KeyedCodec<>("Action", Codec.STRING),
                            (e, v) -> e.action = v,
                            e -> e.action).add()
                    .append(new KeyedCodec<>("ButtonType", Codec.STRING),
                            (e, v) -> e.buttonType = v,
                            e -> e.buttonType).add()
                    .build();


    public String getAction() {
        return action;
    }

    public String getButtonType() {
        return buttonType;
    }

    public EventDataMissionInfo() {}
}
