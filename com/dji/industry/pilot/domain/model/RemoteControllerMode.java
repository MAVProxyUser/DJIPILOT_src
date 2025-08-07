package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RemoteControllerMode extends Enum {
    public static final enum RemoteControllerMode ChannelA;
    public static final enum RemoteControllerMode ChannelB;
    public static final enum RemoteControllerMode MASTER;
    public static final enum RemoteControllerMode MASTER_SUB;
    public static final enum RemoteControllerMode NORMAL;
    public static final enum RemoteControllerMode SLAVE;
    public static final enum RemoteControllerMode SLAVE_SUB;
    public static final enum RemoteControllerMode UNKNOWN;
    private static final RemoteControllerMode[] dnY;
    private int value;

    static {
    }

    private RemoteControllerMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static RemoteControllerMode find(int v) {
        RemoteControllerMode remoteControllerMode0 = RemoteControllerMode.UNKNOWN;
        for(int v1 = 0; v1 < RemoteControllerMode.values().length; ++v1) {
            if(RemoteControllerMode.values()[v1]._equals(v)) {
                return RemoteControllerMode.values()[v1];
            }
        }
        return remoteControllerMode0;
    }

    public int value() {
    }

    public static RemoteControllerMode valueOf(String s) {
    }

    public static RemoteControllerMode[] values() {
        return (RemoteControllerMode[])RemoteControllerMode.dnY.clone();
    }
}

