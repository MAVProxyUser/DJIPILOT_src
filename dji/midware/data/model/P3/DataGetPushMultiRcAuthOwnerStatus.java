package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataGetPushMultiRcAuthOwnerStatus extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RCModeChannel extends Enum {
        private static final RCModeChannel[] $VALUES;
        public static final enum RCModeChannel RC_MODE_CHANNEL_A;
        public static final enum RCModeChannel RC_MODE_CHANNEL_B;
        public static final enum RCModeChannel RC_MODE_UNKNOWN;
        private int value;

        static {
        }

        private RCModeChannel(String s, int v, int v1) {
        }

        private boolean equals(int v) {
        }

        public static RCModeChannel find(int v) {
        }

        public static RCModeChannel valueOf(String s) {
            return (RCModeChannel)Enum.valueOf(RCModeChannel.class, s);
        }

        public static RCModeChannel[] values() {
        }
    }

    static class SingletonHolder {
        private static final DataGetPushMultiRcAuthOwnerStatus INSTANCE;

        static {
            SingletonHolder.INSTANCE = new DataGetPushMultiRcAuthOwnerStatus(true);
        }

        static DataGetPushMultiRcAuthOwnerStatus access$000() {
        }
    }

    public DataGetPushMultiRcAuthOwnerStatus(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public RCModeChannel getFlightControlAuthOwner() {
    }

    public RCModeChannel getGimbal1ControlAuthOwner() {
        return this.isGimbal1ControlAuthWork() ? RCModeChannel.find(((int)(((Integer)this.get(3, 1, Integer.class)))) & 0x3F) : RCModeChannel.RC_MODE_UNKNOWN;
    }

    public RCModeChannel getGimbal2ControlAuthOwner() {
    }

    public RCModeChannel getGimbal3ControlAuthOwner() {
    }

    public static DataGetPushMultiRcAuthOwnerStatus getInstance() {
    }

    public int getMultiRcAppsCount() {
    }

    public int getMultiRcRcsCount() {
    }

    public boolean isAppAOnline() {
    }

    public boolean isAppBOnline() {
    }

    public boolean isFlightControlAuthLock() {
    }

    public boolean isFlightControlAuthWork() {
        return (((int)(((Integer)this.get(2, 1, Integer.class)))) & 0x80) != 0;
    }

    public boolean isGimbal1ControlAuthLock() {
    }

    public boolean isGimbal1ControlAuthWork() {
    }

    public boolean isGimbal2ControlAuthLock() {
    }

    public boolean isGimbal2ControlAuthWork() {
        return (((int)(((Integer)this.get(4, 1, Integer.class)))) & 0x80) != 0;
    }

    public boolean isGimbal3ControlAuthLock() {
    }

    public boolean isGimbal3ControlAuthWork() {
    }

    public boolean isRcChanelAOnline() {
    }

    public boolean isRcChanelBOnline() {
    }
}

