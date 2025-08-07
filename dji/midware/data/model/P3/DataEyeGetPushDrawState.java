package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;

public class DataEyeGetPushDrawState extends DJICommonDataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DrawState extends Enum {
        private static final DrawState[] $VALUES;
        public static final enum DrawState INIT;
        public static final enum DrawState OTHER;
        public static final enum DrawState PAUSE;
        public static final enum DrawState PREPARE;
        public static final enum DrawState READY_TO_GO;
        public static final enum DrawState START_AUTO;
        public static final enum DrawState START_MANUAL;
        private final int data;

        static {
        }

        private DrawState(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static DrawState find(int v) {
            DrawState dataEyeGetPushDrawState$DrawState0 = DrawState.INIT;
            DrawState[] arr_dataEyeGetPushDrawState$DrawState = DrawState.values();
            for(int v1 = 0; v1 < arr_dataEyeGetPushDrawState$DrawState.length; ++v1) {
                DrawState dataEyeGetPushDrawState$DrawState1 = arr_dataEyeGetPushDrawState$DrawState[v1];
                if(dataEyeGetPushDrawState$DrawState1._equals(v)) {
                    return dataEyeGetPushDrawState$DrawState1;
                }
            }
            return dataEyeGetPushDrawState$DrawState0;
        }

        public int value() {
        }

        public static DrawState valueOf(String s) {
        }

        public static DrawState[] values() {
        }
    }

    private static DataEyeGetPushDrawState instance;

    static {
    }

    public boolean beInvalidHeight() {
    }

    public boolean beInvalidPoints() {
    }

    public boolean canDetour() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DrawMode getDrawMode() {
    }

    public static DataEyeGetPushDrawState getInstance() {
    }

    public int getSequence() {
    }

    public DrawState getState() {
    }

    public int getTime() {
    }

    public int getVelocity() {
        return (int)(((Integer)this.get(6, 2, Integer.class)));
    }

    public boolean isBraking() {
    }

    public boolean isComplexPoints() {
    }

    public boolean isDecelerating() {
        return (((int)(((Integer)this.get(1, 5, Integer.class)))) & 0x4000) != 0;
    }

    public boolean isDetourLeft() {
    }

    public boolean isDetourRight() {
    }

    public boolean isDetourUp() {
    }

    public boolean isDroneTooLow() {
    }

    public boolean isFronImageOverExposure() {
        return (((int)(((Integer)this.get(1, 5, Integer.class)))) & 0x10000) != 0;
    }

    public boolean isFronImageUnderExposure() {
    }

    public boolean isFrontImageDiff() {
    }

    public boolean isFrontSensorDemarkAbnormal() {
    }

    public boolean isNearNonFlyZone() {
    }

    public boolean isNonFlying() {
    }

    public boolean isPaused() {
    }

    public boolean isPullPitchStick() {
    }

    public boolean isTripodFolded() {
    }

    public boolean reachEndPoint() {
        return (((int)(((Integer)this.get(1, 5, Integer.class)))) & 0x8000) != 0;
    }
}

