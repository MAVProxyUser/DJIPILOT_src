package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyeGetPushOmniAvoidance extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Direction extends Enum {
        private static final Direction[] $VALUES;
        public static final enum Direction BACK;
        public static final enum Direction BOTTOM;
        public static final enum Direction FRONT;
        public static final enum Direction LEFT;
        public static final enum Direction OTHER;
        public static final enum Direction RIGHT;
        public static final enum Direction TOP;
        private final int data;

        static {
        }

        private Direction(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static Direction find(int v) {
        }

        public static Direction valueOf(String s) {
        }

        public static Direction[] values() {
            return (Direction[])Direction.$VALUES.clone();
        }
    }

    static class SingletonHolder {
        private static final DataEyeGetPushOmniAvoidance INSTANCE;

        static {
        }

        static DataEyeGetPushOmniAvoidance access$000() {
        }
    }

    private int[] mCacheDatas;
    private int[] mCacheDistances;
    private int[] mCacheLevels;

    public DataEyeGetPushOmniAvoidance(boolean z) {
        super(z);
        this.mCacheDatas = null;
        this.mCacheLevels = null;
        this.mCacheDistances = null;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public Direction getDirection() {
    }

    public static DataEyeGetPushOmniAvoidance getInstance() {
    }

    public int getObserveCount() {
    }

    public int[] getObserveDistances() {
    }

    public int[] getObserveLevels() {
    }

    public short getObserveSize() {
    }

    public int[] getObserveValues() {
    }

    public short getTimeStamp() {
        return (short)(((Short)this.get(2, 2, Short.class)));
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isWantPush() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }
}

