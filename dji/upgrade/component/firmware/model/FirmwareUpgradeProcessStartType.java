package dji.upgrade.component.firmware.model;

import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeProcessStartType;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FirmwareUpgradeProcessStartType extends Enum {
    public static final enum FirmwareUpgradeProcessStartType CONSISTENT;
    public static final enum FirmwareUpgradeProcessStartType NORMAL;
    public static final enum FirmwareUpgradeProcessStartType RECOVER;
    public static final enum FirmwareUpgradeProcessStartType UNKNOWN;
    private static final FirmwareUpgradeProcessStartType[] ncI;

    static {
    }

    private FirmwareUpgradeProcessStartType(String s, int v) {
    }

    public static FirmwareUpgradeProcessStartType getFirmwareUpgradingProcessStartType(UpgradeProcessStartType nativeObjects$UpgradeProcessStartType0) {
    }

    public static FirmwareUpgradeProcessStartType valueOf(String s) {
    }

    public static FirmwareUpgradeProcessStartType[] values() {
    }

    class dji.upgrade.component.firmware.model.FirmwareUpgradeProcessStartType.1 {
        static final int[] ncJ;

        static {
        }
    }

}

