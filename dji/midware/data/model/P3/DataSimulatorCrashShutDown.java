package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSimulatorCrashShutDown extends DataBase implements DJIDataSyncListener {
    private static DataSimulatorCrashShutDown kEi;
    private int mFlag;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSimulatorCrashShutDown getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataSimulatorCrashShutDown tr(boolean z) {
        if(z) {
            this.mFlag = 1;
            return this;
        }
        this.mFlag = 0;
        return this;
    }
}

