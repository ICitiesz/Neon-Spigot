package com.islandstudio.neon.rework.core.nms

import com.islandstudio.neon.core.nmsmapping.type.NmsClass
import com.islandstudio.neon.core.nmsmapping.type.NmsConstructor
import com.islandstudio.neon.core.nmsmapping.type.NmsField
import com.islandstudio.neon.core.nmsmapping.type.NmsMethod
import com.islandstudio.neon.shared.rework.core.di.IComponentProvider
import com.islandstudio.neon.shared.rework.core.di.getComponent
import com.islandstudio.neon.shared.rework.core.feature.FeatureManager

interface INmsMapper {
    companion object: IComponentProvider {
        private val featureManager = getComponent<FeatureManager>()

        val nmsManagerRework = featureManager.getFeature(NmsManagerRework::class.java)

        private val mappingRegistry = nmsManagerRework.getMappingRegistry()
    }

    fun mapField(nmsField: NmsField): String = mappingRegistry.getNmsField(nmsField)

    fun mapMethod(nmsMethod: NmsMethod): String = mappingRegistry.getNmsMethod(nmsMethod)

    fun mapConstructor(nmsConstructor: NmsConstructor): String = mappingRegistry.getNmsConstructor(nmsConstructor)

    fun mapClass(nmsClass: NmsClass): String = mappingRegistry.getNmsClass(nmsClass)
}