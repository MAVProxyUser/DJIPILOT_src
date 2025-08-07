package dji.upgrade.component.database.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DatabaseType extends Enum {
    public static final enum DatabaseType APP;
    public static final enum DatabaseType REMOTE;
    public static final enum DatabaseType UNKNOWN;
    private static final DatabaseType[] ncB;

    static {
        DatabaseType.APP = new DatabaseType("APP", 0);
        DatabaseType.REMOTE = new DatabaseType("REMOTE", 1);
        DatabaseType.UNKNOWN = new DatabaseType("UNKNOWN", 2);
        DatabaseType.ncB = new DatabaseType[]{DatabaseType.APP, DatabaseType.REMOTE, DatabaseType.UNKNOWN};
    }

    private DatabaseType(String s, int v) {
    }

    public static DatabaseType valueOf(String s) {
    }

    public static DatabaseType[] values() {
        return (DatabaseType[])DatabaseType.ncB.clone();
    }
}

