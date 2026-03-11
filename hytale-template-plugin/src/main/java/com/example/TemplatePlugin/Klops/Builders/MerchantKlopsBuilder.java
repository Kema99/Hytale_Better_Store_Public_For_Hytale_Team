package com.example.TemplatePlugin.Klops.Builders;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class MerchantKlopsBuilder {
    private static final List<String> KLOPS_HAYKER_IDS_LIST = List.of(
            "Klops_Merchant_Hawker_Ingots",
            "Klops_Merchant_Hawker_Ingredients",
            "Klops_Merchant_Hawker_Seeds"
    );

    public static String build () {
        int randomIndex = ThreadLocalRandom.current()
                .nextInt(KLOPS_HAYKER_IDS_LIST.size());
        return KLOPS_HAYKER_IDS_LIST.get(randomIndex);
    }
}
