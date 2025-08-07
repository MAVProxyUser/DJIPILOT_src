package dji.upgrade.component.database.model;

import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeProcessState;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DatabaseUpgradingProcessState extends Enum {
    public static final enum DatabaseUpgradingProcessState INITIALIZING;
    public static final enum DatabaseUpgradingProcessState TRANSFERRING;
    public static final enum DatabaseUpgradingProcessState TRANSFER_FAILED;
    public static final enum DatabaseUpgradingProcessState UNKNOWN;
    public static final enum DatabaseUpgradingProcessState UPGRADE_FAILED;
    public static final enum DatabaseUpgradingProcessState UPGRADE_SUCCESS;
    public static final enum DatabaseUpgradingProcessState UPGRADING;
    private static final DatabaseUpgradingProcessState[] ncD;

    static {
        DatabaseUpgradingProcessState.INITIALIZING = new DatabaseUpgradingProcessState("INITIALIZING", 0);
        DatabaseUpgradingProcessState.TRANSFERRING = new DatabaseUpgradingProcessState("TRANSFERRING", 1);
        DatabaseUpgradingProcessState.TRANSFER_FAILED = new DatabaseUpgradingProcessState("TRANSFER_FAILED", 2);
        DatabaseUpgradingProcessState.UPGRADING = new DatabaseUpgradingProcessState("UPGRADING", 3);
        DatabaseUpgradingProcessState.UPGRADE_FAILED = new DatabaseUpgradingProcessState("UPGRADE_FAILED", 4);
        DatabaseUpgradingProcessState.UPGRADE_SUCCESS = new DatabaseUpgradingProcessState("UPGRADE_SUCCESS", 5);
        DatabaseUpgradingProcessState.UNKNOWN = new DatabaseUpgradingProcessState("UNKNOWN", 6);
        DatabaseUpgradingProcessState.ncD = new DatabaseUpgradingProcessState[]{DatabaseUpgradingProcessState.INITIALIZING, DatabaseUpgradingProcessState.TRANSFERRING, DatabaseUpgradingProcessState.TRANSFER_FAILED, DatabaseUpgradingProcessState.UPGRADING, DatabaseUpgradingProcessState.UPGRADE_FAILED, DatabaseUpgradingProcessState.UPGRADE_SUCCESS, DatabaseUpgradingProcessState.UNKNOWN};
    }

    private DatabaseUpgradingProcessState(String s, int v) {
    }

    public static DatabaseUpgradingProcessState getDatabaseUpgradeState(UpgradeProcessState nativeObjects$UpgradeProcessState0) {
    }

    public static DatabaseUpgradingProcessState valueOf(String s) {
    }

    public static DatabaseUpgradingProcessState[] values() {
        return (DatabaseUpgradingProcessState[])DatabaseUpgradingProcessState.ncD.clone();
    }

    class dji.upgrade.component.database.model.DatabaseUpgradingProcessState.1 {
        static final int[] ncE;

        static {
        }
    }

}

