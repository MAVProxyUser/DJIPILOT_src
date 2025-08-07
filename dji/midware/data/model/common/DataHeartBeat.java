package dji.midware.data.model.common;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;

public class DataHeartBeat extends DataBase implements DJIDataAsync2Listener {
    private static DataHeartBeat kHt;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)Ccode.OK.value();
    }

    public void dxZ() {
    }

    public static DataHeartBeat getInstance() {
        DataHeartBeat dataHeartBeat0;
        Class class0 = DataHeartBeat.class;
        synchronized(class0) {
            if(DataHeartBeat.kHt == null) {
                DataHeartBeat.kHt = new DataHeartBeat();
            }
            dataHeartBeat0 = DataHeartBeat.kHt;
        }
        return dataHeartBeat0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isWantPush() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
    }
}

