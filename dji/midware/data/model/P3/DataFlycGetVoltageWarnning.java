package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycGetVoltageWarnning extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class WarnningLevel extends Enum {
        private static final WarnningLevel[] $VALUES;
        public static final enum WarnningLevel First;
        public static final enum WarnningLevel OTHER;
        public static final enum WarnningLevel Second;
        private int data;

        static {
        }

        private WarnningLevel(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static WarnningLevel find(int v) {
        }

        public int value() {
        }

        public static WarnningLevel valueOf(String s) {
        }

        public static WarnningLevel[] values() {
        }
    }

    private static DataFlycGetVoltageWarnning instance;
    private WarnningLevel level;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)this.level.value();
    }

    public static DataFlycGetVoltageWarnning getInstance() {
    }

    public int getValue() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public WarnningLevel getWarnningLevel() {
        return WarnningLevel.find(this._recData[0]);
    }

    public boolean isNeedGoHome() {
    }

    public boolean isNeedLanding() {
        return this._recData[2] == 2;
    }

    public void setWarnningLevel(WarnningLevel dataFlycGetVoltageWarnning$WarnningLevel0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

