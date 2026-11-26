package com.islandstudio.neon.rework.features.stonecutterplus

import com.islandstudio.neon.recipe.StonecutterPlusRecipe
import com.islandstudio.neon.shared.rework.core.initialization.SyncInitializable

class StonecutterPlus private constructor() {
    companion object: SyncInitializable<StonecutterPlus> {
        //private val neonFeatureManager by inject<NeonFeatureManager>()

        override fun initialize(vararg parameters: Any): StonecutterPlus {
            val isEnabled = true // TODO: Need to align with config later

            return StonecutterPlus().also {
                if (!isEnabled) return@also

                StonecutterPlusRecipe.registerRecipe()
            }
        }

        /**
         * Initializes the nCutter.
         */
//        override fun run() {
//            val isEnabled = neonFeatureManager.getFeatureToggle(NeonFeatureConfigProperty.NCutterConfigProperty.IsEnabled)
//
//            if (!isEnabled) return
//
//            registerRecipe()
//        }

//        override fun registerRecipe() {
//            StonecutterPlusRecipe.getAllRecipe().forEach { recipe ->
//                val stoneCuttingRecipe = StonecuttingRecipe(
//                    recipe.dataKey,
//                    ItemStack(recipe.result.bukkitMaterial!!, recipe.resultAmount),
//                    RecipeChoice.MaterialChoice(recipe.ingredients.map { it.bukkitMaterial })
//                )
//
//                neon.server.addRecipe(stoneCuttingRecipe)
//            }
//        }

    }
}
