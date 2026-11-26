package com.islandstudio.neon.rework.core.datakey.container

import com.islandstudio.neon.rework.core.datakey.DataKeyProvider
import com.islandstudio.neon.shared.rework.core.di.IComponentProvider
import com.islandstudio.neon.shared.rework.core.di.getComponent
import com.islandstudio.neon.shared.rework.core.initialization.context.IPluginContext
import org.bukkit.NamespacedKey
import org.bukkit.persistence.PersistentDataType

abstract class AbstractDataContainerType<T>(dataKeyProvider: DataKeyProvider, keyName: String): IComponentProvider {
    private val pluginContext = getComponent<IPluginContext>()
    val dataKey = NamespacedKey(pluginContext.mainPluginInstance, dataKeyProvider.fromLoadedKeyProperties(keyName))

    abstract val persistentDataType: PersistentDataType<*, T>
}