package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataGlassGetPushCheckStatus extends DataBase {
    private static DataGlassGetPushCheckStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataGlassGetPushCheckStatus getInstance() {
        DataGlassGetPushCheckStatus dataGlassGetPushCheckStatus0;
        Class class0 = DataGlassGetPushCheckStatus.class;
        synchronized(class0) {
            if(DataGlassGetPushCheckStatus.instance == null) {
                DataGlassGetPushCheckStatus.instance = new DataGlassGetPushCheckStatus();
            }
            dataGlassGetPushCheckStatus0 = DataGlassGetPushCheckStatus.instance;
        }
        return dataGlassGetPushCheckStatus0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushLose() {
    }
}

