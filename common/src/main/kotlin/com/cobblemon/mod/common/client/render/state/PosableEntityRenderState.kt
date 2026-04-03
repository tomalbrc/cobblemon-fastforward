package com.cobblemon.mod.common.client.render.state

import com.cobblemon.mod.common.api.entity.EntitySideDelegate
import com.cobblemon.mod.common.api.entity.PokemonSideDelegate
import net.minecraft.world.entity.Entity

interface PosableEntityRenderState {
    fun entity(): Entity
    fun delegate(): EntitySideDelegate<*>
}