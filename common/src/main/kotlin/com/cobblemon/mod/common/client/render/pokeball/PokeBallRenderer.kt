/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.client.render.pokeball

import com.cobblemon.mod.common.api.entity.EntitySideDelegate
import com.cobblemon.mod.common.api.entity.PokemonSideDelegate
import com.cobblemon.mod.common.client.entity.EmptyPokeBallClientDelegate
import com.cobblemon.mod.common.client.render.models.blockbench.pokeball.PosablePokeBallModel
import com.cobblemon.mod.common.client.render.models.blockbench.repository.RenderContext
import com.cobblemon.mod.common.client.render.models.blockbench.repository.VaryingModelRepository
import com.cobblemon.mod.common.client.render.state.PosableEntityRenderState
import com.cobblemon.mod.common.entity.pokeball.EmptyPokeBallEntity
import com.mojang.blaze3d.vertex.PoseStack
import com.mojang.math.Axis
import net.minecraft.client.Minecraft
import net.minecraft.client.model.geom.ModelPart
import net.minecraft.client.renderer.MultiBufferSource
import net.minecraft.client.renderer.RenderType
import net.minecraft.client.renderer.entity.EntityRenderer
import net.minecraft.client.renderer.entity.EntityRendererProvider
import net.minecraft.client.renderer.entity.ItemRenderer
import net.minecraft.client.renderer.entity.state.EntityRenderState
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState
import net.minecraft.client.renderer.texture.OverlayTexture
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.entity.Entity

class PokeBallRenderer(context: EntityRendererProvider.Context) : EntityRenderer<EmptyPokeBallEntity, PokeBallRenderer.PokeBallRenderState>(context) {
    class PokeBallRenderState() : LivingEntityRenderState(), PosableEntityRenderState {
        lateinit var entity: EmptyPokeBallEntity
        lateinit var delegate: EntitySideDelegate<*>

        override fun entity(): Entity = entity
        override fun delegate(): EntitySideDelegate<*> = delegate
    }

    val model = PosablePokeBallModel()

    fun getTextureLocation(pEntity: EmptyPokeBallEntity): ResourceLocation {
        return VaryingModelRepository.getTexture(pEntity.pokeBall.name, pEntity.delegate as EmptyPokeBallClientDelegate)
    }

    // TODO: 1.21.4
    override fun render(
        entityRenderState: PokeBallRenderState,
        poseStack: PoseStack,
        buffer: MultiBufferSource,
        packedLight: Int
    ) {
        val entity = entityRenderState.entity;
        val state = entity.delegate as EmptyPokeBallClientDelegate
        this.model.context.put(RenderContext.POSABLE_STATE, state)
        this.model.context.put(RenderContext.ASPECTS, entity.aspects)
        state.currentAspects = entity.aspects
        val model = VaryingModelRepository.getPoser(entity.pokeBall.name, state)
        this.model.posableModel = model
        this.model.posableModel.context = this.model.context
        this.model.setupEntityTypeContext(entityRenderState)
        this.model.context.put(RenderContext.RENDER_STATE, RenderContext.RenderState.WORLD)
        poseStack.pushPose()
        poseStack.mulPose(Axis.YP.rotationDegrees(entityRenderState.yRot))
        poseStack.scale(0.7F, -0.7F, -0.7F)
        val vertexConsumer = ItemRenderer.getFoilBuffer(buffer, RenderType.entityCutout(getTextureLocation(entity)), false, false)
        state.updatePartialTicks(Minecraft.getInstance().deltaTracker.realtimeDeltaTicks)
        model.setLayerContext(buffer, state, VaryingModelRepository.getLayers(entity.pokeBall.name, state))
        this.model.setupAnim(entityRenderState)
        this.model.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, -0x1)

        model.green = 1F
        model.blue = 1F
        model.red = 1F

        model.resetLayerContext()

        poseStack.popPose()
        super.render(entityRenderState, poseStack, buffer, packedLight)
    }

    override fun extractRenderState(entity: EmptyPokeBallEntity, entityRenderState: PokeBallRenderState, f: Float) {
        entityRenderState.entity = entity
        super.extractRenderState(entity, entityRenderState, f)
    }

    override fun createRenderState(): PokeBallRenderState {
        return PokeBallRenderState()
    }
}