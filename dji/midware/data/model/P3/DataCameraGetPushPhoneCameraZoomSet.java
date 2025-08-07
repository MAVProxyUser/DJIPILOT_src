package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataCameraGetPushPhoneCameraZoomSet extends DataBase {
    private final String TAG;
    private static DataCameraGetPushPhoneCameraZoomSet instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetPushPhoneCameraZoomSet getInstance() {
    }

    public int getSetZoomSpeed() {
    }

    public int getZoomDirection() {
    }

    public int getZoomFocusLenthHigh() {
        return (int)(((Integer)this.get(3, 1, Integer.class)));
    }

    public int getZoomType() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }
}

