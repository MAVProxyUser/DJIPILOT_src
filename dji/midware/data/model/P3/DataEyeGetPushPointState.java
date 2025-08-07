package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyeGetPushPointState extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PointMode extends Enum {
        private static final PointMode[] $VALUES;
        public static final enum PointMode CANT_FLY;
        public static final enum PointMode END_FLY;
        public static final enum PointMode FLYING;
        public static final enum PointMode HIDE;
        public static final enum PointMode OTHER;
        private int data;

        static {
        }

        private PointMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static PointMode find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static PointMode valueOf(String s) {
        }

        public static PointMode[] values() {
        }
    }

    private static DataEyeGetPushPointState instance;

    static {
    }

    public boolean brakedByCollision() {
        return (((int)(((Integer)this.get(1, 3, Integer.class)))) & 4) != 0;
    }

    public boolean cantDetour() {
    }

    public boolean detourLeft() {
    }

    public boolean detourRight() {
        return (((int)(((Integer)this.get(1, 3, Integer.class)))) & 0x20) != 0;
    }

    public boolean detourUp() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getAxisX() {
        return (float)(((Float)this.get(4, 4, Float.class)));
    }

    public float getAxisY() {
    }

    public float getAxisZ() {
    }

    public static DataEyeGetPushPointState getInstance() {
    }

    public float getMaxSpeed() {
    }

    public int getSessionId() {
        return (int)(((Integer)this.get(18, 2, Integer.class)));
    }

    public TapMode getTapMode() {
    }

    public PointMode getTragetMode() {
    }

    public boolean isFrontDemarkError() {
        return (((int)(((Integer)this.get(1, 3, Integer.class)))) & 0x80000) != 0;
    }

    public boolean isFrontImageDiff() {
    }

    public boolean isFrontImageOverExposure() {
    }

    public boolean isFrontImageUnderExposure() {
    }

    public boolean isHadTapStop() {
    }

    public boolean isInLowFlying() {
    }

    public boolean isInPointing() {
    }

    public boolean isNonInFlying() {
    }

    public boolean isOutOfRange() {
    }

    public boolean isPaused() {
        return (((int)(((Integer)this.get(1, 3, Integer.class)))) & 0x2000) != 0;
    }

    public boolean isQuickSpinTapGo() {
    }

    public boolean isRunningDelay() {
    }

    public boolean isStickAdd() {
    }

    public boolean isTerrianFollow() {
    }

    public boolean isUserQuickPullPitch() {
    }

    public boolean rcNotInFMode() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }
}

