package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataNRTKNewTransfer extends DataBase implements NRTKTransferInterface, DJIDataSyncListener {
    private byte[] data;
    private int index;
    private DeviceType receiver;
    private int receiverId;
    private int type;

    public DataNRTKNewTransfer() {
        this.receiver = DeviceType.OSD;
        this.receiverId = 0;
    }

    @Override  // dji.midware.data.model.P3.NRTKTransferInterface
    public NRTKTransferInterface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, int v) {
    }

    public DataNRTKNewTransfer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.model.P3.NRTKTransferInterface
    public void setData(byte[] arr_b, int v, int v1) {
    }

    @Override  // dji.midware.data.model.P3.NRTKTransferInterface
    public void start() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

