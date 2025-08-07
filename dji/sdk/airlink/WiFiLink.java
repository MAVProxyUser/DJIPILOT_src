package dji.sdk.airlink;

import dji.common.airlink.SignalQualityCallback;
import dji.common.airlink.WiFiFrequencyBand;
import dji.common.airlink.WiFiMagneticInterferenceLevel;
import dji.common.airlink.WiFiSelectionMode;
import dji.common.airlink.WifiChannelInterference;
import dji.common.airlink.WifiDataRate;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.midware.data.model.P3.DataWifiGetPushElecSignal;
import dji.midware.data.model.P3.DataWifiGetPushSignal;
import dji.sdk.base.BaseComponent;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class WiFiLink extends BaseComponent {
    public interface ChannelInterferenceCallback {
        void onUpdate(WifiChannelInterference[] arg1);
    }

    public interface MagneticInterferenceCallback {
        void onResult(WiFiMagneticInterferenceLevel arg1);
    }

    public ChannelInterferenceCallback channelInterferenceCallback;
    private SignalQualityCallback lCH;
    private DJIParamAccessListener lCZ;
    private SignalQualityCallback lDa;
    private DJIParamAccessListener lDb;
    public MagneticInterferenceCallback magneticInterferenceCallback;
    protected DJIParamAccessListener rssiListener;

    static SignalQualityCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WiFiLink wiFiLink0) {
    }

    static SignalQualityCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WiFiLink wiFiLink0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
    }

    public void getAvailableChannelNumbers(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        if(commonCallbacks$CompletionCallbackWith0 != null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
        }
    }

    public void getChannelNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getDataRate(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        if(commonCallbacks$CompletionCallbackWith0 != null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
        }
    }

    public void getFrequencyBand(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.airlink.WiFiLink.4 implements DJIGetCallback {
            final WiFiLink lDc;
            final CompletionCallbackWith val$callback;

            dji.sdk.airlink.WiFiLink.4(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                WiFiLink.this = wiFiLink0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public void getPassword(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.airlink.WiFiLink.10 implements DJIGetCallback {
            final WiFiLink lDc;
            final CompletionCallbackWith val$callback;

            dji.sdk.airlink.WiFiLink.10(WiFiLink wiFiLink0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public void getSSID(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.airlink.WiFiLink.6 implements DJIGetCallback {
            final WiFiLink lDc;
            final CompletionCallbackWith val$callback;

            dji.sdk.airlink.WiFiLink.6(WiFiLink wiFiLink0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public void getSelectionMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.airlink.WiFiLink.8 implements DJIGetCallback {
            final WiFiLink lDc;
            final CompletionCallbackWith val$callback;

            dji.sdk.airlink.WiFiLink.8(WiFiLink wiFiLink0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public void onEvent3BackgroundThread(DataWifiGetPushElecSignal dataWifiGetPushElecSignal0) {
    }

    public void reboot(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.airlink.WiFiLink.11 implements DJIActionCallback {
            final WiFiLink lDc;
            final CompletionCallback val$callback;

            dji.sdk.airlink.WiFiLink.11(CompletionCallback commonCallbacks$CompletionCallback0) {
                WiFiLink.this = wiFiLink0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void setChannelInterferenceCallback(ChannelInterferenceCallback wiFiLink$ChannelInterferenceCallback0) {
    }

    public void setChannelNumber(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setDataRate(WifiDataRate wifiDataRate0, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(commonCallbacks$CompletionCallback0 != null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
        }
    }

    public void setDownlinkSignalQualityCallback(SignalQualityCallback signalQualityCallback0) {
        synchronized(this) {
            this.lCH = signalQualityCallback0;
            if(signalQualityCallback0 != null) {
                if(DataWifiGetPushSignal.getInstance().isGetted()) {
                    this.lCH.onUpdate(DataWifiGetPushSignal.getInstance().getSignal());
                }
                if(this.lCZ == null) {
                    this.lCZ = new DJIParamAccessListener() {
                        final WiFiLink lDc;

                        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
                        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                        }
                    };
                }
                DJISDKCache.getInstance().startListeningForUpdates(KeyHelper.getWiFiAirLinkKey("DownlinkSignalQuality"), this.lCZ, false);
                return;
            }
            goto label_10;
        }
        return;
        try {
        label_10:
            DJISDKCache.getInstance().stopListening(this.lCZ);
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    public void setFrequencyBand(WiFiFrequencyBand wiFiFrequencyBand0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.airlink.WiFiLink.3 implements DJISetCallback {
            final WiFiLink lDc;
            final CompletionCallback val$callback;

            dji.sdk.airlink.WiFiLink.3(CompletionCallback commonCallbacks$CompletionCallback0) {
                WiFiLink.this = wiFiLink0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                CompletionCallback commonCallbacks$CompletionCallback0 = this.val$callback;
                if(commonCallbacks$CompletionCallback0 != null) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, null);
                }
            }
        }

    }

    public void setMagneticInterferenceCallback(MagneticInterferenceCallback wiFiLink$MagneticInterferenceCallback0) {
    }

    public void setPassword(String s, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.airlink.WiFiLink.9 implements DJISetCallback {
            final WiFiLink lDc;
            final CompletionCallback val$callback;

            dji.sdk.airlink.WiFiLink.9(WiFiLink wiFiLink0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public void setSSID(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().setValue(new Builder().Bt("AirLink").Bu("WifiLink").Bv("SSID").dXB(), s, new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final WiFiLink lDc;
            final CompletionCallback val$callback;

            {
                WiFiLink.this = wiFiLink0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    public void setSelectionMode(WiFiSelectionMode wiFiSelectionMode0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.airlink.WiFiLink.7 implements DJISetCallback {
            final WiFiLink lDc;
            final CompletionCallback val$callback;

            dji.sdk.airlink.WiFiLink.7(WiFiLink wiFiLink0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public void setUplinkSignalQualityCallback(SignalQualityCallback signalQualityCallback0) {

        class dji.sdk.airlink.WiFiLink.1 implements DJIParamAccessListener {
            final WiFiLink lDc;

            dji.sdk.airlink.WiFiLink.1(WiFiLink wiFiLink0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }
}

