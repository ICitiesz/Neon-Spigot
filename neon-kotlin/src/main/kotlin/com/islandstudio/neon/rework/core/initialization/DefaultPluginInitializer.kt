package com.islandstudio.neon.rework.core.initialization

import com.islandstudio.neon.core.datakey.container.DataContainerManager
import com.islandstudio.neon.core.di.module.NeonModule
import com.islandstudio.neon.persistence.DatabaseManager
import com.islandstudio.neon.rework.core.datakey.DataKeyManager
import com.islandstudio.neon.rework.core.nms.NmsManagerRework
import com.islandstudio.neon.rework.features.furnaceplus.FurnacePlus
import com.islandstudio.neon.shared.experimental.utils.coroutines.CloseableCoroutineScope
import com.islandstudio.neon.shared.rework.core.context.PluginProvider
import com.islandstudio.neon.shared.rework.core.di.IComponentProvider
import com.islandstudio.neon.shared.rework.core.di.PluginDIManager
import com.islandstudio.neon.shared.rework.core.di.getKoinContext
import com.islandstudio.neon.shared.rework.core.feature.FeatureManager
import com.islandstudio.neon.shared.rework.core.feature.FeatureRegistry
import com.islandstudio.neon.shared.rework.core.initialization.NeonClassLoader
import com.islandstudio.neon.shared.rework.core.initialization.PluginInitializer
import com.islandstudio.neon.shared.rework.core.initialization.context.IPluginContext
import com.islandstudio.neon.shared.rework.core.initialization.context.PluginContext
import com.islandstudio.neon.shared.utils.data.DataUtil
import com.islandstudio.neon.util.NeonColor
import com.islandstudio.neon.util.PluginProxyFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import org.bukkit.Bukkit
import org.koin.ksp.generated.module
import java.io.File

class DefaultPluginInitializer(private val pluginContext: PluginContext): PluginInitializer, IComponentProvider {
    companion object {
        private val INITIALIZER_CLASS_PATH = this.javaClass.enclosingClass.name

        fun load(bootstrapScopedPluginContext: IPluginContext, neonClassLoader: NeonClassLoader): PluginInitializer {
            bootstrapScopedPluginContext.getPluginLogger().info("Loading plugin initializer......")

            val pluginContextClass = neonClassLoader.loadClass(PluginContext::class.java.name, true)
            val pluginInstanceClass = neonClassLoader.loadClass(PluginProvider::class.java.name)

            val pluginScopedPluginContext = pluginContextClass.run {
                val pluginInstanceProxy = PluginProxyFactory.createProxyInstance(neonClassLoader, pluginInstanceClass, bootstrapScopedPluginContext.mainPluginInstance)

                this.getDeclaredConstructor(pluginInstanceClass, File::class.java).newInstance(pluginInstanceProxy, bootstrapScopedPluginContext.mainPluginFile)
            }

            val pluginInitializerProxy = neonClassLoader.loadClass(INITIALIZER_CLASS_PATH).getDeclaredConstructor(pluginContextClass).newInstance(pluginScopedPluginContext)
                .run {
                    PluginProxyFactory.createProxyInstance(neonClassLoader.parent, PluginInitializer::class.java, this)
                }

            return DataUtil.asType<PluginInitializer>(pluginInitializerProxy)
        }
    }

    private val neonVersionText = "${NeonColor.DefinedColor.CyanBlue.color}${NeonColor.DefinedColor.Bold.color}v${pluginContext.mainPluginInstance.description.version}${NeonColor.DefinedColor.Reset.color}"
    private val initCloseableCoroutineScope = CloseableCoroutineScope(Dispatchers.IO)
    private val featureRegistry = FeatureRegistry()
    private val featureManager = FeatureManager.initialize(featureRegistry)

    /*
        *        _____                                                      _____
                {_____}                                                    {_____}
                 | ~ |~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~| ~ |
                 | ~ |  +================================================+  | ~ |
                 | ~ |  ░████    ░███  ░████████    ░████    ░████    ░███  | ~ |
                 | ~ |  ░███░███ ░███  ░███      ░███   ░███ ░███░███ ░███  | ~ |
                 | ~ |  ░███ ░███░███  ░███████  ░███   ░███ ░███ ░███░███  | ~ |
                 | ~ |  ░███   ░█████  ░███      ░███   ░███ ░███   ░█████  | ~ |
                 | ~ |  ░███    ░████  ░████████    ░████    ░███    ░████  | ~ |
                 | ~ |  +================================================+  | ~ |
                 |___|~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~|___|
                {_____}              ()                   ()               {_____}
                                      ++=================++
                                      ||   ~ STARTED ~   ||
                                      || ~ v1.11-pre_1 ~ ||
                                      ++=================++

        *
        * */

