/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.client.render.models.blockbench.generic

import com.cobblemon.mod.common.client.render.models.blockbench.PosableEntityModel
import com.cobblemon.mod.common.client.render.models.blockbench.repository.RenderContext
import com.cobblemon.mod.common.client.render.state.GenericBedrockEntityRenderState
import com.cobblemon.mod.common.client.render.state.PosableEntityRenderState
import com.cobblemon.mod.common.entity.generic.GenericBedrockEntity
import net.minecraft.client.model.geom.ModelPart

// TODO: 1.21.4
class PosableGenericEntityModel : PosableEntityModel<GenericBedrockEntityRenderState>(ModelPart(listOf(), mapOf())) {

    override fun setupEntityTypeContext(renderState: PosableEntityRenderState?) {
        super.setupEntityTypeContext(renderState)

        val entity = renderState?.entity()
        if (entity is GenericBedrockEntity) {
            context.put(RenderContext.ASPECTS, entity.aspects)
        }
    }
}