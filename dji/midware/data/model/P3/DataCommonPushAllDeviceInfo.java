package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdCommon.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import java.util.Arrays;

public class DataCommonPushAllDeviceInfo extends DataBase {
    static class SingletonHolder {
        private static final DataCommonPushAllDeviceInfo kpb;

        static {
            SingletonHolder.kpb = new DataCommonPushAllDeviceInfo();
        }

        static DataCommonPushAllDeviceInfo dsk() {
            return SingletonHolder.kpb;
        }
    }

    private static final String TAG;
    private static final int koV;
    private static final int koW;
    public static final int koX;
    public static final int koY;
    private int koZ;
    private int kpa;

    static {
        DataCommonPushAllDeviceInfo.TAG = DataCommonPushAllDeviceInfo.class.getSimpleName();
    }

    public DataCommonPushAllDeviceInfo Ls(int v) {
    }

    public DataCommonPushAllDeviceInfo Lt(int v) {
        this.kpa = v;
        return this;
    }

    private void akC() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean dsi() {
    }

    public boolean dsj() {
    }

    private int getDeviceType() {
    }

    public static DataCommonPushAllDeviceInfo getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
        if(this.pack.cmdSet == CmdSet.COMMON.value() && this.pack.cmdId == CmdIdType.PushAllDeviceInfo.value()) {
            this.start();
            return true;
        }
        return Arrays.equals(this._recData, arr_b) ^ 1;
    }

    public boolean isConnected() {
        switch(((int)(((Integer)this.get(2, 2, Integer.class)))) & 0xFF) {
            case 17: 
            case 68: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    public void start() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void start(SendPack sendPack0) {
    }
}

