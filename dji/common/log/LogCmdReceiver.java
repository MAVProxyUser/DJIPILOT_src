package dji.common.log;

import dji.midware.data.config.P3.DeviceType;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LogCmdReceiver extends Enum {
    private static final LogCmdReceiver[] $VALUES;
    public static final enum LogCmdReceiver APP;
    public static final enum LogCmdReceiver MASTER_E1E;
    public static final enum LogCmdReceiver PIGEON_GND;
    public static final enum LogCmdReceiver SLAVE_E1E;
    public static final enum LogCmdReceiver _3399;
    private int receiverIdValue;
    private String receiverName;
    private int receiverTypeValue;

    static {
        LogCmdReceiver.MASTER_E1E = new LogCmdReceiver("MASTER_E1E", 0, DeviceType.BLACK_BOX, 0x1D00, "master");
        LogCmdReceiver.SLAVE_E1E = new LogCmdReceiver("SLAVE_E1E", 1, DeviceType.BLACK_BOX, 0x1D01, "slave");
        LogCmdReceiver.PIGEON_GND = new LogCmdReceiver("PIGEON_GND", 2, DeviceType.BLACK_BOX, 0x1D02, "pigeon");
        LogCmdReceiver._3399 = new LogCmdReceiver("_3399", 3, DeviceType.APP, 0x205, "3399");
        LogCmdReceiver.APP = new LogCmdReceiver("APP", 4, DeviceType.APP, 0x200, "app");
        LogCmdReceiver.$VALUES = new LogCmdReceiver[]{LogCmdReceiver.MASTER_E1E, LogCmdReceiver.SLAVE_E1E, LogCmdReceiver.PIGEON_GND, LogCmdReceiver._3399, LogCmdReceiver.APP};
    }

    private LogCmdReceiver(String s, int v, DeviceType deviceType0, int v1, String s1) {
        super(s, v);
        this.receiverTypeValue = deviceType0.value();
        this.receiverIdValue = v1;
        this.receiverName = s1;
    }

    public int getReceiverId() {
    }

    public String getReceiverName() {
    }

    public int getReceiverType() {
    }

    public static LogCmdReceiver valueOf(String s) {
    }

    public static LogCmdReceiver[] values() {
        return (LogCmdReceiver[])LogCmdReceiver.$VALUES.clone();
    }
}

