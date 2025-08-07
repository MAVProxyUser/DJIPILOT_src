package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataHMSSetMsgRegistration extends DataBase implements DJIDataSyncListener {
    static class Inner {
        private static DataHMSSetMsgRegistration kxv;

        static {
            Inner.kxv = new DataHMSSetMsgRegistration();
        }

        static DataHMSSetMsgRegistration duU() {
        }
    }

    public static final short HMS_RECEIVER_ID;
    private byte cmd;
    private static final byte kxt;
    private static final byte kxu;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public void duS() {
        this.cmd = 1;
    }

    public void duT() {
    }

    public static DataHMSSetMsgRegistration getInstance() {
        return Inner.duU();
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

