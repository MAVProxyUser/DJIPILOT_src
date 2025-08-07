package dji.sdksharedlib.hardware.abstractions.airlink.wifi;

import dji.common.airlink.WiFiFrequencyBand;
import dji.common.airlink.WiFiSelectionMode;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataOsdGetPushSignalQuality;
import dji.midware.data.model.P3.DataRcGetWifiFreqInfo;
import dji.midware.data.model.P3.DataWifiGetPushElecSignal;
import dji.midware.data.model.P3.DataWifiGetPushSignal;
import dji.midware.data.model.P3.DataWifiGetSelectionMode;
import dji.midware.data.model.P3.DataWifiSetSelectionMode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.airlink.WifiLinkKeys;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public abstract class DJIWifiLinkAbstraction extends DJISubComponentHWAbstraction {
    private static final String TAG;

    public abstract void Illllllllllllllllllllllllll(InnerCallback arg1);

    public void Illlllllllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction.4 implements DJIDataCallBack {
            final DJIWifiLinkAbstraction lPt;
            final DataWifiGetSelectionMode lPu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction.4(DJIWifiLinkAbstraction dJIWifiLinkAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataWifiGetSelectionMode dataWifiGetSelectionMode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                WiFiSelectionMode wiFiSelectionMode0 = this.lPu.getSelectionMode() == 0 ? WiFiSelectionMode.AUTO : WiFiSelectionMode.CUSTOM;
                CallbackUtils.onSuccess(this.val$callback, wiFiSelectionMode0);
            }
        }

    }

    public void Illllllllllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction.2 implements DJIDataCallBack {
            final DJIWifiLinkAbstraction lPt;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction.2(DJIWifiLinkAbstraction dJIWifiLinkAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(DataRcGetWifiFreqInfo.getSkyCcInstance().getCountryCode());
                }
            }
        }

    }

    public void Kk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction.1 implements DJIDataCallBack {
            final DJIWifiLinkAbstraction lPt;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction.1(DJIWifiLinkAbstraction dJIWifiLinkAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public abstract void Kkk(InnerCallback arg1);

    @Getter("SSID")
    public abstract void Kkkk(InnerCallback arg1);

    public abstract void Kkkkkkkkk(InnerCallback arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, InnerCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, InnerCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WiFiFrequencyBand arg1, InnerCallback arg2);

    @Setter("SelectionMode")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WiFiSelectionMode wiFiSelectionMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataWifiSetSelectionMode().Qm((wiFiSelectionMode0 == WiFiSelectionMode.AUTO ? 0 : 1)).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIWifiLinkAbstraction lPt;
            final InnerCallback val$callback;

            {
                DJIWifiLinkAbstraction.this = dJIWifiLinkAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, s1, v1, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        DJIEventBusUtil.register(this);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
        Class class0 = this.getClass();
        this.Wwwwwwwwwwwwwwwwwwwwww(WifiLinkKeys.class, class0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
        DJIEventBusUtil.fj(this);
        super.destroy();
    }

    public void onEvent3BackgroundThread(DataOsdGetPushSignalQuality dataOsdGetPushSignalQuality0) {
    }

    public void onEvent3BackgroundThread(DataWifiGetPushElecSignal dataWifiGetPushElecSignal0) {
    }

    public void onEvent3BackgroundThread(DataWifiGetPushSignal dataWifiGetPushSignal0) {
    }
}

