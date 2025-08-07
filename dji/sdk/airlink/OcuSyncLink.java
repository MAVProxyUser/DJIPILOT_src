package dji.sdk.airlink;

import dji.common.airlink.ChannelSelectionMode;
import dji.common.airlink.FrequencyInterference;
import dji.common.airlink.OcuSyncBandwidth;
import dji.common.airlink.OcuSyncFrequencyBand;
import dji.common.airlink.OcuSyncMagneticInterferenceLevel.Callback;
import dji.common.airlink.OcuSyncWarningMessage;
import dji.common.airlink.PhysicalSource;
import dji.common.airlink.SignalQualityCallback;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.sdk.base.BaseComponent;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

public class OcuSyncLink extends BaseComponent implements DJIParamAccessListener {
    public interface ChannelInterferenceCallback {
        void onUpdate(FrequencyInterference[] arg1);
    }

    public interface VideoDataRateCallback {
        void onUpdate(float arg1);
    }

    public interface WarningMessagesCallback {
        void onReceive(OcuSyncWarningMessage[] arg1);
    }

    private static final String TAG;
    private SignalQualityCallback lCH;
    private DJIParamAccessListener lCI;
    private SignalQualityCallback lCJ;
    private DJIParamAccessListener lCK;
    private Callback lCL;
    private DJIParamAccessListener lCM;
    private ChannelInterferenceCallback lCN;
    private DJIParamAccessListener lCO;
    private WarningMessagesCallback lCP;
    private DJIParamAccessListener lCQ;
    private VideoDataRateCallback lCR;
    private DJIParamAccessListener lCS;
    private CopyOnWriteArrayList lCT;
    private Runnable lCU;
    private static final OcuSyncWarningMessage[] lCV;
    private static final Set lCW;

    static {
    }

    private void SA(int v) {
    }

