package dji.internal.airlink;

import dji.common.airlink.WiFiMagneticInterferenceLevel;
import dji.common.airlink.WifiDataRate;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.sdk.airlink.WiFiLink.ChannelInterferenceCallback;
import dji.sdk.airlink.WiFiLink.MagneticInterferenceCallback;
import dji.sdk.airlink.WiFiLink;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class WiFiLinkFoldingDrone extends WiFiLink {
    private DJIParamAccessListener listener;

    private static WiFiMagneticInterferenceLevel Gg(int v) {
        if(v > 100) {
            return WiFiMagneticInterferenceLevel.UNKNOWN;
        }
        if(v < 33) {
            return WiFiMagneticInterferenceLevel.HIGH;
        }
        return v >= 66 ? WiFiMagneticInterferenceLevel.LOW : WiFiMagneticInterferenceLevel.MEDIUM;
    }

    static WiFiMagneticInterferenceLevel Gh(int v) {
    }

    static MagneticInterferenceCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WiFiLinkFoldingDrone wiFiLinkFoldingDrone0) {
    }

    static MagneticInterferenceCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WiFiLinkFoldingDrone wiFiLinkFoldingDrone0) {
    }

    static ChannelInterferenceCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WiFiLinkFoldingDrone wiFiLinkFoldingDrone0) {
    }

    static ChannelInterferenceCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WiFiLinkFoldingDrone wiFiLinkFoldingDrone0) {
    }

    @Override  // dji.sdk.airlink.WiFiLink
    public void getAvailableChannelNumbers(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.airlink.WiFiLinkFoldingDrone.5 implements DJIGetCallback {
            final WiFiLinkFoldingDrone jml;
            final CompletionCallbackWith val$callback;

            dji.internal.airlink.WiFiLinkFoldingDrone.5(WiFiLinkFoldingDrone wiFiLinkFoldingDrone0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.airlink.WiFiLink
    public void getChannelNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(KeyHelper.getWiFiAirLinkKey("ChannelNumber"), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final WiFiLinkFoldingDrone jml;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    @Override  // dji.sdk.airlink.WiFiLink
    public void getDataRate(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.airlink.WiFiLinkFoldingDrone.7 implements DJIGetCallback {
            final WiFiLinkFoldingDrone jml;
            final CompletionCallbackWith val$callback;

            dji.internal.airlink.WiFiLinkFoldingDrone.7(WiFiLinkFoldingDrone wiFiLinkFoldingDrone0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((WifiDataRate)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    @Override  // dji.sdk.airlink.WiFiLink
    public void setChannelInterferenceCallback(ChannelInterferenceCallback wiFiLink$ChannelInterferenceCallback0) {

        class dji.internal.airlink.WiFiLinkFoldingDrone.1 implements DJIParamAccessListener {
            final WiFiLinkFoldingDrone jml;

            dji.internal.airlink.WiFiLinkFoldingDrone.1(WiFiLinkFoldingDrone wiFiLinkFoldingDrone0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    @Override  // dji.sdk.airlink.WiFiLink
    public void setChannelNumber(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.airlink.WiFiLinkFoldingDrone.3 implements DJISetCallback {
            final WiFiLinkFoldingDrone jml;
            final CompletionCallback val$callback;

            dji.internal.airlink.WiFiLinkFoldingDrone.3(WiFiLinkFoldingDrone wiFiLinkFoldingDrone0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.airlink.WiFiLink
    public void setDataRate(WifiDataRate wifiDataRate0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.airlink.WiFiLinkFoldingDrone.6 implements DJISetCallback {
            final WiFiLinkFoldingDrone jml;
            final CompletionCallback val$callback;

            dji.internal.airlink.WiFiLinkFoldingDrone.6(WiFiLinkFoldingDrone wiFiLinkFoldingDrone0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.airlink.WiFiLink
    public void setMagneticInterferenceCallback(MagneticInterferenceCallback wiFiLink$MagneticInterferenceCallback0) {

        class dji.internal.airlink.WiFiLinkFoldingDrone.2 implements DJIParamAccessListener {
            final WiFiLinkFoldingDrone jml;

            dji.internal.airlink.WiFiLinkFoldingDrone.2(WiFiLinkFoldingDrone wiFiLinkFoldingDrone0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }
}

