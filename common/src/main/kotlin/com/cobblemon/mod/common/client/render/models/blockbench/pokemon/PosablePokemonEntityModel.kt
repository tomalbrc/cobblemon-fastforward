/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.client.render.models.blockbench.pokemon

import com.cobblemon.mod.common.client.MountedPokemonAnimationRenderController
import com.cobblemon.mod.common.client.entity.PokemonClientDelegate
import com.cobblemon.mod.common.client.render.models.blockbench.PosableEntityModel
import com.cobblemon.mod.common.client.render.models.blockbench.PosableState
import com.cobblemon.mod.common.client.render.models.blockbench.repository.RenderContext
import com.cobblemon.mod.common.client.render.models.blockbench.repository.VaryingModelRepository
import com.cobblemon.mod.common.client.render.pokemon.PokemonRenderer
import com.cobblemon.mod.common.client.render.state.PosableEntityRenderState
import net.minecraft.client.model.geom.ModelPart
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState
import net.minecraft.util.Mth
import net.minecraft.world.phys.Vec3

class PosablePokemonEntityModel(modelPart: ModelPart) : PosableEntityModel<LivingEntityRenderState>(modelPart) {
    override fun setupEntityTypeContext(renderState: PosableEntityRenderState?) {
        super.setupEntityTypeContext(renderState)
        (renderState as? PokemonRenderer.PokemonRenderState)?.let {
            context.put(RenderContext.SCALE, it.pokemon.form.baseScale)
            context.put(RenderContext.SPECIES, it.pokemon.species.resourceIdentifier)
            context.put(RenderContext.ASPECTS, it.pokemon.aspects)
            VaryingModelRepository.getTexture(it.pokemon.species.resourceIdentifier, it.delegate as PokemonClientDelegate)
                .let { texture -> context.put(RenderContext.TEXTURE, texture) }
        }
    }

    // TODO: This is a bit of a hack, but it works for now. We should find a better way to do this.
    override fun getTicksForAnimation(
        renderState: LivingEntityRenderState,
        limbSwing: Float,
        limbSwingAmount: Float,
        ageInTicks: Float,
        headYaw: Float,
        headPitch: Float
    ): Float {
        if (renderState !is PosableEntityRenderState)
            return 0.1f;

        val delegate = renderState.delegate() as? PosableState
        val forcedTick = MountedPokemonAnimationRenderController.getPartialTick(renderState.entity())
        if (delegate == null || forcedTick == null) {
            return ageInTicks
        }
        delegate.updatePartialTicks(forcedTick)
        val entityPos = Vec3(
            Mth.lerp(forcedTick.toDouble(), renderState.x, renderState.x),
            Mth.lerp(forcedTick.toDouble(), renderState.y, renderState.y),
            Mth.lerp(forcedTick.toDouble(), renderState.z, renderState.z)
        )
        delegate.updateLocatorPosition(entityPos)
        return forcedTick
    }
}