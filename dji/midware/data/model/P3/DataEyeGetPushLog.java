package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyeGetPushLog extends DataBase {
    private static DataEyeGetPushLog instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeGetPushLog getInstance() {
    }

    public String getLog() {
        return this.get(0, this._recData.length);
    }

    public byte[] getRecvData() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

