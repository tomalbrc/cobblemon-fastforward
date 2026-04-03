/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.client.render.shader

import com.cobblemon.mod.common.util.ShaderRegistryData
import com.cobblemon.mod.common.util.cobblemonResource
import com.mojang.blaze3d.vertex.DefaultVertexFormat
import net.minecraft.client.renderer.CompiledShaderProgram
import net.minecraft.client.renderer.ShaderDefines
import net.minecraft.client.renderer.ShaderProgram
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.packs.resources.ResourceProvider
import java.util.function.Consumer

object CobblemonShaders {
    val SHADERS_TO_REGISTER = mutableListOf<Pair<(ResourceProvider) -> ShaderRegistryData, Consumer<CompiledShaderProgram>>>()

    val PARTICLE_BLEND = ShaderProgram(
        ResourceLocation.fromNamespaceAndPath("cobblemon", "particle_add"),
        DefaultVertexFormat.POSITION_COLOR_TEX_LIGHTMAP,
        ShaderDefines.EMPTY
    )

    val PARTICLE_CUTOUT = ShaderProgram(
        ResourceLocation.fromNamespaceAndPath("cobblemon", "particle_cutout"),
        DefaultVertexFormat.POSITION_COLOR_TEX_LIGHTMAP,
        ShaderDefines.EMPTY
    )

    private fun registerShader(shader: (ResourceProvider) -> ShaderRegistryData, callback: Consumer<CompiledShaderProgram>){
        SHADERS_TO_REGISTER.add(Pair(shader, callback))
    }

    fun init(){
        registerShader({rm: ResourceProvider -> ShaderRegistryData(rm, cobblemonResource("particle_add"), DefaultVertexFormat.POSITION_COLOR_TEX_LIGHTMAP) }) {
        }
        registerShader({rm: ResourceProvider -> ShaderRegistryData(rm, cobblemonResource("particle_cutout"), DefaultVertexFormat.POSITION_COLOR_TEX_LIGHTMAP) }) {
        }
    }
}