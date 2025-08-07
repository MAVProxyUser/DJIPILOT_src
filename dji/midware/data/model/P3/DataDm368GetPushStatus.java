package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataDm368GetPushStatus extends DataBase {
    private static DataDm368GetPushStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getDualEncodeModePercentage() {
    }

    public int getEncodeMode() {
        return (int)(((Integer)this.get(4, 1, Integer.class)));
    }

    public static DataDm368GetPushStatus getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public boolean isDisableLiveview() {
    }

    public boolean isDualEncodeModeSupported() {
        return this.getRecDataLen() >= 6;
    }
}

