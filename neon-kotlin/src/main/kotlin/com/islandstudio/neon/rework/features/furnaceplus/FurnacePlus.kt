package com.islandstudio.neon.rework.features.furnaceplus

//import com.islandstudio.neon.features.neonfeature.NeonFeatureManager
import com.islandstudio.neon.recipe.FurnacePlusRecipe
import com.islandstudio.neon.shared.rework.core.di.IComponentProvider
import com.islandstudio.neon.shared.rework.core.initialization.SyncInitializable

class FurnacePlus private constructor(): IComponentProvider {
    companion object: SyncInitializable<FurnacePlus> {
        override fun initialize(vararg parameters: Any): FurnacePlus {
            val isEnabled = true

            return FurnacePlus().also {
                if (!isEnabled) return@also

                FurnacePlusRecipe.registerRecipe()
            }
        }
    }

//    object Handler {
//        //private val neonFeatureManager by inject<NeonFeatureManager>()
//
//        /**
//         * Initializes the nSmelter.
//         */
//        fun run() {
//            //val isEnabled = neonFeatureManager.getFeatureToggle(NeonFeatureConfigProperty.NSmelterConfigProperty.IsEnabled)
//        }
//    }
}