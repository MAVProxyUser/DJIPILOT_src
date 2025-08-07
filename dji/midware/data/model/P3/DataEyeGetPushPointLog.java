package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.util.BytesUtil;

public class DataEyeGetPushPointLog extends DataBase {
    private static DataEyeGetPushPointLog instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeGetPushPointLog getInstance() {
    }

    public String getLog() {
        return BytesUtil.Oooo(this._recData);
    }
}