    static SignalQualityCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncLink ocuSyncLink0) {
    }

    static Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncLink ocuSyncLink0) {
    }

    static SignalQualityCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncLink ocuSyncLink0) {
    }

    static ChannelInterferenceCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncLink ocuSyncLink0) {
    }

    static WarningMessagesCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncLink ocuSyncLink0) {
    }

    static VideoDataRateCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncLink ocuSyncLink0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncLink ocuSyncLink0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncLink ocuSyncLink0, OcuSyncWarningMessage[] arr_ocuSyncWarningMessage, WarningMessagesCallback ocuSyncLink$WarningMessagesCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncWarningMessage[] arr_ocuSyncWarningMessage, WarningMessagesCallback ocuSyncLink$WarningMessagesCallback0) {
    }

    public void addBaseStationSignalQualityUpdatedCallback(BaseStationSignalQualityUpdatedCallback airLink$BaseStationSignalQualityUpdatedCallback0) {
    }

    public void assignSourceToPrimaryChannel(PhysicalSource physicalSource0, PhysicalSource physicalSource1, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void closeAllVideoSources(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
    }

    public void getBandwidthAllocationForPrimaryVideo(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getChannelBandwidth(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.airlink.OcuSyncLink.9 implements DJIGetCallback {
            final OcuSyncLink lCX;
            final CompletionCallbackWith val$callback;

            dji.sdk.airlink.OcuSyncLink.9(OcuSyncLink ocuSyncLink0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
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

    public void getChannelNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(KeyHelper.getOcuSyncLinkKey("FrequencyPointIndex"), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final OcuSyncLink lCX;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((Integer)dJISDKCacheParamValue0.getData()));
            }
        });
    }

    public void getChannelNumberValidRange(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getChannelSelectionMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.airlink.OcuSyncLink.13 implements DJIGetCallback {
            final OcuSyncLink lCX;
            final CompletionCallbackWith val$callback;

            dji.sdk.airlink.OcuSyncLink.13(OcuSyncLink ocuSyncLink0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public void getFrequencyBand(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.airlink.OcuSyncLink.15 implements DJIGetCallback {
            final OcuSyncLink lCX;
            final CompletionCallbackWith val$callback;

            dji.sdk.airlink.OcuSyncLink.15(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                OcuSyncLink.this = ocuSyncLink0;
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

    public void getSupportedFrequencyBands(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void removeBaseStationSignalQualityUpdatedCallback(BaseStationSignalQualityUpdatedCallback airLink$BaseStationSignalQualityUpdatedCallback0) {
    }

    public void setBandwidthAllocationForPrimaryVideo(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setChannelBandwidth(OcuSyncBandwidth ocuSyncBandwidth0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.airlink.OcuSyncLink.8 implements DJISetCallback {
            final OcuSyncLink lCX;
            final CompletionCallback val$callback;

            dji.sdk.airlink.OcuSyncLink.8(OcuSyncLink ocuSyncLink0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public void setChannelInterferenceCallback(ChannelInterferenceCallback ocuSyncLink$ChannelInterferenceCallback0) {

        class dji.sdk.airlink.OcuSyncLink.4 implements DJIParamAccessListener {
            final OcuSyncLink lCX;

            dji.sdk.airlink.OcuSyncLink.4(OcuSyncLink ocuSyncLink0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    public void setChannelNumber(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().setValue(KeyHelper.getOcuSyncLinkKey("FrequencyPointIndex"), Integer.valueOf(v), new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final OcuSyncLink lCX;
            final CompletionCallback val$callback;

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
        });
    }

    public void setChannelSelectionMode(ChannelSelectionMode channelSelectionMode0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.airlink.OcuSyncLink.12 implements DJISetCallback {
            final OcuSyncLink lCX;
            final CompletionCallback val$callback;

            dji.sdk.airlink.OcuSyncLink.12(OcuSyncLink ocuSyncLink0, CompletionCallback commonCallbacks$CompletionCallback0) {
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

    public void setDownlinkSignalQualityCallback(SignalQualityCallback signalQualityCallback0) {

        class dji.sdk.airlink.OcuSyncLink.7 implements DJIParamAccessListener {
            final OcuSyncLink lCX;

            dji.sdk.airlink.OcuSyncLink.7(OcuSyncLink ocuSyncLink0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    public void setFrequencyBand(OcuSyncFrequencyBand ocuSyncFrequencyBand0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.airlink.OcuSyncLink.14 implements DJISetCallback {
            final OcuSyncLink lCX;
            final CompletionCallback val$callback;

            dji.sdk.airlink.OcuSyncLink.14(CompletionCallback commonCallbacks$CompletionCallback0) {
                OcuSyncLink.this = ocuSyncLink0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
            }
        }

    }

    public void setOcuSyncMagneticInterferenceLevelCallback(Callback ocuSyncMagneticInterferenceLevel$Callback0) {

        class dji.sdk.airlink.OcuSyncLink.6 implements DJIParamAccessListener {
            final OcuSyncLink lCX;

            dji.sdk.airlink.OcuSyncLink.6(OcuSyncLink ocuSyncLink0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    public void setUplinkSignalQualityCallback(SignalQualityCallback signalQualityCallback0) {
        synchronized(this) {
            this.lCJ = signalQualityCallback0;
            if(signalQualityCallback0 == null) {
                DJISDKCache.getInstance().stopListening(this.lCK);
                return;
            }
            goto label_6;
        }
        return;
        try {
        label_6:
            Integer integer0 = (Integer)CacheHelper.AR("UplinkSignalQuality");
            if(integer0 != null) {
                this.lCJ.onUpdate(integer0.intValue());
            }
            if(this.lCK == null) {
                this.lCK = new DJIParamAccessListener() {
                    final OcuSyncLink lCX;

                    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
                    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                    }
                };
            }
            DJISDKCache.getInstance().startListeningForUpdates(KeyHelper.getOcuSyncLinkKey("UplinkSignalQuality"), this.lCK, false);
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    public void setVideoDataRateCallback(VideoDataRateCallback ocuSyncLink$VideoDataRateCallback0) {

        class dji.sdk.airlink.OcuSyncLink.2 implements DJIParamAccessListener {
            final OcuSyncLink lCX;

            dji.sdk.airlink.OcuSyncLink.2(OcuSyncLink ocuSyncLink0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    public void setWarningMessagesCallback(WarningMessagesCallback ocuSyncLink$WarningMessagesCallback0) {

        class dji.sdk.airlink.OcuSyncLink.3 implements DJIParamAccessListener {
            final OcuSyncLink lCX;
            final WarningMessagesCallback lCY;

            dji.sdk.airlink.OcuSyncLink.3(OcuSyncLink ocuSyncLink0, WarningMessagesCallback ocuSyncLink$WarningMessagesCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    class dji.sdk.airlink.OcuSyncLink.1 implements Runnable {
        final OcuSyncLink lCX;

        dji.sdk.airlink.OcuSyncLink.1() {
            OcuSyncLink.this = ocuSyncLink0;
            super();
        }

        @Override
        public void run() {
        }
    }

}

