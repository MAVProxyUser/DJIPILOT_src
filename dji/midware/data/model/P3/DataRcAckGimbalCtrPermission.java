package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;

public class DataRcAckGimbalCtrPermission extends DataBase implements DJIDataAsync2Listener {
    private static DataRcAckGimbalCtrPermission instance;
    private boolean isAgree;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcAckGimbalCtrPermission getInstance() {
    }

    public String getName() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public DataRcAckGimbalCtrPermission setIsAgree(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
    }
}

