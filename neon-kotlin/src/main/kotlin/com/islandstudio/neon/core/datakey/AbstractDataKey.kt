package com.islandstudio.neon.core.datakey

import com.islandstudio.neon.rework.core.datakey.DataKeyManager
import com.islandstudio.neon.shared.rework.core.di.IComponentProvider
import com.islandstudio.neon.shared.rework.core.di.getComponent
import com.islandstudio.neon.shared.rework.core.initialization.context.IPluginContext
import org.bukkit.NamespacedKey

abstract class AbstractDataKey(keyName: String): IComponentProvider {
    private val pluginContext = getComponent<IPluginContext>()
    private val dataKeyManager = getComponent<DataKeyManager>()

    val dataKey = NamespacedKey(pluginContext.mainPluginInstance, dataKeyManager.fromProperty(keyName))
}