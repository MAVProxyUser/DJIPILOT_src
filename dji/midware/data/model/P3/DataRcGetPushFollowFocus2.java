package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataRcGetPushFollowFocus2 extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CtrlDirection extends Enum {
        private static final CtrlDirection[] $VALUES;
        public static final enum CtrlDirection CCW;
        public static final enum CtrlDirection CW;
        public static final enum CtrlDirection OTHER;
        private int data;

        static {
            CtrlDirection.CW = new CtrlDirection("CW", 0, 0);
            CtrlDirection.CCW = new CtrlDirection("CCW", 1, 1);
            CtrlDirection.OTHER = new CtrlDirection("OTHER", 2, 10);
            CtrlDirection.$VALUES = new CtrlDirection[]{CtrlDirection.CW, CtrlDirection.CCW, CtrlDirection.OTHER};
        }

        private CtrlDirection(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CtrlDirection find(int v) {
            CtrlDirection dataRcGetPushFollowFocus2$CtrlDirection0 = CtrlDirection.OTHER;
            for(int v1 = 0; v1 < CtrlDirection.values().length; ++v1) {
                if(CtrlDirection.values()[v1]._equals(v)) {
                    return CtrlDirection.values()[v1];
                }
            }
            return dataRcGetPushFollowFocus2$CtrlDirection0;
        }

        public int value() {
        }

        public static CtrlDirection valueOf(String s) {
        }

        public static CtrlDirection[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CtrlType extends Enum {
        private static final CtrlType[] $VALUES;
        public static final enum CtrlType APERTURE;
        public static final enum CtrlType FOCUS_LENGTH;
        public static final enum CtrlType FOCUS_POSITION;
        public static final enum CtrlType OTHER;
        private int data;

        static {
        }

        private CtrlType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static CtrlType find(int v) {
        }

        public int value() {
        }

        public static CtrlType valueOf(String s) {
        }

        public static CtrlType[] values() {
        }
    }

    private static DataRcGetPushFollowFocus2 instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public CtrlDirection getCtrlDirection() {
    }

    public CtrlType getCtrlType() {
    }

    public int getCurCtrlStatus() {
    }

    public int getCurrentValue() {
        return (int)(((Integer)this.get(1, 2, Integer.class)));
    }

    public int getHandWheelType() {
    }

    public static DataRcGetPushFollowFocus2 getInstance() {
        DataRcGetPushFollowFocus2 dataRcGetPushFollowFocus20;
        Class class0 = DataRcGetPushFollowFocus2.class;
        synchronized(class0) {
            if(DataRcGetPushFollowFocus2.instance == null) {
                DataRcGetPushFollowFocus2.instance = new DataRcGetPushFollowFocus2();
            }
            dataRcGetPushFollowFocus20 = DataRcGetPushFollowFocus2.instance;
        }
        return dataRcGetPushFollowFocus20;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }
}

