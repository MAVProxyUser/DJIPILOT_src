package dji.common.flightcontroller.accesslocker;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AccessLockerState extends Enum {
    public interface Callback {
        void onUpdate(AccessLockerState arg1);
    }

    private static final AccessLockerState[] $VALUES;
    public static final enum AccessLockerState LOCKED;
    public static final enum AccessLockerState NOT_INITIALIZED;
    public static final enum AccessLockerState UNKNOWN;
    public static final enum AccessLockerState UNLOCKED;

    static {
    }

    private AccessLockerState(String s, int v) {
    }

    public static AccessLockerState valueOf(String s) {
    }

    public static AccessLockerState[] values() {
    }
}

