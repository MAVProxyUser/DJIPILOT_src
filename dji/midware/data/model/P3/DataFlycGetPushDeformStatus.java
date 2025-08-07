package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlycGetPushDeformStatus extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DEFORM_MODE extends Enum {
        private static final DEFORM_MODE[] $VALUES;
        public static final enum DEFORM_MODE Normal;
        public static final enum DEFORM_MODE OTHER;
        public static final enum DEFORM_MODE Pack;
        public static final enum DEFORM_MODE Protect;
        private int data;

        static {
        }

        private DEFORM_MODE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DEFORM_MODE find(int v) {
        }

        public int value() {
        }

        public static DEFORM_MODE valueOf(String s) {
            return (DEFORM_MODE)Enum.valueOf(DEFORM_MODE.class, s);
        }

        public static DEFORM_MODE[] values() {
        }
    }

    private static DataFlycGetPushDeformStatus instance;

    static {
    }

    public DataFlycGetPushDeformStatus() {
    }

    public DataFlycGetPushDeformStatus(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean errReasionFixing() {
        return (((int)(((Integer)this.get(1, 1, Integer.class)))) & 1) != 0;
    }

    public DEFORM_MODE getDeformMode() {
    }

    public TRIPOD_STATUS getDeformStatus() {
    }

    public static DataFlycGetPushDeformStatus getInstance() {
        DataFlycGetPushDeformStatus dataFlycGetPushDeformStatus0;
        Class class0 = DataFlycGetPushDeformStatus.class;
        synchronized(class0) {
            if(DataFlycGetPushDeformStatus.instance == null) {
                DataFlycGetPushDeformStatus.instance = new DataFlycGetPushDeformStatus();
            }
            dataFlycGetPushDeformStatus0 = DataFlycGetPushDeformStatus.instance;
        }
        return dataFlycGetPushDeformStatus0;
    }

    public boolean isDeformProtected() {
    }

    public boolean isExceptionState() {
    }
}

