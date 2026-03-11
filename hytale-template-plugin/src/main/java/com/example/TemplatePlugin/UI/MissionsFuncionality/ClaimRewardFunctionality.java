package com.example.TemplatePlugin.UI.MissionsFuncionality;

import com.example.TemplatePlugin.Models.Missions.ItemData;
import com.hypixel.hytale.protocol.packets.interface_.NotificationStyle;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.inventory.container.ItemContainer;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.util.NotificationUtil;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ClaimRewardFunctionality {
    private static void removeRequiredItems(@NotNull Player player, @NotNull List<ItemData> requiredItems) {

        ItemContainer storage = player.getInventory().getStorage();

        for (ItemData required : requiredItems) {
            int remaining = required.getCuantity();

            for (short i = 0; i < storage.getCapacity(); i++) {
                if (remaining <= 0) break;
                ItemStack stack = storage.getItemStack(i);

                if (stack == null) continue;
                if (!stack.getItemId().equals(required.getId())) continue;

                int stackQty = stack.getQuantity();
                storage.removeItemStack(stack);

                if (stackQty > remaining) {
                    ItemStack updated = stack.withQuantity(stackQty - remaining);
                    assert updated != null;
                    storage.addItemStack(updated);
                    remaining = 0;

                } else {
                    remaining -= stackQty;
                    // stack consumido completamente
                }
            }
        }
    }

    private static boolean hasRequiredItems(@NotNull Player player, @NotNull List<ItemData> requiredItems) {

        ItemContainer storage = player.getInventory().getStorage();
        for (ItemData required : requiredItems) {
            int totalQuantity = 0;
            for (short i = 0; i < storage.getCapacity(); i++) {

                ItemStack stack = storage.getItemStack(i);
                if (stack == null) continue;

                if (stack.getItemId().equals(required.getId())) {
                    totalQuantity += stack.getQuantity();
                }
            }

            if (totalQuantity < required.getCuantity()) {
                return false;
            }
        }

        return true;
    }

    private static boolean sumItemsInInventory(@NotNull Player player, @NotNull List<ItemData> outputItems, PlayerRef playerRef) {

        ItemContainer storage = player.getInventory().getStorage();
        for (ItemData reward : outputItems) {
            for (short i = 0; i < storage.getCapacity(); i++) {

                ItemStack stack = storage.getItemStack(i);
                if (stack == null) continue;

                if (stack.getItemId().equals(reward.getId())) {
                    storage.removeItemStack(stack);
                    stack = stack.withQuantity(stack.getQuantity() + reward.getCuantity());
                    storage.addItemStack(stack);

                    //Cambiar la mision a finalizada y volver al menu principal
                    return true;
                }
            }

            ItemContainer clonedStorage = player.getInventory().getStorage().clone();
            List<ItemStack> itemSlotList = clonedStorage.dropAllItemStacks();

            if(storage.getCapacity() > itemSlotList.size()){
                ItemStack newStack = new ItemStack(reward.getId(), reward.getCuantity());
                storage.addItemStack(newStack);
                return true;
                //Cambiar la mision a finalizada y volver al menu principal
            }else{
                NotificationUtil.sendNotification(
                        playerRef.getPacketHandler(),
                        Message.raw("Inventory Full"),
                        NotificationStyle.Warning
                );
                return false;
            }
        }
        return false;
    }

    public static boolean claimButtonFunctionality(Player player, List<ItemData> inputItems, List<ItemData> outputItems, PlayerRef playerRef ){

        if (!hasRequiredItems(player, inputItems)) {
            NotificationUtil.sendNotification(
                    playerRef.getPacketHandler(),
                    Message.raw("You don`t have the items to complete the quest."),
                    NotificationStyle.Danger
            );
            return false;
        }

        boolean completed = sumItemsInInventory(player, outputItems, playerRef);

        if (completed) {
            removeRequiredItems(player, inputItems);
        }
        return true;
    }
}
