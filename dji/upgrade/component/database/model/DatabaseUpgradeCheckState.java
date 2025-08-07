package dji.upgrade.component.database.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DatabaseUpgradeCheckState extends Enum {
    public static final enum DatabaseUpgradeCheckState APP_EQUAL_TO_AIRCRAFT;
    public static final enum DatabaseUpgradeCheckState APP_GREATER_THAN_AIRCRAFT;
    public static final enum DatabaseUpgradeCheckState APP_LESS_THAN_AIRCRAFT;
    public static final enum DatabaseUpgradeCheckState CHECKING;
    public static final enum DatabaseUpgradeCheckState INITIALIZING;
    public static final enum DatabaseUpgradeCheckState NEED_FORCE_UPDATE;
    public static final enum DatabaseUpgradeCheckState NEED_UPDATE;
    public static final enum DatabaseUpgradeCheckState UNKNOWN;
    public static final enum DatabaseUpgradeCheckState UP_TO_DATE;
    private static final DatabaseUpgradeCheckState[] ncC;

    static {
    }

    private DatabaseUpgradeCheckState(String s, int v) {
    }

    public static DatabaseUpgradeCheckState valueOf(String s) {
    }

    public static DatabaseUpgradeCheckState[] values() {
    }
}

