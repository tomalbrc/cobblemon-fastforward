package com.cobblemon.mod.common.client.render.npc

import com.cobblemon.mod.common.client.entity.NPCClientDelegate
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ItemStack

class NPCRenderState : LivingEntityRenderState() {
    var clientDelegate: NPCClientDelegate? = null
    var resourceIdentifier: ResourceLocation? = null
    var modelScale: Float = 1.0f
    var renderScale: Float = 1.0f
    var deathTime: Int = 0

    var mainHandItem: ItemStack = ItemStack.EMPTY
}