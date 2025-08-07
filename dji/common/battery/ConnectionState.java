package dji.common.battery;

import dji.midware.data.model.P3.DataCenterGetPushBatteryCommon.ConnStatus;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ConnectionState extends Enum {
    private static final ConnectionState[] $VALUES;
    public static final enum ConnectionState EXCEPTION;
    public static final enum ConnectionState INVALID;
    public static final enum ConnectionState NORMAL;
    public static final enum ConnectionState UNKNOWN;
    private ConnStatus connStatus;

    static {
    }

    private ConnectionState(String s, int v, ConnStatus dataCenterGetPushBatteryCommon$ConnStatus0) {
    }

    private boolean belongsTo(ConnStatus dataCenterGetPushBatteryCommon$ConnStatus0) {
    }

    public static ConnectionState find(ConnStatus dataCenterGetPushBatteryCommon$ConnStatus0) {
    }

    public int value() {
    }

    public static ConnectionState valueOf(String s) {
    }

    public static ConnectionState[] values() {
    }
}

