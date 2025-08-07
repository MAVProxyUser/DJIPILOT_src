package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyeGetPushFixedWingState extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FixedWingState extends Enum {
        private static final FixedWingState[] $VALUES;
        public static final enum FixedWingState ALREADY;
        public static final enum FixedWingState MATCH_CONDITION;
        public static final enum FixedWingState NON_MATCH;
        public static final enum FixedWingState OTHER;
        private final int data;
        private static volatile FixedWingState[] sValues;

        static {
        }

        private FixedWingState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static FixedWingState find(int v) {
        }

        public int value() {
        }

        public static FixedWingState valueOf(String s) {
            return (FixedWingState)Enum.valueOf(FixedWingState.class, s);
        }

        public static FixedWingState[] values() {
            return (FixedWingState[])FixedWingState.$VALUES.clone();
        }
    }

    private static DataEyeGetPushFixedWingState instance;

    static {
    }

    public boolean cantDetour() {
        return (((int)(((Integer)this.get(1, 4, Integer.class)))) & 2) != 0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean exitByPortrait() {
    }

    public boolean forceHoriFly() {
    }

    public FixedWingState getFixedWingState() {
    }

    public static DataEyeGetPushFixedWingState getInstance() {
        DataEyeGetPushFixedWingState dataEyeGetPushFixedWingState0;
        Class class0 = DataEyeGetPushFixedWingState.class;
        synchronized(class0) {
            if(DataEyeGetPushFixedWingState.instance == null) {
                DataEyeGetPushFixedWingState.instance = new DataEyeGetPushFixedWingState();
            }
            dataEyeGetPushFixedWingState0 = DataEyeGetPushFixedWingState.instance;
        }
        return dataEyeGetPushFixedWingState0;
    }

    public boolean hasDelay() {
    }

    public boolean isBraking() {
    }

    public boolean isDecelerating() {
    }

    public boolean isDetourUp() {
        return (((int)(((Integer)this.get(1, 4, Integer.class)))) & 8) != 0;
    }

    public boolean isDroneTooLow() {
    }

    public boolean isFixWingGimbalCtrled() {
    }

    public boolean isFronImageOverExposure() {
    }

    public boolean isFronImageUnderExposure() {
    }

    public boolean isFrontImageDiff() {
        return (((int)(((Integer)this.get(1, 4, Integer.class)))) & 0x40000) != 0;
    }

    public boolean isFrontSensorDemarkAbnormal() {
    }

    public boolean isNearNonFlyZone() {
        return (((int)(((Integer)this.get(1, 4, Integer.class)))) & 0x800000) != 0;
    }

    public boolean isNonFlying() {
    }

    public boolean isPaused() {
    }

    public boolean isPullPitchStick() {
    }

    public boolean isSpinning() {
    }

    public boolean isTripodFolded() {
    }

    public boolean rcModeError() {
    }

    public boolean stopByUser() {
    }
}

