/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.client.render.models.blockbench.pokeball

import com.cobblemon.mod.common.client.render.models.blockbench.PosableEntityModel
import com.cobblemon.mod.common.client.render.models.blockbench.repository.RenderContext
import com.cobblemon.mod.common.client.render.pokemon.PokemonRenderer
import com.cobblemon.mod.common.client.render.state.PosableEntityRenderState
import net.minecraft.client.model.geom.ModelPart
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState

class PosablePokeBallModel() : PosableEntityModel<LivingEntityRenderState>(ModelPart(listOf(), mapOf())) {
    override fun setupEntityTypeContext(renderState: PosableEntityRenderState?) {
        super.setupEntityTypeContext(renderState)
        if (renderState is PokemonRenderer.PokemonRenderState) {
            context.put(RenderContext.ASPECTS, renderState.pokemon.aspects)
        }
    }
}