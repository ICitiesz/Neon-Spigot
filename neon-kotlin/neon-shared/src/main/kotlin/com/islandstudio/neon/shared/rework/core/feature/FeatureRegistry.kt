package com.islandstudio.neon.shared.rework.core.feature

class FeatureRegistry {
    private val registeredFeatureEntries = mutableMapOf<Class<*>, Any>()

    fun <T : Any> registerFeature(feature: T) {
        registeredFeatureEntries[feature.javaClass] = feature
    }

    fun unregisterFeature() {

    }

    @Suppress("UNCHECKED_CAST")
    fun <T: Any> getRegisteredFeature(featureClazz: Class<T>): T {
        registeredFeatureEntries[featureClazz]?.let {
            return it as T
        } ?: throw NullPointerException("No such feature")
    }
}