package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSingleSetMainCameraBandwidthPercent extends DataBase implements DJIDataSyncListener {
    private int percent;
    private int receiverType;

    public DataSingleSetMainCameraBandwidthPercent() {
        this.percent = 5;
        this.setReceiverId(7);
        this.receiverType = DeviceType.GIMBAL.value();
    }

    public DataSingleSetMainCameraBandwidthPercent PN(int v) {
    }

    public DataSingleSetMainCameraBandwidthPercent PO(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

