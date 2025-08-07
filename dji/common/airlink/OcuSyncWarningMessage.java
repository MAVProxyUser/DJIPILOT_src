package dji.common.airlink;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class OcuSyncWarningMessage extends Enum {
    private static final OcuSyncWarningMessage[] $VALUES;
    public static final enum OcuSyncWarningMessage AIRCRAFT_LINK_REBOOT;
    public static final enum OcuSyncWarningMessage DEBUG;
    public static final enum OcuSyncWarningMessage DOWN_LINK_BROKEN;
    public static final enum OcuSyncWarningMessage LINK_UNUSABLE;
    public static final enum OcuSyncWarningMessage STRONG_DOWN_LINK_INTERFERENCE;
    public static final enum OcuSyncWarningMessage STRONG_INTERFERENCE_WITH_MANUAL_SETTING;
    public static final enum OcuSyncWarningMessage STRONG_TAKE_OFF_INTERFERENCE;
    public static final enum OcuSyncWarningMessage STRONG_UP_LINK_INTERFERENCE;
    public static final enum OcuSyncWarningMessage UP_LINK_BROKEN;
    public static final enum OcuSyncWarningMessage WEAK_SIGNAL;
    public static final enum OcuSyncWarningMessage WEAK_SIGNAL_FROM_GLASS_TO_REMOTE_CONTROLLER;
    public static final enum OcuSyncWarningMessage WEAK_SIGNAL_FROM_REMOTE_CONTROLLER_TO_GLASS;

    static {
        OcuSyncWarningMessage.STRONG_TAKE_OFF_INTERFERENCE = new OcuSyncWarningMessage("STRONG_TAKE_OFF_INTERFERENCE", 0);
        OcuSyncWarningMessage.STRONG_DOWN_LINK_INTERFERENCE = new OcuSyncWarningMessage("STRONG_DOWN_LINK_INTERFERENCE", 1);
        OcuSyncWarningMessage.STRONG_UP_LINK_INTERFERENCE = new OcuSyncWarningMessage("STRONG_UP_LINK_INTERFERENCE", 2);
        OcuSyncWarningMessage.WEAK_SIGNAL = new OcuSyncWarningMessage("WEAK_SIGNAL", 3);
        OcuSyncWarningMessage.STRONG_INTERFERENCE_WITH_MANUAL_SETTING = new OcuSyncWarningMessage("STRONG_INTERFERENCE_WITH_MANUAL_SETTING", 4);
        OcuSyncWarningMessage.WEAK_SIGNAL_FROM_REMOTE_CONTROLLER_TO_GLASS = new OcuSyncWarningMessage("WEAK_SIGNAL_FROM_REMOTE_CONTROLLER_TO_GLASS", 5);
        OcuSyncWarningMessage.WEAK_SIGNAL_FROM_GLASS_TO_REMOTE_CONTROLLER = new OcuSyncWarningMessage("WEAK_SIGNAL_FROM_GLASS_TO_REMOTE_CONTROLLER", 6);
        OcuSyncWarningMessage.DEBUG = new OcuSyncWarningMessage("DEBUG", 7);
        OcuSyncWarningMessage.AIRCRAFT_LINK_REBOOT = new OcuSyncWarningMessage("AIRCRAFT_LINK_REBOOT", 8);
        OcuSyncWarningMessage.UP_LINK_BROKEN = new OcuSyncWarningMessage("UP_LINK_BROKEN", 9);
        OcuSyncWarningMessage.DOWN_LINK_BROKEN = new OcuSyncWarningMessage("DOWN_LINK_BROKEN", 10);
        OcuSyncWarningMessage.LINK_UNUSABLE = new OcuSyncWarningMessage("LINK_UNUSABLE", 11);
        OcuSyncWarningMessage.$VALUES = new OcuSyncWarningMessage[]{OcuSyncWarningMessage.STRONG_TAKE_OFF_INTERFERENCE, OcuSyncWarningMessage.STRONG_DOWN_LINK_INTERFERENCE, OcuSyncWarningMessage.STRONG_UP_LINK_INTERFERENCE, OcuSyncWarningMessage.WEAK_SIGNAL, OcuSyncWarningMessage.STRONG_INTERFERENCE_WITH_MANUAL_SETTING, OcuSyncWarningMessage.WEAK_SIGNAL_FROM_REMOTE_CONTROLLER_TO_GLASS, OcuSyncWarningMessage.WEAK_SIGNAL_FROM_GLASS_TO_REMOTE_CONTROLLER, OcuSyncWarningMessage.DEBUG, OcuSyncWarningMessage.AIRCRAFT_LINK_REBOOT, OcuSyncWarningMessage.UP_LINK_BROKEN, OcuSyncWarningMessage.DOWN_LINK_BROKEN, OcuSyncWarningMessage.LINK_UNUSABLE};
    }

    private OcuSyncWarningMessage(String s, int v) {
    }

    public static OcuSyncWarningMessage valueOf(String s) {
    }

    public static OcuSyncWarningMessage[] values() {
        return (OcuSyncWarningMessage[])OcuSyncWarningMessage.$VALUES.clone();
    }
}

