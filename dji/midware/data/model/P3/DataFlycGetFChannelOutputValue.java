package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycGetFChannelOutputValue extends DataBase implements DJIDataSyncListener {
    private int portIndex;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)this.portIndex;
    }

    public int getDutyRatio() {
    }

    public int getResult() {
    }

    public boolean isHighElectricLevel() {
    }

    public DataFlycGetFChannelOutputValue setPortIndex(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

