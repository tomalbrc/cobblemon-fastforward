/*
 * Copyright (C) 2023 Cobblemon Contributors
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.cobblemon.mod.common.mixin.invoker;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@SuppressWarnings("unused")
@Mixin(Blocks.class)
public interface BlocksInvoker {
    @Invoker("logProperties")
    static BlockBehaviour.Properties createLogBlock(MapColor mapColor, MapColor mapColor2, SoundType soundType) {
        throw new UnsupportedOperationException();
    }

    @Invoker("leavesProperties")
    static BlockBehaviour.Properties createLeavesBlock(SoundType soundGroup) {
        throw new UnsupportedOperationException();
    }

    @Invoker("buttonProperties")
    static BlockBehaviour.Properties createWoodenButtonBlock() {
        throw new UnsupportedOperationException();
    }

    @Invoker("flowerPotProperties")
    static BlockBehaviour.Properties createFlowerPotBlock() {
        throw new UnsupportedOperationException();
    }

}