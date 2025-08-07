package dji.upgrade.component.firmware.model;

import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeProcessState;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FirmwareUpgradingProcessState extends Enum {
    public static final enum FirmwareUpgradingProcessState INITIALIZING;
    public static final enum FirmwareUpgradingProcessState TRANSFERRING;
    public static final enum FirmwareUpgradingProcessState TRANSFER_END;
    public static final enum FirmwareUpgradingProcessState TRANSFER_FAILED;
    public static final enum FirmwareUpgradingProcessState TRANSFER_SUCCESS;
    public static final enum FirmwareUpgradingProcessState UNKNOWN;
    public static final enum FirmwareUpgradingProcessState UPGRADE_FAILED;
    public static final enum FirmwareUpgradingProcessState UPGRADE_SUCCESS;
    public static final enum FirmwareUpgradingProcessState UPGRADING;
    private static final FirmwareUpgradingProcessState[] ncK;

    static {
    }

    private FirmwareUpgradingProcessState(String s, int v) {
    }

    public static FirmwareUpgradingProcessState getUpgradeFirmwareState(UpgradeProcessState nativeObjects$UpgradeProcessState0) {
    }

    public static FirmwareUpgradingProcessState valueOf(String s) {
    }

    public static FirmwareUpgradingProcessState[] values() {
        return (FirmwareUpgradingProcessState[])FirmwareUpgradingProcessState.ncK.clone();
    }

    class dji.upgrade.component.firmware.model.FirmwareUpgradingProcessState.1 {
        static final int[] ncE;

        static {
        }
    }

}

