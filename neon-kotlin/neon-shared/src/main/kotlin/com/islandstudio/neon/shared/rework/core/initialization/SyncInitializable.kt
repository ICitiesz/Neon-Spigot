package com.islandstudio.neon.shared.rework.core.initialization

interface SyncInitializable<T> {
    fun initialize(vararg parameters: Any): T
}