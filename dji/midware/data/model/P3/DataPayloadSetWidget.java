package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataPayloadSetWidget extends DataBase implements DJIDataSyncListener {
    private int kAR;
    private int senderType;
    private int widgetIndex;
    private int widgetValue;

    public DataPayloadSetWidget() {
        this.senderType = DeviceType.GIMBAL.value();
    }

    public DataPayloadSetWidget OP(int v) {
    }

    public DataPayloadSetWidget OQ(int v) {
        this.widgetIndex = v;
        return this;
    }

    public DataPayloadSetWidget OR(int v) {
    }

    public DataPayloadSetWidget OS(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

