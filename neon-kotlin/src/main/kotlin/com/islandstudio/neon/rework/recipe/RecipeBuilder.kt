package com.islandstudio.neon.rework.recipe

import com.islandstudio.neon.recipe.NMaterial
import com.islandstudio.neon.rework.core.datakey.DataKeyProvider
import com.islandstudio.neon.shared.rework.core.di.IComponentProvider
import com.islandstudio.neon.shared.rework.core.di.getComponent
import com.islandstudio.neon.shared.rework.core.initialization.context.IPluginContext
import org.bukkit.NamespacedKey
import org.bukkit.inventory.Recipe

abstract class RecipeBuilder(dataKeyProvider: DataKeyProvider, keyName: String): IComponentProvider {
    protected val pluginContext = getComponent<IPluginContext>()

    val dataKey = NamespacedKey(pluginContext.mainPluginInstance, dataKeyProvider.fromLoadedKeyProperties(keyName))

    abstract val resultMaterial: NMaterial
    open val resultAmount: Int = 1
    abstract val ingredients: HashSet<NMaterial>

    abstract fun buildRecipe(): Recipe?

    protected fun setIngredients(vararg ingredients: NMaterial): HashSet<NMaterial> {
        return ingredients.toHashSet()
    }
}