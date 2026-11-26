package com.islandstudio.neon.rework.core.datakey

import com.islandstudio.neon.shared.rework.core.di.IComponentProvider
import com.islandstudio.neon.shared.rework.core.di.getComponent
import com.islandstudio.neon.shared.rework.core.initialization.context.IPluginContext
import com.islandstudio.neon.shared.rework.core.io.resource.InternalResource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.*

open class DataKeyProvider(private val internalResource: InternalResource): IComponentProvider {
    private val loadedKeyProperties: Properties = Properties()
    private val pluginContext = getComponent<IPluginContext>()

    suspend fun load() {
        val resourceManager = pluginContext.resourceManager

        withContext(Dispatchers.IO) {
            try {
                loadedKeyProperties.load(resourceManager.getInternalResourceAsStream(internalResource))
            } catch (ex: Exception) {
                pluginContext.getPluginLogger().severe("Could not load the data key from internal resource!")
                ex.printStackTrace()
            }
        }
    }

    fun fromLoadedKeyProperties(keyName: String): String {
        return if (!loadedKeyProperties.keys.contains(keyName)) {
            keyName
        } else {
            loadedKeyProperties.getProperty(keyName)
        }
    }
}