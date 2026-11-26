package com.islandstudio.neon.shared.rework.core.context

import com.islandstudio.neon.shared.rework.core.feature.FeatureManager
import org.bukkit.plugin.Plugin

interface PluginProvider: Plugin {
    fun getFeatureManagerProvider(): FeatureManager.Companion.FeatureManagerProvider
}