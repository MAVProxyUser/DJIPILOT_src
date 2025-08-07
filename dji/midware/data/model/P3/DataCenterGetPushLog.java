package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataCenterGetPushLog extends DataBase {
    private static DataCenterGetPushLog instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCenterGetPushLog getInstance() {
        DataCenterGetPushLog dataCenterGetPushLog0;
        Class class0 = DataCenterGetPushLog.class;
        synchronized(class0) {
            if(DataCenterGetPushLog.instance == null) {
                DataCenterGetPushLog.instance = new DataCenterGetPushLog();
            }
            dataCenterGetPushLog0 = DataCenterGetPushLog.instance;
        }
        return dataCenterGetPushLog0;
    }

    public String getLog() {
        return this.get(1, this._recData.length - 1);
    }

    public int getType() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }
}

