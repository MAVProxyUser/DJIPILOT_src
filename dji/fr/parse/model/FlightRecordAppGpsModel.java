package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.util.BytesUtil;

public class FlightRecordAppGpsModel extends DataBase {
    public float jfQ;
    public double latitude;
    private static final int length;
    public double longitude;

    public FlightRecordAppGpsModel(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void clear() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public byte[] getRecData() {
        byte[] arr_b = new byte[20];
        BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BytesUtil.Sssssssss(this.latitude), arr_b, 0);
        BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BytesUtil.Sssssssss(this.longitude), arr_b, 8);
        BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BytesUtil.O0000(this.jfQ), arr_b, 16);
        return arr_b;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }
}

