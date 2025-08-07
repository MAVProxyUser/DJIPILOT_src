package dji.sdksharedlib.hardware.abstractions.airlink.lb;

import dji.common.VideoDataChannel;
import dji.common.error.DJIError;
import dji.midware.data.model.P3.DataDm368GetPushStatus;
import dji.midware.usb.P3.LB2VideoController.EncodeMode;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.extension.CacheHelper;

public class LB2AbstractionHelper {
    private static final String TAG;
    private Lightbridge2Abstraction lNO;
    private final int lNP;
    private static final int lNQ;
    private static final int lNR;
    private static final int lNS;
    private static final int lNT;
    private DataDm368GetPushStatus lNU;
    boolean lNV;
    int lNW;
    int lNX;
    private int retryTimes;

    public LB2AbstractionHelper(Lightbridge2Abstraction lightbridge2Abstraction0) {
    }

    public void Tc(int v) {
    }

    public void Td(int v) {
        if(v == this.lNX) {
            return;
        }
        this.lNX = v;
    }

    private void dSt() {
        if(this.lNW == -1) {
            Float float0 = (Float)CacheHelper.AE("BandwidthAllocationForLBVideoInputPort");
            if(float0 != null) {
                this.lNW = (int)(((float)float0) * 10.0f);
            }
        }
    }

    private void dSu() {
    }

    public DJIError dSv() {
    }

    private void dSw() {
    }

    private void dSx() {
    }

    public void destroy() {
    }

    public void onEvent3BackgroundThread(EncodeMode lB2VideoController$EncodeMode0) {
    }

    public void setup() {
        DJIEventBusUtil.register(this);
        this.lNW = -1;
        this.lNX = -1;
        this.lNO.lOb = VideoDataChannel.UNKNOWN;
        this.retryTimes = 0;
        this.dSw();
    }

    public void vL(boolean z) {
    }
}

