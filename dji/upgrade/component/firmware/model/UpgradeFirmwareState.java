package dji.upgrade.component.firmware.model;

import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.ComponentVersionCheckState;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.ComponentVersionFetchState;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class UpgradeFirmwareState extends Enum {
    public static final enum UpgradeFirmwareState CHECKING;
    public static final enum UpgradeFirmwareState INITIALIZING;
    public static final enum UpgradeFirmwareState NEED_FORCE_UPDATE;
    public static final enum UpgradeFirmwareState NEED_UPDATE;
    public static final enum UpgradeFirmwareState UNKNOWN;
    public static final enum UpgradeFirmwareState UP_TO_DATE;
    private static final UpgradeFirmwareState[] ncN;

    static {
    }

    private UpgradeFirmwareState(String s, int v) {
    }

    public static UpgradeFirmwareState getUpgradeFirmwareState(ComponentVersionCheckState nativeObjects$ComponentVersionCheckState0, ComponentVersionFetchState nativeObjects$ComponentVersionFetchState0) {
    }

    public static UpgradeFirmwareState valueOf(String s) {
    }

    public static UpgradeFirmwareState[] values() {
    }

    class dji.upgrade.component.firmware.model.UpgradeFirmwareState.1 {
        static final int[] ncO;

        static {
        }
    }

}

