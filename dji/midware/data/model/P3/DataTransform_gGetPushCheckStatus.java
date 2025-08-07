package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataTransform_gGetPushCheckStatus extends DataBase {
    private static DataTransform_gGetPushCheckStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataTransform_gGetPushCheckStatus getInstance() {
        DataTransform_gGetPushCheckStatus dataTransform_gGetPushCheckStatus0;
        Class class0 = DataTransform_gGetPushCheckStatus.class;
        synchronized(class0) {
            if(DataTransform_gGetPushCheckStatus.instance == null) {
                DataTransform_gGetPushCheckStatus.instance = new DataTransform_gGetPushCheckStatus();
            }
            dataTransform_gGetPushCheckStatus0 = DataTransform_gGetPushCheckStatus.instance;
        }
        return dataTransform_gGetPushCheckStatus0;
    }

    public boolean isOK() {
    }
}

