/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.client.render.state

import com.cobblemon.mod.common.client.entity.NPCClientDelegate
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.entity.Entity
import net.minecraft.world.item.ItemStack

class NPCRenderState : LivingEntityRenderState() {
    var clientDelegate: NPCClientDelegate? = null
    var resourceIdentifier: ResourceLocation? = null
    var modelScale: Float = 1.0f
    var renderScale: Float = 1.0f
    var mainHandItem: ItemStack = ItemStack.EMPTY

    fun entity(): Entity {
        return clientDelegate?.npcEntity!!
    }

    fun delegate(): NPCClientDelegate {
        return clientDelegate!!
    }
}