package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataModule4GGetRTT extends DataBase implements DJIDataSyncListener {
    @interface RttFixedAddressNum {
    }

    public static final int A114;
    public static final int AMAZON;
    public static final int BAIDU;
    public static final int DJI;
    public static final int FACEBOOK;
    public static final int GOOGLE;
    public static final int QQ;
    public static final int TAOBAO;
    private boolean isRttFixed;
    private String mAddress;
    private int mFixedNum;
    private DeviceType mReceiver;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getRtt() {
    }

    public DataModule4GGetRTT setAddress(String s) {
    }

    public DataModule4GGetRTT setFixAddress(int v) {
    }

    public DataModule4GGetRTT setRTTFixed(boolean z) {
    }

    public DataModule4GGetRTT setReceiverType(DeviceType deviceType0) {
        this.mReceiver = deviceType0;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

