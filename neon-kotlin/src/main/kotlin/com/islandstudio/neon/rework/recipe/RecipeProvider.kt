package com.islandstudio.neon.rework.recipe

import com.islandstudio.neon.rework.core.datakey.DataKeyProvider
import com.islandstudio.neon.shared.experimental.utils.coroutines.BukkitTaskExecutor
import com.islandstudio.neon.shared.experimental.utils.coroutines.CloseableCoroutineScope
import com.islandstudio.neon.shared.rework.core.di.IComponentProvider
import com.islandstudio.neon.shared.rework.core.di.getComponent
import com.islandstudio.neon.shared.rework.core.initialization.context.IPluginContext
import com.islandstudio.neon.shared.rework.core.io.resource.InternalResource
import kotlinx.coroutines.Dispatchers
import org.bukkit.inventory.Recipe
import kotlin.reflect.KClass

abstract class RecipeProvider<T: RecipeBuilder>(private val recipeKClass: KClass<T>, internalResource: InternalResource):
    DataKeyProvider(internalResource), IComponentProvider
{
    private val pluginContext = getComponent<IPluginContext>()

    fun getAllRecipe(): ArrayList<Recipe> {
        return recipeKClass.sealedSubclasses
            .asSequence()
            .map { it.objectInstance as T }
            .mapNotNull { it.buildRecipe() }
            .toCollection(ArrayList())
    }

    fun registerRecipe() {
        CloseableCoroutineScope(Dispatchers.IO).launchAsCompletableDeferred {
            load()
        }.invokeOnCompletion {
            BukkitTaskExecutor.execute {
                getAllRecipe().forEach {
                    pluginContext.getServer().addRecipe(it)
                }
            }
        }
    }
}