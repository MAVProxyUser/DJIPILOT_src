package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlycGetPushActiveRequest extends DataBase {
    private static DataFlycGetPushActiveRequest instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String getAppBundleId() {
    }

    public int getAppId() {
    }

    public int getAppLevel() {
        return (int)(((Integer)this.get(4, 4, Integer.class)));
    }

    public int getAppVersion() {
    }

    public String getDevSn() {
    }

    public static DataFlycGetPushActiveRequest getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

