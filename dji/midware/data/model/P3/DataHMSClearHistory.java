package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataHMSClearHistory extends DataBase implements DJIDataSyncListener {
    static class Inner {
        private static DataHMSClearHistory kxn;

        static {
        }

        static DataHMSClearHistory duI() {
        }
    }

    public static final short HMS_RECEIVER_ID;
    public static final short kxl;
    private short kxm;

    public void Wwwwwwwww(short v) {
        this.kxm = v;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = BytesUtil.Kkkkkkkkkkkkkkkkkkkkk(this.kxm);
    }

    public static DataHMSClearHistory getInstance() {
    }

    public Integer getLevel() {
        return (Integer)this.get(0, 1, Integer.class);
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

