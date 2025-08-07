package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOnBoardSdkGetPowerState extends DataBase implements DJIDataSyncListener {
    private static DataOnBoardSdkGetPowerState instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getElectricCurrent() {
    }

    public static DataOnBoardSdkGetPowerState getInstance() {
    }

    public boolean isOverLoaded() {
    }

    public boolean isPowerOn() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

