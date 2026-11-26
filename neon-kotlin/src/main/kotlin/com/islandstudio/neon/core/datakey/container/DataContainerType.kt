package com.islandstudio.neon.core.datakey.container

import com.islandstudio.neon.rework.core.datakey.container.AbstractDataContainerType
import com.islandstudio.neon.shared.rework.core.di.IComponentProvider
import com.islandstudio.neon.shared.rework.core.di.getKoinContext
import com.islandstudio.neon.shared.rework.core.feature.FeatureManager
import org.bukkit.persistence.PersistentDataType


sealed class DataContainerType<T>(keyName: String): AbstractDataContainerType<T>(
    getKoinContext().get<FeatureManager>().getFeature(DataContainerManager::class.java), keyName), IComponentProvider {
    data object PlayerSessionContainer: DataContainerType<ByteArray>("neon.player.player_session") {
        override val persistentDataType: PersistentDataType<*, ByteArray> = PersistentDataType.BYTE_ARRAY
    }

    data object NeonGuiButtonRefIdContainer: DataContainerType<String>("neon.gui.button.reference_id") {
        override val persistentDataType: PersistentDataType<*, String> = PersistentDataType.STRING
    }

    data object NeonGuiButtonCustomDataContainer: DataContainerType<String>("neon.gui.button.custom_data_container") {
        override val persistentDataType: PersistentDataType<*, String> = PersistentDataType.STRING
    }

    data object NeonGuiButtonConfirmationStatusContainer: DataContainerType<Boolean>("neon.gui.button.confirmation_status") {
        override val persistentDataType: PersistentDataType<*, Boolean> = PersistentDataType.BOOLEAN
    }

    data object NDurableDamagePropertyContainer: DataContainerType<String>("neon.nDurable.damage_property") {
        override val persistentDataType: PersistentDataType<*, String> = PersistentDataType.STRING
    }
}
