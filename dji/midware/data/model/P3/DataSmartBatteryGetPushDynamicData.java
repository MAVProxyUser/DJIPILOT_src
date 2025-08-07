package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSmartBatteryGetPushDynamicData extends DataBase implements DJIDataSyncListener {
    private int dataOffset;
    private int index;
    private boolean isRequestPush;
    private boolean isStopPush;
    private static DataSmartBatteryGetPushDynamicData mInstance;
    private int pushFreq;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getBatteryHeatState() {
    }

    public int getCellSize() {
    }

    public int getCurrent() {
        return (int)(((Integer)this.get(this.dataOffset + 5, 4, Integer.class)));
    }

    public byte[] getDataForRecord() {
    }

    public int getFullCapacity() {
    }

    public int getIndex() {
    }

    public static DataSmartBatteryGetPushDynamicData getInstance() {
    }

    public int getRelativeCapacityPercentage() {
    }

    public int getRemainCapacity() {
        return (int)(((Integer)this.get(this.dataOffset + 13, 4, Integer.class)));
    }

    public int getResult() {
    }

    public long getStatus() {
        return (long)(((Long)this.get(this.dataOffset + 21, 8, Long.class)));
    }

    public int getTemperature() {
    }

    public long getVersion() {
    }

    public int getVoltage() {
    }

    public boolean isBatteryEmbedOk() {
        return (((short)(((Short)this.get(this.dataOffset + 27, 2, Short.class)))) >> 10 & 1) == 0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public boolean isSentByBaseStation() {
    }

    public DataSmartBatteryGetPushDynamicData setContinuePush(boolean z) {
    }

    public DataSmartBatteryGetPushDynamicData setIndex(int v) {
        this.index = v;
        return this;
    }

    public DataSmartBatteryGetPushDynamicData setPushFreq(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }

    public DataSmartBatteryGetPushDynamicData setRequestPush(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