    private val NEON_ON_ENABLED_TITLE = "\n" + """
                 ${NeonColor.DefinedColor.Yellow.color}_____                                                                _____
                ${NeonColor.DefinedColor.Yellow.color}{_____}                                                              {_____}
                 ${NeonColor.DefinedColor.Purple.color}| ~ |${NeonColor.DefinedColor.Orange.color}~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}| ~ |  ${NeonColor.DefinedColor.LightGreen.color}+==========================================================+  ${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}| ~ |          ${NeonColor.DefinedColor.CyanBlue.color}░███    ░██ ░███████    ░███    ░███    ░██           ${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}| ~ |          ${NeonColor.DefinedColor.CyanBlue.color}░████   ░██ ░██       ░██  ░██  ░████   ░██           ${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}| ~ |          ${NeonColor.DefinedColor.CyanBlue.color}░██ ░██ ░██ ░██████  ░██    ░██ ░██ ░██ ░██           ${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}| ~ |          ${NeonColor.DefinedColor.CyanBlue.color}░██   ░████ ░██       ░██  ░██  ░██   ░████           ${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}| ~ |          ${NeonColor.DefinedColor.CyanBlue.color}░██    ░███ ░███████    ░███    ░██    ░███           ${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}| ~ |  ${NeonColor.DefinedColor.LightGreen.color}+==========================================================+  ${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}|___|${NeonColor.DefinedColor.Orange.color}~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~${NeonColor.DefinedColor.Purple.color}|___|
                ${NeonColor.DefinedColor.Yellow.color}{_____}${NeonColor.DefinedColor.Reset.color}                  ()                     ()                   ${NeonColor.DefinedColor.Yellow.color}{_____}${NeonColor.DefinedColor.Reset.color}
                                         ++=====================++
                                         ||     ~ ${NeonColor.DefinedColor.Green.color}${NeonColor.DefinedColor.Bold.color}STARTED${NeonColor.DefinedColor.Reset.color} ~     ||
                                         ||   ~ $neonVersionText ~   ||
                                         ++=====================++
        """.trimIndent() + "\n"

    private val NEON_ON_DISABLED_TITLE = "\n" + """
                 ${NeonColor.DefinedColor.Yellow.color}_____                                                                _____
                ${NeonColor.DefinedColor.Yellow.color}{_____}                                                              {_____}
                 ${NeonColor.DefinedColor.Purple.color}| ~ |${NeonColor.DefinedColor.Orange.color}~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}| ~ |  ${NeonColor.DefinedColor.LightGreen.color}+==========================================================+  ${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}| ~ |          ${NeonColor.DefinedColor.CyanBlue.color}░███    ░██ ░███████    ░███    ░███    ░██           ${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}| ~ |          ${NeonColor.DefinedColor.CyanBlue.color}░████   ░██ ░██       ░██  ░██  ░████   ░██           ${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}| ~ |          ${NeonColor.DefinedColor.CyanBlue.color}░██ ░██ ░██ ░██████  ░██    ░██ ░██ ░██ ░██           ${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}| ~ |          ${NeonColor.DefinedColor.CyanBlue.color}░██   ░████ ░██       ░██  ░██  ░██   ░████           ${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}| ~ |          ${NeonColor.DefinedColor.CyanBlue.color}░██    ░███ ░███████    ░███    ░██    ░███           ${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}| ~ |  ${NeonColor.DefinedColor.LightGreen.color}+==========================================================+  ${NeonColor.DefinedColor.Purple.color}| ~ |
                 ${NeonColor.DefinedColor.Purple.color}|___|${NeonColor.DefinedColor.Orange.color}~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~${NeonColor.DefinedColor.Purple.color}|___|
                ${NeonColor.DefinedColor.Yellow.color}{_____}${NeonColor.DefinedColor.Reset.color}                  ()                     ()                   ${NeonColor.DefinedColor.Yellow.color}{_____}${NeonColor.DefinedColor.Reset.color}
                                         ++=====================++
                                         ||     ~ ${NeonColor.DefinedColor.Red.color}${NeonColor.DefinedColor.Bold.color}DISABLED${NeonColor.DefinedColor.Reset.color} ~    ||
                                         ||   ~ $neonVersionText ~   ||
                                         ++=====================++
        """.trimIndent() + "\n"

    init {
        PluginDIManager.start(
            pluginContext,
            NeonModule().module,
        )
    }

    private val databaseManager = DatabaseManager(pluginContext)
    private var onLoadJob: Job? = null

    override fun onLoad() {
        onLoadJob = initCloseableCoroutineScope.launchJob {
            initCloseableCoroutineScope.launchAsCompletableDeferred {
                /* Dynamic attach feature manager instance to the Koin */
                getKoinContext().declare(featureManager)

                /* Stage 1: Load code message */
                pluginContext.loadCodeMessages()

                /* Stage 2: Initialize data container manager */
                featureRegistry.registerFeature(DataContainerManager.initializeAysnc())

                DataKeyManager.runSuspend()

                /* Stage 3: Initialize database manager */
                val databaseManagerInitJob = async {
                    getKoinContext().declare(databaseManager)
                    databaseManager.runSuspend()
                }

                /* Stage 4: Initialize NMS manager */
                val nmsManagerInitJob = async {
                    val nmsManagerRework = NmsManagerRework.initializeAysnc()

                    featureRegistry.registerFeature(nmsManagerRework)
                }

                awaitAll(databaseManagerInitJob, nmsManagerInitJob)

//                async {
//                    PermissionManager().runSuspend()
//                }.await()


            }.await()
        }
    }

    override fun onEnable() {
        onLoadJob?.invokeOnCompletion {
            Bukkit.getScheduler().runTask(pluginContext.mainPluginInstance, Runnable {
                //RoleManagerNew().run()
                featureRegistry.registerFeature(FurnacePlus.initialize())
            })
//            GuiManager().run()
//            PlayerSessionManagerNew().run()
//            CommandManager().run()

            pluginContext.getServer().consoleSender.sendMessage(NEON_ON_ENABLED_TITLE)
        }
    }

    override fun onDisable() {
        //neonDatabaseManager.close()
        PluginDIManager.close()
        pluginContext.getServer().consoleSender.sendMessage(NEON_ON_DISABLED_TITLE)
    }
}