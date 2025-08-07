package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOsdGetPushWirelessState extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SdrWirelessState extends Enum {
        private static final SdrWirelessState[] $VALUES;
        public static final enum SdrWirelessState CUSTOM_SIGNAL_DISTURBANCE;
        public static final enum SdrWirelessState DISCONNECT_RC_DISTURB;
        public static final enum SdrWirelessState DISCONNECT_UAV_DISTURB;
        public static final enum SdrWirelessState DISCONNECT_WEEK_SIGNAL;
        public static final enum SdrWirelessState GLASS_DIST_RC_ANTENNA;
        public static final enum SdrWirelessState INTERNAL_EVENT;
        public static final enum SdrWirelessState LOW_SIGNAL_POWER;
        public static final enum SdrWirelessState NONE;
        public static final enum SdrWirelessState RC_DISTURBANCE;
        public static final enum SdrWirelessState RC_TO_GLASS_DIST;
        public static final enum SdrWirelessState STRONG_DISTURBANCE;
        public static final enum SdrWirelessState UAV_HAL_RESTART;
        public static final enum SdrWirelessState VIDEO_DISTURBANCE;
        public static final enum SdrWirelessState VIDEO_DISTURBANCE_WITHOUT_DISTANCE_LIMITATION;
        private int mValue;

        static {
        }

        private SdrWirelessState(String s, int v, int v1) {
            super(s, v);
            this.mValue = v1;
        }

        public static SdrWirelessState find(int v) {
        }

        public int value() {
        }

        public static SdrWirelessState valueOf(String s) {
        }

        public static SdrWirelessState[] values() {
        }
    }

    private static DataOsdGetPushWirelessState instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public SdrWirelessState getEventCode() {
    }

    public static DataOsdGetPushWirelessState getInstance() {
    }

    public String getInternalEvent() {
    }
}

