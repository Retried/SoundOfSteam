package com.finchy.pipeorgans.mixin;

import com.finchy.pipeorgans.init.AllTags;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.fluids.tank.BoilerData;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = BoilerData.class, remap = false)
public class BoilerDataEvaluateMixin {

    // evaluate() calls STEAM_ENGINE.has first (0), then STEAM_WHISTLE.has (1)
    @ModifyExpressionValue(method = "evaluate", at = @At(value = "INVOKE", ordinal = 1,
            target = "Lcom/tterrag/registrate/util/entry/BlockEntry;has(Lnet/minecraft/world/level/block/state/BlockState;)Z"))
    private boolean checkOtherWhistleBlocks(boolean original, @Local(ordinal=1) BlockState attachedState) {
        return original
                || attachedState.is(AllTags.Blocks.VALID_WHISTLES);
    }

}