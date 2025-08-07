package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyeGetPushStabilizationState extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NewPauseReason extends Enum {
        private static final NewPauseReason[] $VALUES;
        public static final enum NewPauseReason CameraChanging;
        public static final enum NewPauseReason DroneMoving;
        public static final enum NewPauseReason GimbalMoving;
        public static final enum NewPauseReason Normal;
        public static final enum NewPauseReason OTHER;
        public static final enum NewPauseReason TapGo;
        public static final enum NewPauseReason Tracking;
        public static final enum NewPauseReason UnCharacteristic;
        private final int data;

        static {
        }

        private NewPauseReason(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static NewPauseReason find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static NewPauseReason valueOf(String s) {
            return (NewPauseReason)Enum.valueOf(NewPauseReason.class, s);
        }

        public static NewPauseReason[] values() {
            return (NewPauseReason[])NewPauseReason.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PauseReason extends Enum {
        private static final PauseReason[] $VALUES;
        public static final enum PauseReason CameraChanging;
        public static final enum PauseReason DroneMoving;
        public static final enum PauseReason GimbalMoving;
        public static final enum PauseReason OTHER;
        public static final enum PauseReason TapGo;
        public static final enum PauseReason Tracking;
        public static final enum PauseReason UnCharacteristic;
        private final int data;

        static {
        }

        private PauseReason(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static PauseReason find(int v) {
        }

        public int value() {
        }

        public static PauseReason valueOf(String s) {
        }

        public static PauseReason[] values() {
        }
    }

    private static DataEyeGetPushStabilizationState instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeGetPushStabilizationState getInstance() {
    }

    public NewPauseReason getNewPauseReason() {
    }

    public PauseReason getPauseReason() {
        return PauseReason.find(((int)(((Integer)this.get(0, 1, Integer.class)))) & 0x3F);
    }

    public int getPauseReasonValue() {
    }

    public boolean getStateIsPaused() {
    }

    public boolean getStateIsTurnOn() {
    }
}

