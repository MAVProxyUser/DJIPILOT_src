package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataCameraGetPushCurPanoFileName extends DataBase {
    private static DataCameraGetPushCurPanoFileName instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public long getCreateTime() {
        return (long)(((Long)this.get(28, 4, Long.class)));
    }

    public int getCurSavedNumber() {
    }

    public int getCurTakenNumber() {
    }

    public long getFileSize() {
    }

    public long getIndex() {
    }

    public static DataCameraGetPushCurPanoFileName getInstance() {
    }

    public long getPanoCreateTime() {
    }

    public int getTotalNumber() {
    }
}

