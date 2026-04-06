package com.cobblemon.mod.common.client.render.state

import com.cobblemon.mod.common.api.entity.EntitySideDelegate
import com.cobblemon.mod.common.entity.generic.GenericBedrockEntity
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState
import net.minecraft.world.entity.Entity

class GenericBedrockEntityRenderState() : LivingEntityRenderState(), PosableEntityRenderState {
    lateinit var entity: GenericBedrockEntity
    lateinit var delegate: EntitySideDelegate<*>
    var partialTicks = 0f

    override fun entity(): Entity = entity
    override fun delegate(): EntitySideDelegate<*> = delegate
    override fun partialTicks(): Float = partialTicks
}