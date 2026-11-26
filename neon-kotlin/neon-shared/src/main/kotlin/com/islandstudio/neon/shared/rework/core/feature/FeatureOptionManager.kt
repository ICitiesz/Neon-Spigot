package com.islandstudio.neon.shared.rework.core.feature

import com.islandstudio.neon.shared.rework.core.initialization.SyncInitializable

class FeatureOptionManager private constructor(

) {
    companion object: SyncInitializable<FeatureOptionManager> {
        override fun initialize(vararg parameters: Any): FeatureOptionManager {
            // TODO: Use new config system
            return FeatureOptionManager()
        }
    }
}