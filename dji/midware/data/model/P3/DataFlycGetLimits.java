package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycGetLimits extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MODE extends Enum {
        private static final MODE[] $VALUES;
        public static final enum MODE Far;
        public static final enum MODE High;
        public static final enum MODE Low;
        public static final enum MODE OTHER;
        private int data;

        static {
        }

        private MODE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static MODE find(int v) {
        }

        public int value() {
        }

        public static MODE valueOf(String s) {
        }

        public static MODE[] values() {
        }
    }

    private static DataFlycGetLimits instance;
    private MODE mode;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)this.mode.value();
    }

    public static DataFlycGetLimits getInstance() {
    }

    public MODE getMode() {
        return MODE.find(this._recData[0]);
    }

    public int getValue() {
    }

    public DataFlycGetLimits setMode(MODE dataFlycGetLimits$MODE0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

