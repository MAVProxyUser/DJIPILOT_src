package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataHMSGetHistory extends DataBase implements DJIDataSyncListener {
    static class Inner {
        private static DataHMSGetHistory INSTANCE;

        static {
        }

        static DataHMSGetHistory access$000() {
        }
    }

    private static final byte CMD_END;
    private static final byte CMD_START;
    public static final short HMS_RECEIVER_ID;
    private byte cmd;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataHMSGetHistory getInstance() {
    }

    public String getPath() {
    }

    public void preEnd() {
        this.cmd = 0;
    }

    public void preStart() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

