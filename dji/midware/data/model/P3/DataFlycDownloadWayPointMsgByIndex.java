package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.ArrayList;

public class DataFlycDownloadWayPointMsgByIndex extends DataBase implements DJIDataSyncListener {
    private int index;
    private static DataFlycDownloadWayPointMsgByIndex ktf;

    static {
    }

    public DataFlycDownloadWayPointMsgByIndex Ms(int v) {
        this.index = v;
        return this;
    }

    public int app() {
    }

    public ArrayList cUA() {
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < 16; ++v) {
            arrayList0.add(ACTION.find(((Integer)this.get(v + 43, 1, Integer.class)).intValue()));
        }
        return arrayList0;
    }

    public ArrayList cUB() {
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < 16; ++v) {
            arrayList0.add(Integer.valueOf(((Short)this.get(v * 2 + 59, 2, Short.class)).shortValue()));
        }
        return arrayList0;
    }

    public float cUr() {
    }

    public short cUs() {
    }

    public short cUt() {
        return (short)(((Short)this.get(28, 2, Short.class)));
    }

    public TURNMODE cUu() {
    }

    public int cUv() {
        return (int)(((Integer)this.get(34, 1, Integer.class)));
    }

    public int cUw() {
    }

    public boolean cUx() {
    }

    public short cUy() {
        return (short)(((Short)this.get(40, 2, Short.class)));
    }

    public int cUz() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getAltitude() {
    }

    public byte[] getBodyData() {
        if(this._recData != null && this._recData.length >= 1) {
            byte[] arr_b = new byte[this._recData.length - 1];
            System.arraycopy(this._recData, 1, arr_b, 0, arr_b.length);
            return arr_b;
        }
        return null;
    }

    public int getIndex() {
    }

    public static DataFlycDownloadWayPointMsgByIndex getInstance() {
    }

    public double getLatitude() {
        return (double)(((Double)this.get(2, 8, Double.class)));
    }

    public double getLongitude() {
        return (double)(((Double)this.get(10, 8, Double.class)));
    }

    public int getRepeatNum() {
    }

    public int getResult() {
    }

    public boolean hasSpeed() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

