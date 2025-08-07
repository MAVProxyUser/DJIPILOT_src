package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataGetPushDataFromPayload extends DataBase {
    private static DataGetPushDataFromPayload instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public byte[] getData() {
    }

    public int getDataLength() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public static DataGetPushDataFromPayload getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

