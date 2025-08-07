package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.util.BytesUtil;

public class DataEyeGetPushTrackLog extends DataBase {
    private static DataEyeGetPushTrackLog instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeGetPushTrackLog getInstance() {
    }

    public String getLog() {
        return BytesUtil.Oooo(this._recData);
    }
}

