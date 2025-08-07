package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOsdGetPushSdrStatusGroundInfo extends DataBase {
    private static DataOsdGetPushSdrStatusGroundInfo instance;
    private String[] mTitleName;
    private float[] mValue;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOsdGetPushSdrStatusGroundInfo getInstance() {
        DataOsdGetPushSdrStatusGroundInfo dataOsdGetPushSdrStatusGroundInfo0;
        Class class0 = DataOsdGetPushSdrStatusGroundInfo.class;
        synchronized(class0) {
            if(DataOsdGetPushSdrStatusGroundInfo.instance == null) {
                DataOsdGetPushSdrStatusGroundInfo.instance = new DataOsdGetPushSdrStatusGroundInfo();
            }
            dataOsdGetPushSdrStatusGroundInfo0 = DataOsdGetPushSdrStatusGroundInfo.instance;
        }
        return dataOsdGetPushSdrStatusGroundInfo0;
    }

    public String[] getTitleList() {
    }

    public float[] getValueList() {
        if(this._recData == null) {
            return this.mValue;
        }
        for(int v = 0; v < 0x20; ++v) {
            float[] arr_f = this.mValue;
            arr_f[v] = (float)(((Float)this.get(v * 12 + 8, 4, Float.class)));
        }
        return this.mValue;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

