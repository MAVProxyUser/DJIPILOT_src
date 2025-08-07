package dji.sdk.airlink;

import dji.common.airlink.ChannelInterference;
import dji.common.airlink.ChannelSelectionMode;
import dji.common.airlink.LightbridgeAntennaRSSI;
import dji.common.airlink.LightbridgeDataRate;
import dji.common.airlink.LightbridgeFrequencyBand;
import dji.common.airlink.LightbridgeTransmissionMode;
import dji.common.airlink.SignalQualityCallback;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.midware.data.model.P3.DataOsdGetPushSweepFrequency;
import dji.sdk.base.BaseComponent;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class LightbridgeLink extends BaseComponent implements DJIParamAccessListener {
    public interface AntennaRSSICallback {
        void onUpdate(LightbridgeAntennaRSSI arg1);
    }

    public interface ChannelInterferenceCallback {
        void onResult(ChannelInterference[] arg1);
    }

    private static final String TAG;
    private LightbridgeFrequencyBand lCA;
    private Integer[] lCB;
    private AntennaRSSICallback lCC;
    private DJIParamAccessListener lCD;
    private AntennaRSSICallback lCE;
    private DJIParamAccessListener lCF;
    private static final int lCr;
    private static final int lCs;
    private static final int lCt;
    private static final int lCu;
    private SignalQualityCallback lCv;
    private DJIParamAccessListener lCw;
    private SignalQualityCallback lCx;
    private DJIParamAccessListener lCy;
    private ChannelInterferenceCallback lCz;

    static SignalQualityCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeLink lightbridgeLink0) {
    }

    static AntennaRSSICallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeLink lightbridgeLink0) {
        return lightbridgeLink0.lCE;
    }

    static AntennaRSSICallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeLink lightbridgeLink0) {
    }

    static Integer[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeLink lightbridgeLink0, Integer[] arr_integer) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
    }

    public void getBandwidthAllocationForHDMIVideoInputPort(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.airlink.LightbridgeLink.17 implements DJIGetCallback {
            final LightbridgeLink lCG;
            final CompletionCallbackWith val$callback;

            dji.sdk.airlink.LightbridgeLink.17(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                LightbridgeLink.this = lightbridgeLink0;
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

    public void getBandwidthAllocationForLBVideoInputPort(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getBandwidthAllocationForLeftCamera(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getBandwidthAllocationForMainCamera(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getChannelNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(new Builder().Bt("AirLink").Bu("LightbridgeLink").Bv("Channel").dXB(), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final LightbridgeLink lCG;
            final CompletionCallbackWith val$callback;

            {
                LightbridgeLink.this = lightbridgeLink0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    public void getChannelRange(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.airlink.LightbridgeLink.20 implements DJIGetCallback {
            final LightbridgeLink lCG;
            final CompletionCallbackWith val$callback;

            dji.sdk.airlink.LightbridgeLink.20(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                LightbridgeLink.this = lightbridgeLink0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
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

    public void getChannelSelectionMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.airlink.LightbridgeLink.6 implements DJIGetCallback {
            final LightbridgeLink lCG;
            final CompletionCallbackWith val$callback;

            dji.sdk.airlink.LightbridgeLink.6(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                LightbridgeLink.this = lightbridgeLink0;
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

    public void getDataRate(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(new Builder().Bt("AirLink").Bu("LightbridgeLink").Bv("DataRate").dXB(), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final LightbridgeLink lCG;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    public void getEXTVideoInputPortEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(new Builder().Bt("AirLink").Bu("LightbridgeLink").Bv("isEXTVideoInputPortEnabled").dXB(), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final LightbridgeLink lCG;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    public void getFrequencyBand(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSupportedFrequencyBands(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.airlink.LightbridgeLink.19 implements DJIGetCallback {
            final LightbridgeLink lCG;
            final CompletionCallbackWith val$callback;

            dji.sdk.airlink.LightbridgeLink.19(LightbridgeLink lightbridgeLink0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public void getTransmissionMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(new Builder().Bt("AirLink").Bu("LightbridgeLink").Bv("TransmissionMode").dXB(), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final LightbridgeLink lCG;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    public boolean isDualEncodeModeSupported() {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushSweepFrequency dataOsdGetPushSweepFrequency0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void setAircraftAntennaRSSICallback(AntennaRSSICallback lightbridgeLink$AntennaRSSICallback0) {

        class dji.sdk.airlink.LightbridgeLink.1 implements DJIParamAccessListener {
            final LightbridgeLink lCG;

            dji.sdk.airlink.LightbridgeLink.1() {
                LightbridgeLink.this = lightbridgeLink0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    public void setBandwidthAllocationForHDMIVideoInputPort(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().setValue(new Builder().Bt("AirLink").Bu("LightbridgeLink").Bv("BandwidthAllocationForHDMIVideoInputPort").dXB(), Float.valueOf(f), new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final LightbridgeLink lCG;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    public void setBandwidthAllocationForLBVideoInputPort(float f, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.airlink.LightbridgeLink.13 implements DJISetCallback {
            final LightbridgeLink lCG;
            final CompletionCallback val$callback;

            dji.sdk.airlink.LightbridgeLink.13(LightbridgeLink lightbridgeLink0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CompletionCallback commonCallbacks$CompletionCallback0 = this.val$callback;
                if(commonCallbacks$CompletionCallback0 != null) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, dJIError0);
                }
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public void setBandwidthAllocationForLeftCamera(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setBandwidthAllocationForMainCamera(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setChannelInterferenceCallback(ChannelInterferenceCallback lightbridgeLink$ChannelInterferenceCallback0) {
    }

    public void setChannelNumber(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.airlink.LightbridgeLink.7 implements DJISetCallback {
            final LightbridgeLink lCG;
            final CompletionCallback val$callback;

            dji.sdk.airlink.LightbridgeLink.7(LightbridgeLink lightbridgeLink0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public void setChannelSelectionMode(ChannelSelectionMode channelSelectionMode0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.airlink.LightbridgeLink.5 implements DJISetCallback {
            final LightbridgeLink lCG;
            final CompletionCallback val$callback;

            dji.sdk.airlink.LightbridgeLink.5(LightbridgeLink lightbridgeLink0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public void setDataRate(LightbridgeDataRate lightbridgeDataRate0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.airlink.LightbridgeLink.9 implements DJISetCallback {
            final LightbridgeLink lCG;
            final CompletionCallback val$callback;

            dji.sdk.airlink.LightbridgeLink.9(LightbridgeLink lightbridgeLink0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    void setDownlinkSignalQualityCallback(SignalQualityCallback signalQualityCallback0) {

        class dji.sdk.airlink.LightbridgeLink.4 implements DJIParamAccessListener {
            final LightbridgeLink lCG;

            dji.sdk.airlink.LightbridgeLink.4(LightbridgeLink lightbridgeLink0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                if(this.lCG.lCx != null && dJISDKCacheParamValue1 != null && dJISDKCacheParamValue1.getData() != null) {
                    this.lCG.lCx.onUpdate(CacheHelper.toInt(dJISDKCacheParamValue1.getData()));
                }
            }
        }

    }

    public void setEXTVideoInputPortEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.airlink.LightbridgeLink.14 implements DJISetCallback {
            final LightbridgeLink lCG;
            final CompletionCallback val$callback;

            dji.sdk.airlink.LightbridgeLink.14(LightbridgeLink lightbridgeLink0, CompletionCallback commonCallbacks$CompletionCallback0) {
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

    public void setFrequencyBand(LightbridgeFrequencyBand lightbridgeFrequencyBand0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.airlink.LightbridgeLink.18 implements DJISetCallback {
            final LightbridgeLink lCG;
            final CompletionCallback val$callback;

            dji.sdk.airlink.LightbridgeLink.18(CompletionCallback commonCallbacks$CompletionCallback0) {
                LightbridgeLink.this = lightbridgeLink0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public void setRemoteControllerAntennaRSSICallback(AntennaRSSICallback lightbridgeLink$AntennaRSSICallback0) {

        class dji.sdk.airlink.LightbridgeLink.2 implements DJIParamAccessListener {
            final LightbridgeLink lCG;

            dji.sdk.airlink.LightbridgeLink.2(LightbridgeLink lightbridgeLink0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    public void setTransmissionMode(LightbridgeTransmissionMode lightbridgeTransmissionMode0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.airlink.LightbridgeLink.11 implements DJISetCallback {
            final LightbridgeLink lCG;
            final CompletionCallback val$callback;

            dji.sdk.airlink.LightbridgeLink.11(LightbridgeLink lightbridgeLink0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    void setUplinkSignalQualityCallback(SignalQualityCallback signalQualityCallback0) {

        class dji.sdk.airlink.LightbridgeLink.3 implements DJIParamAccessListener {
            final LightbridgeLink lCG;

            dji.sdk.airlink.LightbridgeLink.3(LightbridgeLink lightbridgeLink0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }
}

