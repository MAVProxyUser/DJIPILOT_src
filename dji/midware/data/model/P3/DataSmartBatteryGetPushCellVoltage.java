package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSmartBatteryGetPushCellVoltage extends DataBase implements DJIDataSyncListener {
    private int dataOffset;
    private int index;
    private boolean isRequestPush;
    private boolean isStopPush;
    private static DataSmartBatteryGetPushCellVoltage mInstance;
    private int pushFreq;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getCells() {
    }

    public byte[] getDataForRecord() {
    }

    public int getIndex() {
    }

    public static DataSmartBatteryGetPushCellVoltage getInstance() {
    }

    public int getResult() {
    }

    public int[] getVoltages() {
    }

    public DataSmartBatteryGetPushCellVoltage setContinuePush(boolean z) {
    }

    public DataSmartBatteryGetPushCellVoltage setIndex(int v) {
        this.index = v;
        return this;
    }

    public DataSmartBatteryGetPushCellVoltage setPushFreq(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }

    public DataSmartBatteryGetPushCellVoltage setRequestPush(boolean z) {
        this.isRequestPush = z;
        this.dataOffset = this.isRequestPush ^ 1;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

