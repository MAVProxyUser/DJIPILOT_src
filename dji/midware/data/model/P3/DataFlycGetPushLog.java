package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlycGetPushLog extends DataBase {
    private static DataFlycGetPushLog instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycGetPushLog getInstance() {
    }

    public String getLog() {
    }

    public int getType() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }
}

