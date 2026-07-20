package com.BlackSouls.BlackSoulsMod.item;

import dev.emi.trinkets.api.Trinket;
import dev.emi.trinkets.api.TrinketsApi;

public class ItemBaubleBase extends ItemLoreBase implements Trinket {
    public ItemBaubleBase(Properties properties) {
        super(properties.stacksTo(1));
        TrinketsApi.registerTrinket(this, this);
    }
}
