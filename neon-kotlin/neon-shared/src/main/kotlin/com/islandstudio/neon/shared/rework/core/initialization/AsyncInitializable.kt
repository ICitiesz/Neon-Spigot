package com.islandstudio.neon.shared.rework.core.initialization

interface AsyncInitializable<T> {
    suspend fun initializeAysnc(vararg parameters: Any): T
}