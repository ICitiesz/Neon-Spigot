package com.islandstudio.neon.shared.rework.utils

import oshi.SystemInfo
import oshi.util.PlatformEnum

object SystemUtil {
    fun getSystemOSType(): SystemOSType {
       return when {
           PlatformEnum.getCurrentPlatform() == PlatformEnum.WINDOWS && SystemInfo().operatingSystem.bitness == 64 -> {
               SystemOSType.WindowsX64
           }

           PlatformEnum.getCurrentPlatform() == PlatformEnum.LINUX && SystemInfo().operatingSystem.bitness == 64 -> {
               SystemOSType.LinuxX64
           }

           PlatformEnum.getCurrentPlatform() == PlatformEnum.MACOS && SystemInfo().operatingSystem.bitness == 64 -> {
               SystemOSType.MacOSARM64
           }

           else -> SystemOSType.Unknown
       }
    }

    enum class SystemOSType(val typeName: String) {
        WindowsX64("win-x64"),
        LinuxX64("linux-x64"),
        MacOSARM64("macos-arm64"),
        Unknown("unknown")
    }
}