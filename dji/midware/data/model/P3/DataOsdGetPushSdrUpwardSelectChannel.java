package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOsdGetPushSdrUpwardSelectChannel extends DataBase {
    private static DataOsdGetPushSdrUpwardSelectChannel instance;
    private int mSelectChannelCnt;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOsdGetPushSdrUpwardSelectChannel getInstance() {
    }

    public int getSelectChannelCount() {
    }

    public float[] getSelectChannelList() {
    }

    public float getSelectChannelType() {
        return (float)(((Float)this.get(0, 4, Float.class)));
    }
}

