/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.fabric.mixin;

import com.cobblemon.mod.common.client.render.shader.CobblemonShaders;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.server.packs.resources.ResourceProvider;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.IOException;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Shadow @Final private Minecraft minecraft;
    // TODO: 1.21.4
    @Inject(method = "preloadUiShader", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ShaderManager;preloadForStartup(Lnet/minecraft/server/packs/resources/ResourceProvider;[Lnet/minecraft/client/renderer/ShaderProgram;)V", ordinal = 0))
    private void lodestone$registerShaders(ResourceProvider resourceProvider, CallbackInfo ci) throws ShaderManager.CompilationException, IOException {
        CobblemonShaders.INSTANCE.init();
        //this.minecraft.getShaderManager().preloadForStartup(resourceProvider, CobblemonShaders.INSTANCE.getPARTICLE_BLEND(), CobblemonShaders.INSTANCE.getPARTICLE_CUTOUT());
    }
}
