/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.client.render.npc

import com.cobblemon.mod.common.client.entity.NPCClientDelegate
import com.cobblemon.mod.common.client.render.item.HeldItemRenderer
import com.cobblemon.mod.common.client.render.models.blockbench.PosableEntityModel
import com.cobblemon.mod.common.client.render.models.blockbench.npc.PosableNPCModel
import com.cobblemon.mod.common.client.render.models.blockbench.repository.RenderContext
import com.cobblemon.mod.common.client.render.models.blockbench.repository.VaryingModelRepository
import com.cobblemon.mod.common.entity.npc.NPCEntity
import com.mojang.blaze3d.vertex.PoseStack
import net.minecraft.client.model.geom.ModelPart
import net.minecraft.client.renderer.MultiBufferSource
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context
import net.minecraft.client.renderer.entity.LivingEntityRenderer
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ItemStack
import kotlin.math.min

class NPCRenderer(context: Context) : LivingEntityRenderer<NPCEntity, NPCRenderState, PosableNPCModel>(
    context,
    PosableNPCModel(ModelPart(listOf(), mapOf())),
    0.5f
) {
    private val heldItemRenderer = HeldItemRenderer()

    // 1. Tell Minecraft which state class to use
    override fun createRenderState(): NPCRenderState {
        return NPCRenderState()
    }

    override fun extractRenderState(entity: NPCEntity, state: NPCRenderState, partialTick: Float) {
        super.extractRenderState(entity, state, partialTick)

        val clientDelegate = entity.delegate as NPCClientDelegate

        state.clientDelegate = clientDelegate
        state.resourceIdentifier = entity.resourceIdentifier
        state.renderScale = entity.renderScale
        state.modelScale = entity.npc.modelScale
        state.deathTime = entity.deathTime

        clientDelegate.currentAspects = entity.aspects
        clientDelegate.updatePartialTicks(partialTick)

        this.shadowRadius = kotlin.math.min(
            (entity.boundingBox.maxX - entity.boundingBox.minX),
            (entity.boundingBox.maxZ - entity.boundingBox.minZ)
        ).toFloat() / 1.5F
    }

    // state.renderScale

    override fun render(
        state: NPCRenderState,
        poseMatrix: PoseStack,
        buffer: MultiBufferSource,
        packedLight: Int
    ) {
        val clientDelegate = state.clientDelegate ?: return
        val resourceId = state.resourceIdentifier ?: return

        val model = VaryingModelRepository.getPoser(resourceId, clientDelegate)
        this.model.posableModel = model
        model.context = this.model.context

        //this.model.setupEntityTypeContext(state)

        this.model.context.put(RenderContext.TEXTURE, getTextureLocation(state))

        model.setLayerContext(buffer, clientDelegate, VaryingModelRepository.getLayers(resourceId, clientDelegate))

        poseMatrix.pushPose()

        poseMatrix.scale(state.modelScale, state.modelScale, state.modelScale)
        poseMatrix.scale(state.renderScale, state.renderScale, state.renderScale)

        super.render(state, poseMatrix, buffer, packedLight)
        poseMatrix.popPose()

        model.red = 1F
        model.green = 1F
        model.blue = 1F
        model.resetLayerContext()

        if (state.deathTime < 1) {
            //heldItemRenderer.renderOnModel(
            //    state.mainHandItem,
            //    clientDelegate,
            //    poseMatrix,
            //    buffer,
            //    packedLight,
            //    false,
            //    /* entity/state = */ null
            //)
        }
    }

    override fun getTextureLocation(livingEntityRenderState: NPCRenderState): ResourceLocation? {
        return livingEntityRenderState.resourceIdentifier
    }

    override fun shouldShowName(livingEntity: NPCEntity, d: Double): Boolean {
        if (livingEntity.hideNameTag) {
            return false
        }

        return super.shouldShowName(livingEntity, d)
    }
}