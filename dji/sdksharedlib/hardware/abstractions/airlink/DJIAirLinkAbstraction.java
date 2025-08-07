package dji.sdksharedlib.hardware.abstractions.airlink;

import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlycEIDSwitch;
import dji.midware.data.model.P3.DataOsdSdrUpBandwidth;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction;
import dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction;
import dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction;
import dji.sdksharedlib.keycatalog.airlink.AirLinkKeys;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJIAirLinkAbstraction extends DJISDKCacheHWAbstraction {
    private static final String TAG;
    protected DJIWifiLinkAbstraction lNI;
    protected LightbridgeAbstraction lNJ;
    protected DJIOcuSyncLinkAbstraction lNK;

    public DJIAirLinkAbstraction(DJIWifiLinkAbstraction dJIWifiLinkAbstraction0, DJISubComponentHWAbstraction dJISubComponentHWAbstraction0) {
    }

    public void Kkkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.DJIAirLinkAbstraction.3 implements DJIDataCallBack {
            final DJIAirLinkAbstraction lNL;
            final DataFlycEIDSwitch lNM;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.DJIAirLinkAbstraction.3(DataFlycEIDSwitch dataFlycEIDSwitch0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIAirLinkAbstraction.this = dJIAirLinkAbstraction0;
                this.lNM = dataFlycEIDSwitch0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                boolean z = this.lNM.duc();
                CallbackUtils.onSuccess(this.val$callback, Boolean.valueOf(z));
            }
        }

    }

    public void Kkkkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.DJIAirLinkAbstraction.2 implements DJIDataCallBack {
            final DJIAirLinkAbstraction lNL;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.DJIAirLinkAbstraction.2(DJIAirLinkAbstraction dJIAirLinkAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.DJIAirLinkAbstraction.1 implements DJIDataCallBack {
            final String bNF;
            final DJIAirLinkAbstraction lNL;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.DJIAirLinkAbstraction.1(DJIAirLinkAbstraction dJIAirLinkAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheStoreLayer dJISDKCacheStoreLayer0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
        Class class0 = this.getClass();
        this.Wwwwwwwwwwwwwwwwwwwwww(AirLinkKeys.class, class0);
        DJIEventBusUtil.register(this);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
        super.dej();
        DJIWifiLinkAbstraction dJIWifiLinkAbstraction0 = this.lNI;
        if(dJIWifiLinkAbstraction0 != null) {
            dJIWifiLinkAbstraction0.dej();
        }
        LightbridgeAbstraction lightbridgeAbstraction0 = this.lNJ;
        if(lightbridgeAbstraction0 != null) {
            lightbridgeAbstraction0.dej();
        }
        DJIOcuSyncLinkAbstraction dJIOcuSyncLinkAbstraction0 = this.lNK;
        if(dJIOcuSyncLinkAbstraction0 != null) {
            dJIOcuSyncLinkAbstraction0.dej();
        }
        if(DataOsdSdrUpBandwidth.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataOsdSdrUpBandwidth.getInstance());
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataOsdSdrUpBandwidth dataOsdSdrUpBandwidth0) {
    }
}

