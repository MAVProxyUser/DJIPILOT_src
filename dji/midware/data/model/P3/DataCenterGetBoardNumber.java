package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.base.DJICommonDataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCenterGetBoardNumber extends DJICommonDataBase implements DJIDataSyncListener {
    private DeviceType deviceType;
    private static DataCenterGetBoardNumber instance;
    private int modelId;

    public DataCenterGetBoardNumber() {
        this.deviceType = DeviceType.BATTERY;
        this.modelId = -1;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String getBoardNumber() {
    }

    public static DataCenterGetBoardNumber getInstance() {
    }

    public DataCenterGetBoardNumber setDeviceModel(int v) {
        this.modelId = v;
        return this;
    }

    public DataCenterGetBoardNumber setDeviceType(DeviceType deviceType0) {
        this.deviceType = deviceType0;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

