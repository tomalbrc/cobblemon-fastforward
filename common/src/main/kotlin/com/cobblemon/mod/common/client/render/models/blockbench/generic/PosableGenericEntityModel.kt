/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.client.render.models.blockbench.generic

import com.cobblemon.mod.common.api.entity.EntitySideDelegate
import com.cobblemon.mod.common.api.entity.PokemonSideDelegate
import com.cobblemon.mod.common.client.render.models.blockbench.PosableEntityModel
import com.cobblemon.mod.common.client.render.models.blockbench.repository.RenderContext
import com.cobblemon.mod.common.client.render.state.PosableEntityRenderState
import com.cobblemon.mod.common.entity.generic.GenericBedrockEntity
import net.minecraft.client.model.geom.ModelPart
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState
import net.minecraft.world.entity.Entity

// TODO: 1.21.4
class PosableGenericEntityModel : PosableEntityModel<PosableGenericEntityModel.GenericBedrockEntityRenderState>(ModelPart(listOf(), mapOf())) {

    class GenericBedrockEntityRenderState() : LivingEntityRenderState(), PosableEntityRenderState {
        lateinit var entity: GenericBedrockEntity
        lateinit var delegate: PokemonSideDelegate

        override fun entity(): Entity = entity
        override fun delegate(): PokemonSideDelegate = delegate
    }

    override fun setupEntityTypeContext(renderState: PosableEntityRenderState?) {
        super.setupEntityTypeContext(renderState)

        val entity = renderState?.entity()
        if (entity is GenericBedrockEntity) {
            context.put(RenderContext.ASPECTS, entity.aspects)
        }
    }
}