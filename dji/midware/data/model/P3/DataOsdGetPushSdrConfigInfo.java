package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOsdGetPushSdrConfigInfo extends DataBase {
    private static DataOsdGetPushSdrConfigInfo instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getBand() {
        return (int)(((Integer)this.get(2, 1, Integer.class)));
    }

    public static DataOsdGetPushSdrConfigInfo getInstance() {
        DataOsdGetPushSdrConfigInfo dataOsdGetPushSdrConfigInfo0;
        Class class0 = DataOsdGetPushSdrConfigInfo.class;
        synchronized(class0) {
            if(DataOsdGetPushSdrConfigInfo.instance == null) {
                DataOsdGetPushSdrConfigInfo.instance = new DataOsdGetPushSdrConfigInfo();
            }
            dataOsdGetPushSdrConfigInfo0 = DataOsdGetPushSdrConfigInfo.instance;
        }
        return dataOsdGetPushSdrConfigInfo0;
    }

    public int getNF() {
    }
}

