package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSimulatorSetGetArea extends DataBase implements DJIDataSyncListener {
    private static DataSimulatorSetGetArea instance;
    private float mAreaX;
    private float mAreaY;
    private float mAreaZ;
    private int mFlag;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSimulatorSetGetArea getInstance() {
    }

    public DataSimulatorSetGetArea setAckFlag(boolean z) {
        if(z) {
            this.mFlag = 1;
            return this;
        }
        this.mFlag = 0;
        return this;
    }

    public DataSimulatorSetGetArea setAreaX(float f) {
    }

    public DataSimulatorSetGetArea setAreaY(float f) {
    }

    public DataSimulatorSetGetArea setAreaZ(float f) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

