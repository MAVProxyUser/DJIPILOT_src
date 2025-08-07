package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataNRTKTransfer extends DataBase implements NRTKTransferInterface, DJIDataSyncListener {
    private byte[] data;
    private int index;
    private DeviceType receiver;
    private int receiverId;
    private int type;

    public DataNRTKTransfer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, int v) {
    }

    @Override  // dji.midware.data.model.P3.NRTKTransferInterface
    public NRTKTransferInterface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        byte[] arr_b = this.data;
        if(arr_b != null) {
            this._sendData = new byte[arr_b.length + 2];
            this._sendData[0] = (byte)this.index;
            this._sendData[1] = (byte)this.type;
            System.arraycopy(this.data, 0, this._sendData, 2, this.data.length);
            return;
        }
        this._sendData = new byte[2];
        this._sendData[0] = (byte)this.index;
        this._sendData[1] = (byte)this.type;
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

