package com.islandstudio.neon.shared.rework.core.initialization

import com.islandstudio.neon.shared.rework.core.feature.FeatureManager

interface PluginInitializer {
    val featureManagerProvider: FeatureManager.Companion.FeatureManagerProvider

    fun onLoad()

    fun onEnable()

    fun onDisable()
}