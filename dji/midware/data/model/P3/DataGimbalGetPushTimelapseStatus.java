package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataGimbalGetPushTimelapseStatus extends DataBase {
    private static final String TAG;
    private static final DataGimbalGetPushTimelapseStatus mInstance;

    static {
        DataGimbalGetPushTimelapseStatus.mInstance = new DataGimbalGetPushTimelapseStatus();
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataGimbalGetPushTimelapseStatus getInstance() {
        return DataGimbalGetPushTimelapseStatus.mInstance;
    }

    public int getTimelapseStatus() {
        return ((int)(((Integer)this.get(0, 1, Integer.class)))) & 3;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    protected void start() {
    }
}

