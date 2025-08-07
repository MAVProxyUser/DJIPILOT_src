package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSimulatorSetGetWind extends DataBase implements DJIDataSyncListener {
    private static DataSimulatorSetGetWind instance;
    private int mFlag;
    private int mWindSpeedX;
    private int mWindSpeedY;
    private int mWindSpeedZ;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean getAckFlag() {
    }

    public boolean getInitFlag() {
    }

    public static DataSimulatorSetGetWind getInstance() {
    }

    public int getWindSpeedX() {
    }

    public int getWindSpeedY() {
    }

    public int getWindSpeedZ() {
    }

    public DataSimulatorSetGetWind setAckFlag(boolean z) {
        if(z) {
            this.mFlag |= 1;
            return this;
        }
        this.mFlag = this.mFlag;
        return this;
    }

    public DataSimulatorSetGetWind setInitFlag(boolean z) {
        if(z) {
            this.mFlag |= 2;
            return this;
        }
        this.mFlag = this.mFlag;
        return this;
    }

    public DataSimulatorSetGetWind setWindSpeedX(int v) {
    }

    public DataSimulatorSetGetWind setWindSpeedY(int v) {
    }

    public DataSimulatorSetGetWind setWindSpeedZ(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

