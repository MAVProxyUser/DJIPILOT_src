package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOsdGetPushSdrStatusInfo extends DataBase {
    private static DataOsdGetPushSdrStatusInfo instance;
    private String[] mTitleName;
    private float[] mValue;

    static {
    }

    public DataOsdGetPushSdrStatusInfo() {
        this.mTitleName = new String[0x20];
        this.mValue = new float[0x20];
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOsdGetPushSdrStatusInfo getInstance() {
        DataOsdGetPushSdrStatusInfo dataOsdGetPushSdrStatusInfo0;
        Class class0 = DataOsdGetPushSdrStatusInfo.class;
        synchronized(class0) {
            if(DataOsdGetPushSdrStatusInfo.instance == null) {
                DataOsdGetPushSdrStatusInfo.instance = new DataOsdGetPushSdrStatusInfo();
            }
            dataOsdGetPushSdrStatusInfo0 = DataOsdGetPushSdrStatusInfo.instance;
        }
        return dataOsdGetPushSdrStatusInfo0;
    }

    public String[] getTitleList() {
        if(this._recData == null) {
            return this.mTitleName;
        }
        for(int v = 0; v < 0x20; ++v) {
            String[] arr_s = this.mTitleName;
            arr_s[v] = this.getUTF8(v * 12, 8);
        }
        return this.mTitleName;
    }

    public float[] getValueList() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

