package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataDm368GetPushLog extends DataBase {
    private static DataDm368GetPushLog instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataDm368GetPushLog getInstance() {
        DataDm368GetPushLog dataDm368GetPushLog0;
        Class class0 = DataDm368GetPushLog.class;
        synchronized(class0) {
            if(DataDm368GetPushLog.instance == null) {
                DataDm368GetPushLog.instance = new DataDm368GetPushLog();
            }
            dataDm368GetPushLog0 = DataDm368GetPushLog.instance;
        }
        return dataDm368GetPushLog0;
    }

    public String getLog() {
    }

    public int getType() {
    }
}

