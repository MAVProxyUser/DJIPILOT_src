package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOnBoardSdkGetIOState extends DataBase implements DJIDataSyncListener {
    private int iOIndex;
    private static DataOnBoardSdkGetIOState instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getDutyRatio() {
    }

    public int getFrequency() {
    }

    public GPIOMode getGPIOMode() {
    }

    public static DataOnBoardSdkGetIOState getInstance() {
    }

    public IOProperty getProperty() {
    }

    public boolean hasInitialized() {
    }

    public boolean isHighElectricLevel() {
    }

    public DataOnBoardSdkGetIOState setIOIndex(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

