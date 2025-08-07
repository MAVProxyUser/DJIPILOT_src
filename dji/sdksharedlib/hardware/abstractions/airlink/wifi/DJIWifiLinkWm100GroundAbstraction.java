package dji.sdksharedlib.hardware.abstractions.airlink.wifi;

import dji.common.airlink.WiFiFrequencyBand;
import dji.common.error.DJIAirLinkError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataWifiSetWifiFreq5GMode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class DJIWifiLinkWm100GroundAbstraction extends DJIWifiLinkFoldingDroneAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction
    public void Kkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkWm100GroundAbstraction.2 implements DJIGetCallback {
            final DJIWifiLinkWm100GroundAbstraction lPG;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkWm100GroundAbstraction.2(DJIWifiLinkWm100GroundAbstraction dJIWifiLinkWm100GroundAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction
    public void Kkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkWm100GroundAbstraction.3 implements DJIDataCallBack {
            final DJIWifiLinkWm100GroundAbstraction lPG;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkWm100GroundAbstraction.3(DJIWifiLinkWm100GroundAbstraction dJIWifiLinkWm100GroundAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkFoldingDroneAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WiFiFrequencyBand wiFiFrequencyBand0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(wiFiFrequencyBand0 != null && !wiFiFrequencyBand0.equals(WiFiFrequencyBand.UNKNOWN)) {
            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkWm100GroundAbstraction.1 dJIWifiLinkWm100GroundAbstraction$10 = new InnerCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJIWifiLinkWm100GroundAbstraction lPG;
                final InnerCallback val$callback;

                @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
                public void onFails(DJIError dJIError0) {
                    InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                    if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                        dJISDKCacheHWAbstraction$InnerCallback0.onFails(dJIError0);
                    }
                }

                @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
                public void onSuccess(Object object0) {
                }
            };
            new DataWifiSetWifiFreq5GMode().Qo(wiFiFrequencyBand0.value()).start(CallbackUtils.getSetterDJIDataCallback(dJIWifiLinkWm100GroundAbstraction$10));
            return;
        }
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIAirLinkError.COMMON_PARAM_ILLEGAL);
        }
    }
}

