package dji.midware.data.model.common;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonActiveGetVer extends DataBase implements DJIDataSyncListener {
    private DeviceType deviceType;
    private DJIActiveVersion version;

    public DataCommonActiveGetVer Wwwwwww(DeviceType deviceType0) {
        this.deviceType = deviceType0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)TYPE.GetVer.value();
    }

    public DJIActiveVersion dxY() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    class dji.midware.data.model.common.DataCommonActiveGetVer.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$DeviceType;

        static {
        }
    }

}

