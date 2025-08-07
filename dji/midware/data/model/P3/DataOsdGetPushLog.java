package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOsdGetPushLog extends DataBase {
    private static DataOsdGetPushLog instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOsdGetPushLog getInstance() {
    }

    public String getLog() {
        return this.get(1, this._recData.length - 1);
    }

    public int getType() {
    }
}

