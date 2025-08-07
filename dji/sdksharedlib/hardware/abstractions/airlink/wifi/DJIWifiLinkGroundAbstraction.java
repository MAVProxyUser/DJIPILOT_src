package dji.sdksharedlib.hardware.abstractions.airlink.wifi;

import dji.common.airlink.WiFiFrequencyBand;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataWifiGetPassword;
import dji.midware.data.model.P3.DataWifiGetSSID;
import dji.midware.data.model.P3.DataWifiGetWifiFrequency;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class DJIWifiLinkGroundAbstraction extends DJIWifiLinkAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction
    public void Illllllllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction.7 implements DJIDataCallBack {
            final DJIWifiLinkGroundAbstraction lPB;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction.7(DJIWifiLinkGroundAbstraction dJIWifiLinkGroundAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction.6 implements DJIDataCallBack {
            final DJIWifiLinkGroundAbstraction lPB;
            final DataWifiGetPassword lPE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction.6(DJIWifiLinkGroundAbstraction dJIWifiLinkGroundAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataWifiGetPassword dataWifiGetPassword0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                String s = this.lPE.getPassword();
                CallbackUtils.onSuccess(this.val$callback, s);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction
    public void Kkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction.4 implements DJIDataCallBack {
            final DJIWifiLinkGroundAbstraction lPB;
            final DataWifiGetSSID lPD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction.4(DJIWifiLinkGroundAbstraction dJIWifiLinkGroundAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataWifiGetSSID dataWifiGetSSID0) {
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

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction.2 implements DJIDataCallBack {
            final DJIWifiLinkGroundAbstraction lPB;
            final DataWifiGetWifiFrequency lPC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction.2(DJIWifiLinkGroundAbstraction dJIWifiLinkGroundAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataWifiGetWifiFrequency dataWifiGetWifiFrequency0) {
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
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction.5 implements DJIDataCallBack {
            final DJIWifiLinkGroundAbstraction lPB;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction.5(DJIWifiLinkGroundAbstraction dJIWifiLinkGroundAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction.3 implements DJIDataCallBack {
            final DJIWifiLinkGroundAbstraction lPB;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction.3(DJIWifiLinkGroundAbstraction dJIWifiLinkGroundAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WiFiFrequencyBand wiFiFrequencyBand0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction.1 implements DJIDataCallBack {
            final DJIWifiLinkGroundAbstraction lPB;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.wifi.DJIWifiLinkGroundAbstraction.1(DJIWifiLinkGroundAbstraction dJIWifiLinkGroundAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }
}

