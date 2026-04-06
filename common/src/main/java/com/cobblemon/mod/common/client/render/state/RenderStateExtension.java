package com.cobblemon.mod.common.client.render.state;

import org.jetbrains.annotations.Nullable;

public interface RenderStateExtension {
    default <T> void setStateValue(RenderStateKey<T> key, T value) {
        throw new AssertionError("Oh no");
    }

    default <T> @Nullable T getStateValue(RenderStateKey<T> key) {
        throw new AssertionError("Oh no");
    }
}