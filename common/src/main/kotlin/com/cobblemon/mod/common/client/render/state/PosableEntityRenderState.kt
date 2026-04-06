package com.cobblemon.mod.common.client.render.state

import com.cobblemon.mod.common.api.entity.EntitySideDelegate
import net.minecraft.world.entity.Entity

interface PosableEntityRenderState {
    fun partialTicks(): Float
    fun entity(): Entity
    fun delegate(): EntitySideDelegate<*>
}