package dji.sdksharedlib.hardware.abstractions.airlink.ocusync;

import dji.common.airlink.ChannelSelectionMode;
import dji.common.airlink.FrequencyInterference;
import dji.common.airlink.OcuSyncBandwidth;
import dji.common.airlink.OcuSyncFrequencyBand;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.common.util.SDRLinkHelper;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataOsdGetPushSDRNfParams;
import dji.midware.data.model.P3.DataOsdGetPushSdrSweepFrequency;
import dji.midware.data.model.P3.DataOsdGetSdrConfig;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIOcuSyncDualBandLinkAbstraction extends DJIOcuSyncLinkAbstraction implements DJIParamAccessListener {
    public class DualBandRSSIEventHandler extends RSSIEventHandler {
        final DJIOcuSyncDualBandLinkAbstraction lOM;

        @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction$RSSIEventHandler
        @Subscribe(threadMode = ThreadMode.BACKGROUND)
        public void onEvent3BackgroundThread(DataOsdGetPushSdrSweepFrequency dataOsdGetPushSdrSweepFrequency0) {
            FrequencyInterference[] arr_frequencyInterference;
            DJIOcuSyncDualBandLinkAbstraction.this.dSH();
            int v = (int)(((Integer)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getOcuSyncLinkKey("FrequencyPointIndex"))));
            CacheHelper.AR("IsDualBandSupported");
            Boolean boolean0 = Boolean.valueOf(CacheHelper.toBool(CacheHelper.AR("is5Dot7GSupported")));
            if(SDRLinkHelper.isFrequencyIndexIn2dot4G(v)) {
                arr_frequencyInterference = DJIOcuSyncDualBandLinkAbstraction.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataOsdGetPushSdrSweepFrequency0, 0, 41, 2400.0f);
            }
            else if((SDRLinkHelper.isFrequencyIndexIn5dot8G(v)) && !boolean0.booleanValue()) {
                arr_frequencyInterference = DJIOcuSyncDualBandLinkAbstraction.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataOsdGetPushSdrSweepFrequency0, 41, 62, 5725.0f);
            }
            else if((SDRLinkHelper.isFrequencyIndexIn5dot7G(v)) && (boolean0.booleanValue())) {
                arr_frequencyInterference = DJIOcuSyncDualBandLinkAbstraction.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataOsdGetPushSdrSweepFrequency0, 41, 10, 5650.0f);
            }
            else {
                arr_frequencyInterference = (SDRLinkHelper.isFrequencyIndexIn840M(v)) || (SDRLinkHelper.isFrequencyIndexIn1dot4G(v)) ? DJIOcuSyncDualBandLinkAbstraction.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataOsdGetPushSdrSweepFrequency0, 41, 7, 1430.0f) : DJIOcuSyncDualBandLinkAbstraction.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataOsdGetPushSdrSweepFrequency0, 0, 41, 2400.0f);
            }
            DJISDKCacheKey dJISDKCacheKey0 = DJIOcuSyncDualBandLinkAbstraction.this.AY("FrequencyPointRSSIs");
            DJIOcuSyncDualBandLinkAbstraction.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_frequencyInterference, dJISDKCacheKey0);
        }
    }

    private static final float lOA;
    private static final OcuSyncFrequencyBand[] lOB;
    private static final OcuSyncFrequencyBand[] lOC;
    private static final OcuSyncFrequencyBand[] lOD;
    protected static final OcuSyncFrequencyBand[] lOE;
    private static final OcuSyncFrequencyBand[] lOF;
    private static final OcuSyncFrequencyBand[] lOG;
    private static final OcuSyncFrequencyBand[] lOH;
    private static final int lOI;
    private static final int lOJ;
    private static final int lOK;
    private static final int lOL;

    static {
    }

    public void Kkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkAbstraction.2 implements DJIDataCallBack {
            final DJIOcuSyncDualBandLinkAbstraction lOM;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkAbstraction.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIOcuSyncDualBandLinkAbstraction.this = dJIOcuSyncDualBandLinkAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("IsDualBandSupported")
    public void Kkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            this.lPl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("IsDualBandSupported", new DJISDKCacheCommonMergeCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJIOcuSyncDualBandLinkAbstraction lOM;
                final InnerCallback val$callback;

                @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
                public void onFailure(DJIError dJIError0) {
                    CallbackUtils.onFailure(this.val$callback, dJIError0);
                }

                @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
                public void onSuccess(Object object0) {
                    CallbackUtils.onSuccess(this.val$callback, object0);
                    Boolean boolean0 = Boolean.valueOf(DataOsdGetSdrConfig.getInstance().isSupport5Dot7G());
                    DJISDKCacheKey dJISDKCacheKey0 = DJIOcuSyncDualBandLinkAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lOM, "is5Dot7GSupported");
                    DJIOcuSyncDualBandLinkAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lOM, boolean0, dJISDKCacheKey0);
                    Boolean boolean1 = Boolean.valueOf(DataOsdGetSdrConfig.getInstance().isSupport1Dot4G());
                    DJISDKCacheKey dJISDKCacheKey1 = DJIOcuSyncDualBandLinkAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lOM, "is1Dot4GSupported");
                    DJIOcuSyncDualBandLinkAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lOM, boolean1, dJISDKCacheKey1);
                }
            });
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction
    public void Kkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIOcuSyncDualBandLinkAbstraction dJIOcuSyncDualBandLinkAbstraction0, String s) {
        return dJIOcuSyncDualBandLinkAbstraction0.AY(s);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIOcuSyncDualBandLinkAbstraction dJIOcuSyncDualBandLinkAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIOcuSyncDualBandLinkAbstraction dJIOcuSyncDualBandLinkAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIOcuSyncDualBandLinkAbstraction dJIOcuSyncDualBandLinkAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    private FrequencyInterference[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataOsdGetPushSdrSweepFrequency dataOsdGetPushSdrSweepFrequency0, int v, int v1, float f) {
        int v2;
        FrequencyInterference[] arr_frequencyInterference = new FrequencyInterference[v1];
        if(dataOsdGetPushSdrSweepFrequency0 != null && (dataOsdGetPushSdrSweepFrequency0.isGetted()) && dataOsdGetPushSdrSweepFrequency0.getRecDataLen() > v) {
            try {
                int[] arr_v = dataOsdGetPushSdrSweepFrequency0.getSignalList();
                v2 = v;
                while(true) {
                label_4:
                    if(v2 >= arr_v.length) {
                        return arr_frequencyInterference;
                    }
                    if(v2 < v1 + v) {
                        int v3 = v2 - v;
                        arr_frequencyInterference[v3] = new FrequencyInterference(((float)v3) * 2.0f + f, ((float)(v3 + 1)) * 2.0f + f, ((byte)arr_v[v2]));
                    }
                    break;
                }
            }
            catch(Exception exception0) {
                DJILog.e("richard", exception0.getMessage(), new Object[0]);
                return arr_frequencyInterference;
            }
            ++v2;
            goto label_4;
        }
        return arr_frequencyInterference;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncFrequencyBand ocuSyncFrequencyBand0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkAbstraction.3 implements DJIDataCallBack {
            final DJIOcuSyncDualBandLinkAbstraction lOM;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkAbstraction.3(DJIOcuSyncDualBandLinkAbstraction dJIOcuSyncDualBandLinkAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction
    protected Integer[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncBandwidth ocuSyncBandwidth0, ChannelSelectionMode channelSelectionMode0) {
        Integer[] arr_integer = new Integer[2];
        if(ocuSyncBandwidth0 == OcuSyncBandwidth.Bandwidth10MHz) {
            arr_integer[0] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(DataOsdGetPushSDRNfParams.getInstance().getMinNf10M());
            arr_integer[1] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(DataOsdGetPushSDRNfParams.getInstance().getMaxNf10M());
            return arr_integer;
        }
        if(ocuSyncBandwidth0 == OcuSyncBandwidth.Bandwidth20MHz) {
            arr_integer[0] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(DataOsdGetPushSDRNfParams.getInstance().getMinNf20M());
            arr_integer[1] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(DataOsdGetPushSDRNfParams.getInstance().getMaxNf20M());
            return arr_integer;
        }
        if(ocuSyncBandwidth0 == OcuSyncBandwidth.Bandwidth40MHZ) {
            arr_integer[0] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(DataOsdGetPushSDRNfParams.getInstance().getMinNf40M());
            arr_integer[1] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(DataOsdGetPushSDRNfParams.getInstance().getMaxNf40M());
        }
        return arr_integer;
    }

    protected OcuSyncFrequencyBand[] dSB() {
    }

    private void dSC() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction
    public void dej() {
        super.dej();
        CacheHelper.Wwwwwwwwwwwwwwwwwwww(this, new String[]{"ChannelSelectionMode", "IsDualBandSupported", "is5Dot7GSupported", "is1Dot4GSupported"});
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwww(this, new String[]{"CountryCode"});
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction
    public void destroy() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction, dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkAbstraction.4 {
        static final int[] lON;

        static {
            dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkAbstraction.4.lON = new int[ChannelSelectionMode.values().length];
            try {
                dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkAbstraction.4.lON[ChannelSelectionMode.AUTO.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkAbstraction.4.lON[ChannelSelectionMode.MANUAL.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

