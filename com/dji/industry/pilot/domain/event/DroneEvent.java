package com.dji.industry.pilot.domain.event;

public class DroneEvent {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ComponentKey extends Enum {
        public static final enum ComponentKey ACCESSORY;
        public static final enum ComponentKey AirLink;
        public static final enum ComponentKey Battery;
        public static final enum ComponentKey Camera;
        public static final enum ComponentKey FlightController;
        public static final enum ComponentKey Gimbal;
        public static final enum ComponentKey HandHeldController;
        public static final enum ComponentKey MOBILE_REMOTE_CONTROLLER;
        public static final enum ComponentKey PAYLOAD;
        public static final enum ComponentKey RemoteController;
        public static final enum ComponentKey Unknown;
        private int data;
        private static final ComponentKey[] djB;

        static {
        }

        private ComponentKey(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static ComponentKey find(int v) {
        }

        public int value() {
        }

        public static ComponentKey valueOf(String s) {
        }

        public static ComponentKey[] values() {
            return (ComponentKey[])ComponentKey.djB.clone();
        }
    }

    public static final String TAG;
    private int ddP;
    private ComponentKey djA;
    public static final int djv;
    public static final int djw;
    public static final int djx;
    public static final int djy;
    public static final int djz;
    private boolean mIsConnected;
    private int mType;

    public DroneEvent(int v) {
    }

    public DroneEvent(int v, boolean z) {
        this.mType = v;
        this.mIsConnected = z;
    }

    public DroneEvent(int v, boolean z, ComponentKey droneEvent$ComponentKey0) {
        this.mType = v;
        this.mIsConnected = z;
        this.djA = droneEvent$ComponentKey0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentKey droneEvent$ComponentKey0) {
        this.djA = droneEvent$ComponentKey0;
    }

    public ComponentKey anQ() {
    }

    public void cn(boolean z) {
        this.mIsConnected = z;
    }

    public int getComponentIndex() {
        return this.ddP;
    }

    public int getType() {
    }

    public boolean isConnected() {
        return this.mIsConnected;
    }

    public void setComponentIndex(int v) {
        this.ddP = v;
    }

    public void setType(int v) {
    }

    @Override
    public String toString() {
    }
}

