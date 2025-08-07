package dji.common.flightcontroller;

import dji.midware.data.model.P3.DataFlycGetPushSmartBattery;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SmartRTHState extends Enum {
    private static final SmartRTHState[] $VALUES;
    public static final enum SmartRTHState CANCELLED;
    public static final enum SmartRTHState COUNTING_DOWN;
    public static final enum SmartRTHState EXECUTED;
    public static final enum SmartRTHState IDLE;
    public static final enum SmartRTHState UNKNOWN;

    static {
    }

    private SmartRTHState(String s, int v) {
    }

    public static SmartRTHState getSmartRTHStateFromBattery(DataFlycGetPushSmartBattery dataFlycGetPushSmartBattery0) {
    }

    public static SmartRTHState valueOf(String s) {
    }

    public static SmartRTHState[] values() {
    }
}

