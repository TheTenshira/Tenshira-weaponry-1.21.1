package com.tenshira.tenshiraweaponry.item.custom;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.neoforged.neoforge.registries.DeferredItem;

public class ModItems {

    public static final DeferredItem<SwordItem/*BoItem*/> WOODEN_BO = ITEMS.register("wooden_bo",
            () -> new SwordItem(ModToolTiers.BO, new Item.Properties()
    .attributes(SwordItem.createAttributes(ModToolTiers.BO, 5, -2.4f))));
}
