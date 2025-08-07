package dji.sdksharedlib.hardware.abstractions.airlink.wifi;

import dji.common.airlink.WiFiFrequencyBand;
import dji.common.error.DJIError;
import dji.common.util.AirLinkUtils;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataWifiSetSSID;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class DJIWifiLinkSkyAbstraction extends DJIWifiLinkAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction
    public void Illllllllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkSkyAbstraction.5 implements DJIDataCallBack {
            final DJIWifiLinkSkyAbstraction lPF;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkSkyAbstraction.5(DJIWifiLinkSkyAbstraction dJIWifiLinkSkyAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction
    public void Kkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkSkyAbstraction.4 implements DJIDataCallBack {
            final DJIWifiLinkSkyAbstraction lPF;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkSkyAbstraction.4(DJIWifiLinkSkyAbstraction dJIWifiLinkSkyAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction
    public void Kkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkSkyAbstraction.2 implements DJIDataCallBack {
            final DJIWifiLinkSkyAbstraction lPF;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkSkyAbstraction.2(DJIWifiLinkSkyAbstraction dJIWifiLinkSkyAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction
    public void Kkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkSkyAbstraction.3 implements DJIDataCallBack {
            final DJIWifiLinkSkyAbstraction lPF;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkSkyAbstraction.3(DJIWifiLinkSkyAbstraction dJIWifiLinkSkyAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(AirLinkUtils.verifySSID(s)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        DataWifiSetSSID.getInstance().Oooooooo(s.getBytes()).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIWifiLinkSkyAbstraction lPF;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WiFiFrequencyBand wiFiFrequencyBand0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }
}

