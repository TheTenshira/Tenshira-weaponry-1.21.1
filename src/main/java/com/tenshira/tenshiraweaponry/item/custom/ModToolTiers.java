package com.tenshira.tenshiraweaponry.item.custom;

import com.tenshira.tenshiraweaponry.util.ModTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class ModToolTiers {
    public static final Tier BO = new SimpleTier(ModTags.Blocks.INCORECT_FOR_BO_TOOL,
            2000, 2f, 5F, 28, () -> Ingredient.of(Items.STICK));
 }
