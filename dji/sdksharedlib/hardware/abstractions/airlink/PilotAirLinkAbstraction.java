package dji.sdksharedlib.hardware.abstractions.airlink;

import dji.internal.PilotLinkHighPowerHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction;
import dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class PilotAirLinkAbstraction extends DJIAirLinkAbstraction {
    private PilotLinkHighPowerHelper lNN;

    public PilotAirLinkAbstraction(DJIAirLinkAbstraction dJIAirLinkAbstraction0) {
        DJIWifiLinkAbstraction dJIWifiLinkAbstraction0 = dJIAirLinkAbstraction0.lNI;
        DJIOcuSyncLinkAbstraction dJIOcuSyncLinkAbstraction0 = dJIAirLinkAbstraction0.lNJ == null ? dJIAirLinkAbstraction0.lNK : dJIAirLinkAbstraction0.lNJ;
        this(dJIWifiLinkAbstraction0, dJIOcuSyncLinkAbstraction0);
    }

    public PilotAirLinkAbstraction(DJIWifiLinkAbstraction dJIWifiLinkAbstraction0, DJISubComponentHWAbstraction dJISubComponentHWAbstraction0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.DJIAirLinkAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        this.lNN = PilotLinkHighPowerHelper.getInstance();
        this.lNN.onCreate();
        if(this.lNK != null && (this.lNN.cVu())) {
            this.lNN.cVs();
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.DJIAirLinkAbstraction
    public void destroy() {
    }
}

