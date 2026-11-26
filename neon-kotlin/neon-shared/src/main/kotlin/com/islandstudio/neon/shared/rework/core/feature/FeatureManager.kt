package com.islandstudio.neon.shared.rework.core.feature

import com.islandstudio.neon.shared.rework.core.initialization.SyncInitializable

class FeatureManager private constructor(
    private val featureRegistry: FeatureRegistry
) {
    companion object: SyncInitializable<FeatureManager> {
        fun interface FeatureManagerProvider {
            fun get(): FeatureManager
        }

        override fun initialize(vararg parameters: Any): FeatureManager {
            if (parameters.isEmpty()) {
                throw IllegalArgumentException("Cannot initialize FeatureManager: Missing parameter!")
            }

            val featureRegistry = parameters.first()

            if (featureRegistry !is FeatureRegistry) {
                throw IllegalArgumentException("Cannot initialize FeatureManager: Invalid parameter!")
            }

            return FeatureManager(featureRegistry)
        }
    }

    private val featureOptionManager: FeatureOptionManager = FeatureOptionManager.initialize()

    fun getFeatureOptionManager(): FeatureOptionManager {
        return featureOptionManager
    }

    fun <T : Any> getFeature(featureClazz: Class<T>): T {
        return featureRegistry.getRegisteredFeature(featureClazz)
    }
}