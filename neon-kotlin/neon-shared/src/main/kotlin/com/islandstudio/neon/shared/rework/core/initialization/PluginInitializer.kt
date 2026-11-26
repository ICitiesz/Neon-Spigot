package com.islandstudio.neon.shared.rework.core.initialization

interface PluginInitializer {
    fun onLoad()

    fun onEnable()

    fun onDisable()
}