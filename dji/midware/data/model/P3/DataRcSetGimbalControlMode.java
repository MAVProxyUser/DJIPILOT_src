package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcSetGimbalControlMode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MODE extends Enum {
        public static final enum MODE OTHER;
        public static final enum MODE Pitch;
        public static final enum MODE Roll;
        public static final enum MODE Yaw;
        private int data;
        private static final MODE[] kDh;

        static {
        }

        private MODE(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static MODE find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static MODE valueOf(String s) {
        }

        public static MODE[] values() {
        }
    }

    private static DataRcSetGimbalControlMode kDg;
    private MODE mode;

    static {
    }

    public DataRcSetGimbalControlMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE dataRcSetGimbalControlMode$MODE0) {
        this.mode = dataRcSetGimbalControlMode$MODE0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcSetGimbalControlMode getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

