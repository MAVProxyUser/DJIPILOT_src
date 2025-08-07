package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataGimbalGetPushParams extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static class GimbalRole extends Enum {
        private static final GimbalRole[] $VALUES;
        public static final enum GimbalRole FPV_GIMBAL;
        public static final enum GimbalRole MAIN_GIMBAL;
        public static final enum GimbalRole OTHER;
        int data;
        private static volatile GimbalRole[] sValues;

        static {
        }

        private GimbalRole(String s, int v, int v1) {
            super(s, v);
            this.data = 0;
            this.data = v1;
        }

        GimbalRole(String s, int v, int v1, dji.midware.data.model.P3.DataGimbalGetPushParams.1 dataGimbalGetPushParams$10) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static GimbalRole find(int v) {
        }

        public boolean isMyRole() {
        }

        public int value() {
        }

        public static GimbalRole valueOf(String s) {
        }

        public static GimbalRole[] values() {
        }

        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class dji.midware.data.model.P3.DataGimbalGetPushParams.GimbalRole.1 extends GimbalRole {
            dji.midware.data.model.P3.DataGimbalGetPushParams.GimbalRole.1(String s, int v, int v1) {
            }

            @Override  // dji.midware.data.model.P3.DataGimbalGetPushParams$GimbalRole
            public boolean isMyRole() {
                return false;
            }
        }

    }

    private static DataGimbalGetPushParams instance;

    static {
    }

    public DataGimbalGetPushParams() {
    }

    public DataGimbalGetPushParams(boolean z) {
    }

    public boolean autoCalibrationResult() {
        return (((int)(((Integer)this.get(10, 1, Integer.class)))) & 16) != 0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getErrorStatus() {
    }

    public GimbalRole getGimbalRole() {
    }

    public static DataGimbalGetPushParams getInstance() {
    }

    public int getJoystickHorDirection() {
    }

    public int getJoystickVerDirection() {
    }

    public MODE getMode() {
        return MODE.find(((int)(((Integer)this.get(6, 1, Integer.class)))) >> 6);
    }

    public MODE getMode(int v) {
    }

    public int getPitch() {
    }

    public int getPitch(int v) {
    }

    public byte getPitchAdjust() {
    }

    public byte getPitchAdjust(int v) {
        return (byte)(((short)(((Short)this.get(18, 1, Short.class, v)))));
    }

    public float[] getQuaternionMeas(int v) {
    }

    public int getRoll() {
    }

    public int getRoll(int v) {
    }

    public byte getRollAdjust() {
    }

    public byte getRollAdjust(int v) {
        return (byte)(((short)(((Short)this.get(7, 1, Short.class, v)))));
    }

    public int getSubMode() {
    }

    public int getSubMode(int v) {
    }

    public int getTimeStamp() {
        return (int)(((Integer)this.get(12, 4, Integer.class)));
    }

    public int getVersion() {
    }

    public boolean getVerticalFlag() {
    }

    public int getYaw() {
        return (short)(((Short)this.get(4, 2, Short.class)));
    }

    public int getYaw(int v) {
    }

    public byte getYawAdjustDegree() {
    }

    public byte getYawAdjustDegree(int v) {
    }

    public int getYawAngle() {
    }

    public int getYawAngle(int v) {
        return (short)(((Short)this.get(8, 2, Short.class, v)));
    }

    public boolean isAutoCalibration() {
        return (((int)(((Integer)this.get(10, 1, Integer.class)))) & 8) != 0;
    }

    public boolean isAutoCalibration(int v) {
    }

    public boolean isDoubleClick() {
    }

    public boolean isFpvGimbal() {
    }

    public boolean isPitchInLimit() {
        return (((int)(((Integer)this.get(10, 1, Integer.class)))) & 1) != 0;
    }

    public boolean isPitchInLimit(int v) {
    }

    public boolean isRollInLimit() {
    }

    public boolean isRollInLimit(int v) {
        return (((int)(((Integer)this.get(10, 1, Integer.class, v)))) & 2) != 0;
    }

    public boolean isSingleClick() {
        return (((short)(((Short)this.get(11, 1, Short.class)))) & 0x80) != 0;
    }

    public boolean isStuck() {
    }

    public boolean isStuck(int v) {
    }

    public boolean isTopPosition() {
    }

    public boolean isTopPosition(int v) {
        return (((int)(((Integer)this.get(10, 1, Integer.class, v)))) & 0x20) != 0;
    }

    public boolean isTripleClick() {
    }

    public boolean isYawInLimit() {
    }

    public boolean isYawInLimit(int v) {
    }

    class dji.midware.data.model.P3.DataGimbalGetPushParams.1 {
    }

}

