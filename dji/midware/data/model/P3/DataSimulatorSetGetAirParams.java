package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSimulatorSetGetAirParams extends DataBase implements DJIDataSyncListener {
    private static DataSimulatorSetGetAirParams instance;
    private float mDensity;
    private int mFlag;
    private float mResistanceCoef;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSimulatorSetGetAirParams getInstance() {
    }

    public DataSimulatorSetGetAirParams setAckFlag(boolean z) {
    }

    public DataSimulatorSetGetAirParams setDensity(int v) {
    }

    public DataSimulatorSetGetAirParams setInitFlag(boolean z) {
        if(z) {
            this.mFlag |= 2;
            return this;
        }
        this.mFlag = this.mFlag;
        return this;
    }

    public DataSimulatorSetGetAirParams setResistanceCoef(int v) {
        this.mResistanceCoef = (float)v;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

