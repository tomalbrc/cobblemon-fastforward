/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.client.render.generic

import com.cobblemon.mod.common.client.entity.GenericBedrockClientDelegate
import com.cobblemon.mod.common.client.render.models.blockbench.generic.PosableGenericEntityModel
import com.cobblemon.mod.common.client.render.models.blockbench.repository.VaryingModelRepository
import com.cobblemon.mod.common.client.render.state.GenericBedrockEntityRenderState
import com.cobblemon.mod.common.entity.generic.GenericBedrockEntity
import com.mojang.blaze3d.vertex.PoseStack
import com.mojang.math.Axis
import net.minecraft.client.renderer.MultiBufferSource
import net.minecraft.client.renderer.RenderType
import net.minecraft.client.renderer.entity.EntityRenderer
import net.minecraft.client.renderer.entity.EntityRendererProvider
import net.minecraft.client.renderer.texture.OverlayTexture

// TODO: 1.21.4
class GenericBedrockRenderer(context: EntityRendererProvider.Context) : EntityRenderer<GenericBedrockEntity, GenericBedrockEntityRenderState>(context) {
    val model = PosableGenericEntityModel()

    fun getTextureLocation(entity: GenericBedrockEntity) = VaryingModelRepository.getTexture(entity.category, (entity.delegate as GenericBedrockClientDelegate))

    override fun render(
        entityRenderState: GenericBedrockEntityRenderState,
        poseStack: PoseStack,
        buffer: MultiBufferSource,
        packedLight: Int
    ) {
        if (entityRenderState.isInvisible) {
            return
        }

        val state = entityRenderState.entity.delegate as GenericBedrockClientDelegate
        state.currentAspects = entityRenderState.entity.aspects
        val model = VaryingModelRepository.getPoser(entityRenderState.entity.category, state)
        this.model.posableModel = model
        model.context = this.model.context
        this.model.setupEntityTypeContext(entityRenderState)
        poseStack.pushPose()
        poseStack.scale(1.0F, -1.0F, 1.0F)
        poseStack.scale(entityRenderState.entity.scale, entityRenderState.entity.scale, entityRenderState.entity.scale)
        poseStack.mulPose(Axis.YP.rotationDegrees(entityRenderState.yRot))
        val vertexConsumer = buffer.getBuffer(RenderType.entityCutout(getTextureLocation(entityRenderState.entity)))

        state.updatePartialTicks(entityRenderState.partialTicks())
        model.setLayerContext(buffer, state, VaryingModelRepository.getLayers(entityRenderState.entity.category, state))
        this.model.setupAnim(entityRenderState)
        this.model.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, -0x1)

        model.green = 1F
        model.blue = 1F
        model.red = 1F

        model.resetLayerContext()

        poseStack.popPose()
        super.render(entityRenderState, poseStack, buffer, packedLight)
    }

    override fun extractRenderState(
        entity: GenericBedrockEntity,
        entityRenderState: GenericBedrockEntityRenderState,
        f: Float
    ) {
        entityRenderState.entity = entity
        entityRenderState.delegate = entity.delegate
        entityRenderState.partialTicks = f;
        super.extractRenderState(entity, entityRenderState, f)
    }

    override fun createRenderState(): GenericBedrockEntityRenderState {
        return GenericBedrockEntityRenderState()
    }
}