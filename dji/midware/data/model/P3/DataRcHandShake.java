package dji.midware.data.model.P3;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;

public class DataRcHandShake extends DataBase implements DJIDataAsync2Listener {
    private static DataRcHandShake kCo;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)Ccode.OK.value();
    }

    public String dwD() {
    }

    private int getDataLength() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public static DataRcHandShake getInstance() {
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

