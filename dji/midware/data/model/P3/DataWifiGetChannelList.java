package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataWifiGetChannelList extends DataBase implements DJIDataSyncListener {
    private boolean isSupport5G;
    private int mCurChannel;
    private static DataWifiGetChannelList mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        if(this.isSupport5G) {
            this._sendData[0] = 1;
            return;
        }
        this._sendData[0] = 0;
    }

    public int[] get24GChannelList() {
    }

    public int[] get5GChannelList() {
    }

    public int getCurChannel() {
    }

    public static DataWifiGetChannelList getInstance() {
    }

    public DataWifiGetChannelList setSupport5G(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

