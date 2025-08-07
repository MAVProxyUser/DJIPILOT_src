package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycExecFly extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TYPE extends Enum {
        private static final TYPE[] $VALUES;
        public static final enum TYPE AUTO_LANDING;
        public static final enum TYPE ENTER_SINGAL;
        public static final enum TYPE OTHER;
        public static final enum TYPE OUT_SINGAL;
        public static final enum TYPE PAUSE_FLY;
        public static final enum TYPE RESUME_FLY;
        public static final enum TYPE START_FLY;
        public static final enum TYPE START_TURN;
        private int data;

        static {
        }

        private TYPE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TYPE find(int v) {
        }

        public int value() {
        }

        public static TYPE valueOf(String s) {
        }

        public static TYPE[] values() {
        }
    }

    private TYPE type;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycExecFly factory() {
        return new DataFlycExecFly();
    }

    public int getAckStatus() {
    }

    public DataFlycExecFly setType(TYPE dataFlycExecFly$TYPE0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

