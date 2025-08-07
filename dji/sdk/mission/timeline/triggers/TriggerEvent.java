package dji.sdk.mission.timeline.triggers;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class TriggerEvent extends Enum {
    private static final TriggerEvent[] $VALUES;
    public static final enum TriggerEvent ACTION_TRIGGERED;
    public static final enum TriggerEvent STARTED;
    public static final enum TriggerEvent STOPPED;
    public static final enum TriggerEvent UNKNOWN;
    private int event;

    static {
    }

    private TriggerEvent(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
        return this.event == v;
    }

    public static TriggerEvent find(int v) {
    }

    public static TriggerEvent valueOf(String s) {
    }

    public static TriggerEvent[] values() {
    }
}

