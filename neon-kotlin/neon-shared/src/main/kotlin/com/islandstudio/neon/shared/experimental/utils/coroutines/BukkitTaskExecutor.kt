package com.islandstudio.neon.shared.experimental.utils.coroutines

import com.islandstudio.neon.shared.rework.core.di.IComponentProvider
import com.islandstudio.neon.shared.rework.core.di.getComponent
import com.islandstudio.neon.shared.rework.core.initialization.context.IPluginContext
import kotlinx.coroutines.Runnable
import org.bukkit.Bukkit

object BukkitTaskExecutor: IComponentProvider {
    private val pluginContext = getComponent<IPluginContext>()

    fun execute(block: () -> Unit) {
        Bukkit.getScheduler().runTask(pluginContext.mainPluginInstance, Runnable(block))
    }

    fun executeLater(delays: Long, block: () -> Unit) {
        Bukkit.getScheduler().runTaskLater(pluginContext.mainPluginInstance, Runnable(block), delays)
    }
}