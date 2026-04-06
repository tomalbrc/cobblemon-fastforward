/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.client.render.boat

import com.cobblemon.mod.common.client.render.boat.CobblemonBoatRenderer.CobblemonBoatRenderState
import com.cobblemon.mod.common.entity.boat.CobblemonBoatEntity
import com.cobblemon.mod.common.entity.boat.CobblemonBoatType
import com.cobblemon.mod.common.util.cobblemonResource
import com.mojang.blaze3d.vertex.PoseStack
import com.mojang.math.Axis
import net.minecraft.client.model.BoatModel
import net.minecraft.client.model.Model
import net.minecraft.client.model.geom.ModelLayerLocation
import net.minecraft.client.model.geom.ModelLayers
import net.minecraft.client.renderer.MultiBufferSource
import net.minecraft.client.renderer.RenderType
import net.minecraft.client.renderer.entity.EntityRenderer
import net.minecraft.client.renderer.entity.EntityRendererProvider
import net.minecraft.client.renderer.entity.state.BoatRenderState
import net.minecraft.client.renderer.texture.OverlayTexture
import net.minecraft.resources.ResourceLocation
import net.minecraft.util.Mth
import org.joml.Quaternionf
import kotlin.math.max

class CobblemonBoatRenderer(val ctx: EntityRendererProvider.Context, val hasChest: Boolean) :
    EntityRenderer<CobblemonBoatEntity, CobblemonBoatRenderState>(ctx) { // TODO: 1.21.4 custom boat render state?
    private var waterPatchModel: Model.Simple = Model.Simple(ctx.bakeLayer(ModelLayers.BOAT_WATER_PATCH)) { _ -> RenderType.waterMask() }
    private val boatModels = hashMapOf<CobblemonBoatType, Pair<ResourceLocation, ModelLayerLocation>>()

    class CobblemonBoatRenderState() : BoatRenderState() {
        var model: BoatModel? = null
        var boatType: CobblemonBoatType? = null
    }

    init {
        this.shadowRadius = 0.8F
        CobblemonBoatType.entries.forEach { type ->
            this.boatModels[type] = generateTextureIdentifier(type, this.hasChest) to createBoatModelLayer(type, this.hasChest)
        }
    }

    override fun render(
        entity: CobblemonBoatRenderState,
        matrices: PoseStack,
        vertexConsumers: MultiBufferSource,
        light: Int
    ) {
        if (entity.model == null) entity.model = BoatModel(ctx.bakeLayer(boatModels[entity.boatType]?.second))

        matrices.pushPose()
        matrices.translate(0F, 0.375F, 0F)
        matrices.mulPose(Axis.YP.rotationDegrees(180F - entity.yRot))
        val h = entity.hurtTime
        val j = entity.damageTime.coerceAtLeast(0F)
        if (h > 0F) {
            matrices.mulPose(Axis.XP.rotationDegrees(Mth.sin(h) * h * j / 10F * entity.hurtDir))
        }
        val k = entity.bubbleAngle
        if (!Mth.equal(k, 0F)) {
            matrices.mulPose(Quaternionf().setAngleAxis(entity.bubbleAngle * 0.017453292F, 1F, 0F, 1F))
        }
        val (identifier, entityModel) = this.boatModels[entity.boatType]!!
        matrices.scale(-1F, -1F, 1F)
        matrices.mulPose(Axis.YP.rotationDegrees(90F))
        entity.model?.setupAnim(entity)
        val vertexConsumer = vertexConsumers.getBuffer(entity.model!!.renderType(identifier))
        entity.model?.renderToBuffer(matrices, vertexConsumer, light, OverlayTexture.NO_OVERLAY, -0x1)
        if (!entity.isUnderWater) {
            val vertexConsumer2 = vertexConsumers.getBuffer(RenderType.waterMask())
            waterPatchModel.renderToBuffer(matrices, vertexConsumer2, light, OverlayTexture.NO_OVERLAY)
        }
        matrices.popPose()
        super.render(entity, matrices, vertexConsumers, light)
    }

    override fun extractRenderState(
        entity: CobblemonBoatEntity,
        entityRenderState: CobblemonBoatRenderState,
        f: Float
    ) {
        entityRenderState.yRot = entity.getYRot(f)
        entityRenderState.hurtTime = entity.hurtTime.toFloat() - f
        entityRenderState.hurtDir = entity.hurtDir
        entityRenderState.damageTime = max(entity.damage - f, 0.0f)
        entityRenderState.bubbleAngle = entity.getBubbleAngle(f)
        entityRenderState.isUnderWater = entity.isUnderWater
        entityRenderState.rowingTimeLeft = entity.getRowingTime(0, f)
        entityRenderState.rowingTimeRight = entity.getRowingTime(1, f)
        entityRenderState.boatType = entity.boatType
        super.extractRenderState(entity, entityRenderState, f)
    }

    override fun createRenderState(): CobblemonBoatRenderState {
        return CobblemonBoatRenderState()
    }

    companion object {
        private fun generateTextureIdentifier(type: CobblemonBoatType, hasChest: Boolean): ResourceLocation {
            val boatSubPath = if (hasChest) "chest_boat" else "boat"
            val path = "textures/entity/$boatSubPath/${type.name.lowercase()}.png"
            return cobblemonResource(path)
        }

        internal fun createBoatModelLayer(type: CobblemonBoatType, hasChest: Boolean): ModelLayerLocation {
            val boatSubPath = if (hasChest) "chest_boat" else "boat"
            val path = "$boatSubPath/${type.name.lowercase()}"
            return ModelLayerLocation(cobblemonResource(path), "main")
        }
    }
}