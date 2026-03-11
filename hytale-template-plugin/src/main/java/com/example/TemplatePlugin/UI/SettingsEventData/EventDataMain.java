package com.example.TemplatePlugin.UI.SettingsEventData;

import com.example.TemplatePlugin.UI.MissionsMainPage;
import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;

public class EventDataMain {
    private String action;
    private String index;
    public static final BuilderCodec<EventDataMain> CODEC =
            BuilderCodec.builder(EventDataMain.class, EventDataMain::new)
                    .append(new KeyedCodec<>("Action", Codec.STRING),
                            (e, v) -> e.action = v,
                            e -> e.action).add()
                    .append(new KeyedCodec<>("Index", Codec.STRING),
                            (e, v) -> e.index = v,
                            e -> e.index).add()
                    .build();

    public EventDataMain() {}

    public String getAction() {
        return action;
    }

    public String getIndex() {
        return index;
    }
}
