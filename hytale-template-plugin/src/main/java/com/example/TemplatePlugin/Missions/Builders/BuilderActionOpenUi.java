package com.example.TemplatePlugin.Missions.Builders;

import com.example.TemplatePlugin.Missions.Actions.ActionOpenMissionMenu;
import com.hypixel.hytale.server.npc.asset.builder.BuilderDescriptorState;
import com.hypixel.hytale.server.npc.asset.builder.BuilderSupport;
import com.hypixel.hytale.server.npc.corecomponents.builders.BuilderActionBase;
import com.hypixel.hytale.server.npc.instructions.Action;
import org.jetbrains.annotations.Nullable;

public class BuilderActionOpenUi extends BuilderActionBase {

    @Override
    public @Nullable String getShortDescription() {
        return "Open Mission Main Page";
    }

    @Override
    public @Nullable String getLongDescription() {
        return "When you bind this action in a NPC on interact it Open Mission Main Page calling ActionOpenMissionMenu.";
    }

    @Override
    public @Nullable Action build(BuilderSupport builderSupport) {
        return new ActionOpenMissionMenu(this, builderSupport);
    }

    @Override
    public @Nullable BuilderDescriptorState getBuilderDescriptorState() {
        return null;
    }
}
