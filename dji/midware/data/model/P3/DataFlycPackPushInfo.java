package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlycPackPushInfo extends DataBase {
    private byte[] data;
    private static DataFlycPackPushInfo ktD;
    private int packId;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public byte[] getData() {
    }

    public static DataFlycPackPushInfo getInstance() {
    }

    public int getPackId() {
        return this.packId;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }
}

