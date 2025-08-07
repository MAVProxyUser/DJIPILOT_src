package dji.common.remotecontroller;

import dji.midware.data.model.P3.DataGetPushMultiRcAuthOwnerStatus.RCModeChannel;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RCMode extends Enum {
    private static final RCMode[] $VALUES;
    public static final enum RCMode CHANNEL_A;
    public static final enum RCMode CHANNEL_B;
    public static final enum RCMode MASTER;
    public static final enum RCMode MASTER_SUB;
    public static final enum RCMode NORMAL;
    public static final enum RCMode SLAVE;
    public static final enum RCMode SLAVE_SUB;
    public static final enum RCMode UNKNOWN;
    private int value;

    static {
    }

    private RCMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
        return this.value == v;
    }

    public static RCMode find(int v) {
        RCMode rCMode0 = RCMode.UNKNOWN;
        for(int v1 = 0; v1 < RCMode.values().length; ++v1) {
            if(RCMode.values()[v1]._equals(v)) {
                return RCMode.values()[v1];
            }
        }
        return rCMode0;
    }

    public static RCModeChannel getCurrentMode() {
    }

    public int value() {
    }

    public static RCMode valueOf(String s) {
    }

    public static RCMode[] values() {
    }

    class dji.common.remotecontroller.RCMode.1 {
        static final int[] $SwitchMap$dji$common$remotecontroller$RCMode;

        static {
        }
    }

}

