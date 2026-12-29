package com.finchy.pipeorgans.init;

import com.finchy.pipeorgans.PipeOrgans;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class AllCreativeModeTabs {

    public static final CreativeModeTab PIPE_ORGANS = new CreativeModeTab(PipeOrgans.MOD_ID + ".pipe_organs") {

        @Override
        public @NotNull ItemStack makeIcon() {
            return new ItemStack(AllBlocks.DIAPASON.get());
        }

        @Override
        public @NotNull Component getDisplayName() {
            return Component.translatable("pipeorgans.creativetab.pipes");
        }

        // listed by hand to keep the order and to include Create's steam whistle
        @Override
        public void fillItemList(@NotNull NonNullList<ItemStack> items) {
            items.add(new ItemStack(AllBlocks.PICCOLO.get()));
            items.add(new ItemStack(AllBlocks.DIAPASON.get()));
            items.add(new ItemStack(AllBlocks.TROMPETTE.get()));
            items.add(new ItemStack(AllBlocks.GEDECKT.get()));
            items.add(new ItemStack(AllBlocks.GAMBA.get()));
            items.add(new ItemStack(AllBlocks.NASARD.get()));
            items.add(new ItemStack(AllBlocks.SUBBASS.get()));
            items.add(new ItemStack(com.simibubi.create.AllBlocks.STEAM_WHISTLE.get()));
            items.add(new ItemStack(AllBlocks.BASE.get()));
            items.add(new ItemStack(AllBlocks.WINDCHEST_MASTER.get()));
            items.add(new ItemStack(AllBlocks.WINDCHEST.get()));
        }
    };
}
