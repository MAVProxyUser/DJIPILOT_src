package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataRcGetPushLog extends DataBase {
    private static DataRcGetPushLog instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetPushLog getInstance() {
    }

    public String getLog() {
        return this._recData == null ? "" : this.get(1, this._recData.length - 1);
    }

    public int getType() {
    }
}

