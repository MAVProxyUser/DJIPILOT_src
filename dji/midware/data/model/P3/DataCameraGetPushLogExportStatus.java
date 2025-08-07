package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataCameraGetPushLogExportStatus extends DataBase {
    private static DataCameraGetPushLogExportStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getError() {
    }

    public static DataCameraGetPushLogExportStatus getInstance() {
        DataCameraGetPushLogExportStatus dataCameraGetPushLogExportStatus0;
        Class class0 = DataCameraGetPushLogExportStatus.class;
        synchronized(class0) {
            if(DataCameraGetPushLogExportStatus.instance == null) {
                DataCameraGetPushLogExportStatus.instance = new DataCameraGetPushLogExportStatus();
            }
            dataCameraGetPushLogExportStatus0 = DataCameraGetPushLogExportStatus.instance;
        }
        return dataCameraGetPushLogExportStatus0;
    }

    public int getProgress() {
    }

    public int getStatus() {
    }
}

