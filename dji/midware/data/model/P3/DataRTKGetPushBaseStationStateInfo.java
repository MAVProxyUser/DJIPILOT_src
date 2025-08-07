package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataRTKGetPushBaseStationStateInfo extends DataBase {
    private static final String TAG;
    private static DataRTKGetPushBaseStationStateInfo instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getErrorCode() {
    }

    public static DataRTKGetPushBaseStationStateInfo getInstance() {
    }

    public int getSavedLocationType() {
        return (int)(((Integer)this.get(0x20, 1, Integer.class)));
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }
}

