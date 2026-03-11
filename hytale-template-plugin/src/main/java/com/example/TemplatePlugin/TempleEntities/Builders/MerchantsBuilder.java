package com.example.TemplatePlugin.TempleEntities.Builders;

import com.example.TemplatePlugin.Models.GenericModels.MerchantSpawnData;
import com.hypixel.hytale.math.vector.Vector3f;
import com.hypixel.hytale.math.vector.Vector3d;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class MerchantsBuilder {
    private final List<MerchantSpawnData> CUSTOM_MERCHANT_KWEEBECS = List.of(
            createMerchantBlocks(),
            createMerchantBlocksWood(),
            createMerchantPotions(),
            createMerchantIngredients(),
            createMerchantContainers(),
            createMerchantRecipes(),
            createMerchantStatues(),
            createMerchantMiner(),
            createMerchantFood(),
            createHumanFigtherQuests(),
            createHumanFigtherQuests2(),
            createHumanFigtherQuests3(),
            createHumanFigtherQuests4()
    );

    public List<MerchantSpawnData> build () {
        return CUSTOM_MERCHANT_KWEEBECS;
    }

    private MerchantSpawnData createMerchantSpawnData(String id, Vector3d position, Vector3f rotation){
        return new MerchantSpawnData(id, position, rotation);
    }

    private @NotNull MerchantSpawnData createMerchantBlocks (){
        String id = "Temple_Kweebec_Merchant_Blocks";
        Vector3d position = new Vector3d(4954.500, 159, 5005.500);
        Vector3f rotation = new Vector3f(0, -45, 0);
        return createMerchantSpawnData(id, position, rotation);
    }

    private @NotNull MerchantSpawnData createMerchantBlocksWood (){
        String id = "Temple_Kweebec_Merchant_Blocks_Wood";
        Vector3d position = new Vector3d(4958.500, 159, 5009.500);
        Vector3f rotation = new Vector3f(0, -45, 0);
        return createMerchantSpawnData(id, position, rotation);
    }
    private @NotNull MerchantSpawnData createMerchantPotions (){
        String id = "Temple_Kweebec_Merchant_Potions";
        Vector3d position = new Vector3d(4995.500, 157, 4976.500);
        Vector3f rotation = new Vector3f(0, 180, 0);
        return createMerchantSpawnData(id, position, rotation);
    }
    private @NotNull MerchantSpawnData createMerchantIngredients (){
        String id = "Temple_Kweebec_Merchant_Ingredients";
        Vector3d position = new Vector3d(5000.500, 157, 4980.500);
        Vector3f rotation = new Vector3f(0, 135, 0);
        return createMerchantSpawnData(id, position, rotation);
    }
    private @NotNull MerchantSpawnData createMerchantContainers (){
        String id = "Temple_Kweebec_Merchant_Containers";
        Vector3d position = new Vector3d(4953.500, 159, 4961.500);
        Vector3f rotation = new Vector3f(0, 180, 0);
        return createMerchantSpawnData(id, position, rotation);
    }
    private @NotNull MerchantSpawnData createMerchantRecipes (){
        String id = "Temple_Kweebec_Merchant_Recipes";
        //Vector3d position = new Vector3d(4994.597, 157, 4987.568);
        Vector3d position = new Vector3d(4994.500, 157, 4987.500);
        Vector3f rotation = new Vector3f(0, 0, 0);
        return createMerchantSpawnData(id, position, rotation);
    }
    private @NotNull MerchantSpawnData createMerchantStatues (){
        String id = "Temple_Kweebec_Merchant_Statues";
        Vector3d position = new Vector3d(4957.500, 159, 4957.500);
        Vector3f rotation = new Vector3f(0, 180, 0);
        return createMerchantSpawnData(id, position, rotation);
    }

    private @NotNull MerchantSpawnData createMerchantMiner (){
        String id = "Klops_Merchant_Hawker_Miner_Essences";
        Vector3d position = new Vector3d(5029.500, 159, 4989.500);
        Vector3f rotation = new Vector3f(0, 0, 0);
        return createMerchantSpawnData(id, position, rotation);
    }

    private @NotNull MerchantSpawnData createMerchantFood (){
        String id = "Temple_Human_Merchant_Food";
        Vector3d position = new Vector3d(5029.500, 159, 4977.500);
        Vector3f rotation = new Vector3f(0, 180, 0);
        return createMerchantSpawnData(id, position, rotation);
    }
    private @NotNull MerchantSpawnData createHumanFigtherQuests (){
        String id = "Temple_Human_Fighter_Quests";
        Vector3d position = new Vector3d(5043.500, 161, 4994.500);
        Vector3f rotation = new Vector3f(0,  -90, 0);
        return createMerchantSpawnData(id, position, rotation);
    }

    private @NotNull MerchantSpawnData createHumanFigtherQuests2 (){
        String id = "Temple_Human_Fighter_Quests_2";
        Vector3d position = new Vector3d(5045.500, 161, 4994.500);
        Vector3f rotation = new Vector3f(0, 90, 0);
        return createMerchantSpawnData(id, position, rotation);
    }

    private @NotNull MerchantSpawnData createHumanFigtherQuests3 (){
        String id = "Temple_Human_Fighter_Quests_3";
        Vector3d position = new Vector3d(5044.500, 161, 4995.500);
        Vector3f rotation = new Vector3f(0, 0, 0);
        return createMerchantSpawnData(id, position, rotation);
    }
    private @NotNull MerchantSpawnData createHumanFigtherQuests4 (){
        String id = "Temple_Human_Fighter_Quests_4";
        Vector3d position = new Vector3d(5040.500, 161, 4992.500);
        Vector3f rotation = new Vector3f(0, 0, 0);
        return createMerchantSpawnData(id, position, rotation);
    }
}
