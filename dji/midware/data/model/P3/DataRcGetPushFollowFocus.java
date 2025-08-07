package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataRcGetPushFollowFocus extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CtrlDirection extends Enum {
        private static final CtrlDirection[] $VALUES;
        public static final enum CtrlDirection CCW;
        public static final enum CtrlDirection CW;
        public static final enum CtrlDirection OTHER;
        private int data;

        static {
        }

        private CtrlDirection(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static CtrlDirection find(int v) {
            CtrlDirection dataRcGetPushFollowFocus$CtrlDirection0 = CtrlDirection.OTHER;
            for(int v1 = 0; v1 < CtrlDirection.values().length; ++v1) {
                if(CtrlDirection.values()[v1]._equals(v)) {
                    return CtrlDirection.values()[v1];
                }
            }
            return dataRcGetPushFollowFocus$CtrlDirection0;
        }

        public int value() {
        }

        public static CtrlDirection valueOf(String s) {
        }

        public static CtrlDirection[] values() {
            return (CtrlDirection[])CtrlDirection.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CtrlType extends Enum {
        private static final CtrlType[] $VALUES;
        public static final enum CtrlType APERTURE;
        public static final enum CtrlType FOCAL_LENGTH;
        public static final enum CtrlType OTHER;
        private int data;

        static {
        }

        private CtrlType(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static CtrlType find(int v) {
        }

        public int value() {
        }

        public static CtrlType valueOf(String s) {
            return (CtrlType)Enum.valueOf(CtrlType.class, s);
        }

        public static CtrlType[] values() {
        }
    }

    private static DataRcGetPushFollowFocus instance;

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
    }

    public static DataRcGetPushFollowFocus getInstance() {
        DataRcGetPushFollowFocus dataRcGetPushFollowFocus0;
        Class class0 = DataRcGetPushFollowFocus.class;
        synchronized(class0) {
            if(DataRcGetPushFollowFocus.instance == null) {
                DataRcGetPushFollowFocus.instance = new DataRcGetPushFollowFocus();
            }
            dataRcGetPushFollowFocus0 = DataRcGetPushFollowFocus.instance;
        }
        return dataRcGetPushFollowFocus0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
        this.setRecData(arr_b);
        this.post();
    }
}

