package dji.sdksharedlib.hardware.abstractions.remotecontroller;

import dji.common.remotecontroller.HardwareState.RightDial;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataOsdGetSdrUplinkBandwidth;
import dji.midware.data.model.P3.DataOsdSetSdrAssitantRead;
import dji.midware.data.model.P3.DataRcGetPushParams;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import dji.sdksharedlib.util.abstractions.DJIRCAbstractionUtil;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIRCWM240Abstraction extends DJIRCFoldingDroneAbstraction {
    private DJIParamAccessListener listener;
    private static final String meh;
    private static final String mei;
    private boolean mej;
    private boolean mek;
    private String serialNumber;

    private String Bi(String s) {
    }

    public void IIl(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void O0000000000(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCWM240Abstraction dJIRCWM240Abstraction0, String s) {
        return dJIRCWM240Abstraction0.AY(s);
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCWM240Abstraction dJIRCWM240Abstraction0, String s) {
        return dJIRCWM240Abstraction0.AY(s);
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCWM240Abstraction dJIRCWM240Abstraction0, String s) {
        return dJIRCWM240Abstraction0.Bi(s);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCWM240Abstraction dJIRCWM240Abstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCWM240Abstraction dJIRCWM240Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCWM240Abstraction dJIRCWM240Abstraction0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCWM240Abstraction dJIRCWM240Abstraction0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCWM240Abstraction dJIRCWM240Abstraction0, boolean z) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCWM240Abstraction dJIRCWM240Abstraction0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCWM240Abstraction dJIRCWM240Abstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCWM240Abstraction dJIRCWM240Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
        dJIRCWM240Abstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, dJISDKCacheKey0);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCWM240Abstraction dJIRCWM240Abstraction0, boolean z) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    protected RightDial Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataRcGetPushParams dataRcGetPushParams0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCFoldingDroneAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        this.serialNumber = (String)CacheHelper.AT("SerialNumber");
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.listener, new DJISDKCacheKey[]{KeyHelper.getRemoteControllerKey("SerialNumber")});
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCFoldingDroneAbstraction
    protected String dVD() {
    }

    protected boolean dVR() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCFoldingDroneAbstraction
    public void destroy() {
    }

    public void eB(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected void eD(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCWM240Abstraction.3 implements DJIDataCallBack {
            final DJIRCWM240Abstraction mel;
            final DataOsdSetSdrAssitantRead men;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCWM240Abstraction.3(DJIRCWM240Abstraction dJIRCWM240Abstraction0, DataOsdSetSdrAssitantRead dataOsdSetSdrAssitantRead0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected void eE(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataOsdGetSdrUplinkBandwidth dataOsdGetSdrUplinkBandwidth0 = new DataOsdGetSdrUplinkBandwidth();
        dataOsdGetSdrUplinkBandwidth0.start(new DJIDataCallBack(dataOsdGetSdrUplinkBandwidth0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCWM240Abstraction mel;
            final DataOsdGetSdrUplinkBandwidth meo;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    private void hl(String s) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCWM240Abstraction.2 implements Runnable {
            final DJIRCWM240Abstraction mel;
            final String mem;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCWM240Abstraction.2(String s) {
                DJIRCWM240Abstraction.this = dJIRCWM240Abstraction0;
                this.mem = s;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataRcGetPushParams dataRcGetPushParams0) {
        super.onEvent3BackgroundThread(dataRcGetPushParams0);
        if(!this.dVR()) {
            return;
        }
        if((this.mej) && (dataRcGetPushParams0.getShutterStatus())) {
            DJIRCAbstractionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataRcGetPushParams0, this.index, null);
        }
        if((this.mek) && (dataRcGetPushParams0.getRecordStatus())) {
            DJIRCAbstractionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataRcGetPushParams0, this.index, null);
        }
    }

    class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCWM240Abstraction.1 implements DJIParamAccessListener {
        final DJIRCWM240Abstraction mel;

        dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCWM240Abstraction.1(DJIRCWM240Abstraction dJIRCWM240Abstraction0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            if((CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheKey0, dJISDKCacheParamValue1)) && ("SerialNumber".equals(dJISDKCacheKey0.dXy()))) {
                DJIRCWM240Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mel, ((String)dJISDKCacheParamValue1.getData()));
                DJIRCWM240Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mel, DJIRCWM240Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mel));
            }
        }
    }

}

