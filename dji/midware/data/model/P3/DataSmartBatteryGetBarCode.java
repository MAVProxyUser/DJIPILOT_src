package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSmartBatteryGetBarCode extends DataBase implements DJIDataSyncListener {
    private int index;
    private static DataSmartBatteryGetBarCode mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[9];
        this._sendData[0] = (byte)this.index;
    }

    public String getBarCode() {
    }

    public byte[] getBarCodeBytes() {
    }

    public int getIndex() {
    }

    public static DataSmartBatteryGetBarCode getInstance() {
    }

    public int getLength() {
    }

    public int getResult() {
    }

    public DataSmartBatteryGetBarCode setIndex(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

