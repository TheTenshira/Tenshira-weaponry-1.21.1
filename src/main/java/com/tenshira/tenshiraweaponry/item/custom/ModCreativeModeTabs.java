package com.tenshira.tenshiraweaponry.item.custom;

import com.tenshira.tenshiraweaponry.TenshiraWeaponry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TenshiraWeaponry.MOD_ID);

    public static final Supplier<CreativeModeTab> TENShIRA_WEAPONRY_TAB = CREATIVE_MODE_TAB.register("tenshira_weaponry_tab",
            () -> CreativeModeTab.builder()
                    .title(TenshiraWeaponry.translatable("itemGroup.tenshira_weaponry"))
                    .icon(() -> ModItems.WOODEN_BO.get().getDefaultInstance())
                    .displayItems((params, output) -> {
                        output.accept(ModItems.WOODEN_BO);
                    })
                    .build());
}
