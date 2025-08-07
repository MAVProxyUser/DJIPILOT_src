package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOnBoardSdkSetPowerState extends DataBase implements DJIDataSyncListener {
    private boolean powerOn;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[2];
        this._sendData[0] = 0;
        if(this.powerOn) {
            this._sendData[1] = 1;
            return;
        }
        this._sendData[1] = 0;
    }

    public DataOnBoardSdkSetPowerState sS(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

