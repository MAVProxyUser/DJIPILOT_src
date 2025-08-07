package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class NRTKGGASender extends DataBase implements DJIDataSyncListener {
    static class Holder {
        private static NRTKGGASender kHj;

        static {
        }

        static NRTKGGASender dxU() {
        }
    }

    private double latitude;
    private double longitude;
    private DeviceType receiver;
    private int receiverId;

    public NRTKGGASender IIlllllllll(double f, double f1) {
    }

    public NRTKGGASender Wwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static NRTKGGASender getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

