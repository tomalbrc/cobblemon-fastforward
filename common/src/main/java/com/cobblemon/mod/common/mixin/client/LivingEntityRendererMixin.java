/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.mixin.client;

import com.cobblemon.mod.common.client.render.entity.MountedLivingEntityRenderer;
import com.cobblemon.mod.common.client.render.state.PokemonRenderState;
import com.cobblemon.mod.common.client.render.state.RenderStateKeys;
import com.cobblemon.mod.common.entity.pokemon.PokemonEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin<T extends LivingEntity, S extends LivingEntityRenderState, M extends EntityModel<? super S>> {

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V", at = @At("RETURN"))
    private void cobblemon$addCustomData(T livingEntity, S livingEntityRenderState, float f, CallbackInfo ci) {
        livingEntityRenderState.setStateValue(RenderStateKeys.INSTANCE.getVEHICLE(), livingEntity.getVehicle());
        livingEntityRenderState.setStateValue(RenderStateKeys.INSTANCE.getUUID(), livingEntity.getUUID());
        livingEntityRenderState.setStateValue(RenderStateKeys.INSTANCE.getENTITY(), livingEntity);
        livingEntityRenderState.setStateValue(RenderStateKeys.INSTANCE.getIS_PASSENGER(), livingEntity.isPassenger());
        livingEntityRenderState.setStateValue(RenderStateKeys.INSTANCE.getX_OLD(), livingEntity.xOld);
        livingEntityRenderState.setStateValue(RenderStateKeys.INSTANCE.getY_OLD(), livingEntity.yOld);
        livingEntityRenderState.setStateValue(RenderStateKeys.INSTANCE.getZ_OLD(), livingEntity.zOld);
    }

    @Inject(
            method = "setupRotations",
            at = @At("HEAD")
    )
    private void cobblemon$modifyRoll(S livingEntityRenderState, PoseStack poseStack, float f, float g, CallbackInfo ci) {
        if (livingEntityRenderState.getStateValue(RenderStateKeys.INSTANCE.getIS_PASSENGER()) == Boolean.TRUE) {
            var vehicle = livingEntityRenderState.getStateValue(RenderStateKeys.INSTANCE.getVEHICLE());
            if (vehicle instanceof PokemonEntity pokemonEntity) {
                var partial = livingEntityRenderState.getStateValue(RenderStateKeys.INSTANCE.getPARTIAL_TICKS());
                if (partial == null) partial = 0f;
                MountedLivingEntityRenderer.INSTANCE.render(livingEntityRenderState, pokemonEntity, poseStack, livingEntityRenderState.walkAnimationPos, livingEntityRenderState.bodyRot, partial, livingEntityRenderState.scale);
            }
        }
    }
}
