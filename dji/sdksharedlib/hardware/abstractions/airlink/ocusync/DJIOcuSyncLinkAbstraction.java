package dji.sdksharedlib.hardware.abstractions.airlink.ocusync;

import dji.common.airlink.ChannelSelectionMode;
import dji.common.airlink.LightbridgeTransmissionMode;
import dji.common.airlink.OcuSyncBandwidth;
import dji.common.airlink.OcuSyncMagneticInterferenceLevel;
import dji.common.airlink.OcuSyncWarningMessage;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.common.util.SDRLinkHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataGetPushMultiRcPairingStatus;
import dji.midware.data.model.P3.DataOsdGetPushChannalStatus;
import dji.midware.data.model.P3.DataOsdGetPushCheckStatus;
import dji.midware.data.model.P3.DataOsdGetPushSDRNfParams;
import dji.midware.data.model.P3.DataOsdGetPushSdrConfigInfo;
import dji.midware.data.model.P3.DataOsdGetPushSdrSweepFrequency;
import dji.midware.data.model.P3.DataOsdGetPushSignalQuality;
import dji.midware.data.model.P3.DataOsdGetPushWirelessState;
import dji.midware.data.model.P3.DataOsdGetSDRImageTransmMode;
import dji.midware.data.model.P3.DataOsdGetSDRPushCustomCodeRate;
import dji.midware.data.model.P3.DataOsdSetSDRConfigInfo.SDRConfigInfo;
import dji.midware.data.model.P3.DataOsdSetSDRConfigInfo.SDRConfigType;
import dji.midware.data.model.P3.DataOsdSetSDRConfigInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.airlink.lb.merge.MergeGetOcuSyncInfo;
import dji.sdksharedlib.hardware.abstractions.airlink.lb.subscription.OcuSyncRSSISubscription;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.operators.OperatorWhileDoWhile;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIOcuSyncLinkAbstraction extends DJISubComponentHWAbstraction implements DJIParamAccessListener {
    public class RSSIEventHandler {
        final DJIOcuSyncLinkAbstraction lPr;

        public void onEvent3BackgroundThread(DataOsdGetPushSdrSweepFrequency dataOsdGetPushSdrSweepFrequency0) {
        }
    }

    private static final String TAG;
    protected Builder lNa;
    private static final float lOA;
    private static final float lPj;
    protected OcuSyncRSSISubscription lPk;
    protected MergeGetOcuSyncInfo lPl;
    protected RSSIEventHandler lPm;
    protected Map lPn;
    private static final long lPo;
    protected boolean lPp;
    private Observable lPq;

    public DJIOcuSyncLinkAbstraction() {
        this.lPn = new ConcurrentHashMap();
        this.lPp = false;
        TimeUnit timeUnit0 = TimeUnit.SECONDS;
        dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.3 dJIOcuSyncLinkAbstraction$30 = new Func1() {
            final DJIOcuSyncLinkAbstraction lPr;

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }

            public Boolean en(Boolean boolean0) {
            }
        };
        dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.1 dJIOcuSyncLinkAbstraction$10 = new Func0() {
            final DJIOcuSyncLinkAbstraction lPr;

            {
                DJIOcuSyncLinkAbstraction.this = dJIOcuSyncLinkAbstraction0;
                super();
            }

            public Boolean call() {
            }

            @Override  // dji.thirdparty.rx.functions.Func0
            public Object call() {
            }
        };
        dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.2 dJIOcuSyncLinkAbstraction$20 = new Func0() {
            final DJIOcuSyncLinkAbstraction lPr;

            public Boolean call() {
            }

            @Override  // dji.thirdparty.rx.functions.Func0
            public Object call() {
            }
        };
        this.lPq = Observable.create(new OperatorWhileDoWhile(Observable.just(Boolean.valueOf(true)).delay(1L, timeUnit0).map(dJIOcuSyncLinkAbstraction$30), dJIOcuSyncLinkAbstraction$10, dJIOcuSyncLinkAbstraction$20));
    }

    public void Kkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.7 implements DJISDKCacheCommonMergeCallback {
            final DJIOcuSyncLinkAbstraction lPr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.7(DJIOcuSyncLinkAbstraction dJIOcuSyncLinkAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Kkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.4 implements DJISDKCacheCommonMergeCallback {
            final DJIOcuSyncLinkAbstraction lPr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.4(DJIOcuSyncLinkAbstraction dJIOcuSyncLinkAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Kkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Getter("TransmissionMode")
    public void Kkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataOsdGetSDRImageTransmMode.getInstance().start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIOcuSyncLinkAbstraction lPr;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Kkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.10 implements DJISDKCacheCommonMergeCallback {
            final DJIOcuSyncLinkAbstraction lPr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.10(DJIOcuSyncLinkAbstraction dJIOcuSyncLinkAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.6 implements DJIDataCallBack {
            final DJIOcuSyncLinkAbstraction lPr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.6(DJIOcuSyncLinkAbstraction dJIOcuSyncLinkAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private OcuSyncMagneticInterferenceLevel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataOsdGetPushCheckStatus dataOsdGetPushCheckStatus0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIOcuSyncLinkAbstraction dJIOcuSyncLinkAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIOcuSyncLinkAbstraction dJIOcuSyncLinkAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
        dJIOcuSyncLinkAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, dJISDKCacheKey0);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIOcuSyncLinkAbstraction dJIOcuSyncLinkAbstraction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelSelectionMode channelSelectionMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.11 implements DJIDataCallBack {
            final DJIOcuSyncLinkAbstraction lPr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.11(DJIOcuSyncLinkAbstraction dJIOcuSyncLinkAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeTransmissionMode lightbridgeTransmissionMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.8 implements DJIDataCallBack {
            final DJIOcuSyncLinkAbstraction lPr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.8(DJIOcuSyncLinkAbstraction dJIOcuSyncLinkAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    @Setter("Bandwidth")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncBandwidth ocuSyncBandwidth0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dSD()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_EXECUTION_FAILED);
            return;
        }
        if(ocuSyncBandwidth0 != null && ocuSyncBandwidth0 != OcuSyncBandwidth.Unknown) {
            DataOsdSetSDRConfigInfo.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SDRConfigInfo(SDRConfigType.Bandwidth, ocuSyncBandwidth0.value())).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJIOcuSyncLinkAbstraction lPr;
                final InnerCallback val$callback;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.COMMON_PARAM_ILLEGAL);
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncWarningMessage ocuSyncWarningMessage0) {
    }

    protected Integer[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncBandwidth ocuSyncBandwidth0, ChannelSelectionMode channelSelectionMode0) {
        Integer[] arr_integer = new Integer[2];
        if(ChannelSelectionMode.AUTO.equals(channelSelectionMode0)) {
            if(DataOsdGetPushSDRNfParams.getInstance().getMinNf10M() == 0) {
                if(ocuSyncBandwidth0 == OcuSyncBandwidth.Bandwidth10MHz) {
                    arr_integer[0] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(1006);
                    arr_integer[1] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(1078);
                    return arr_integer;
                }
                arr_integer[0] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(0x3F3);
                arr_integer[1] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(1073);
                return arr_integer;
            }
            if(ocuSyncBandwidth0 == OcuSyncBandwidth.Bandwidth10MHz) {
                arr_integer[0] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(DataOsdGetPushSDRNfParams.getInstance().getMinNf10M());
                arr_integer[1] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(DataOsdGetPushSDRNfParams.getInstance().getMaxNf10M());
                return arr_integer;
            }
            arr_integer[0] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(DataOsdGetPushSDRNfParams.getInstance().getMinNf20M());
            arr_integer[1] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(DataOsdGetPushSDRNfParams.getInstance().getMaxNf20M());
            return arr_integer;
        }
        if(DataOsdGetPushSDRNfParams.getInstance().getMinNf10M() == 0) {
            if(ocuSyncBandwidth0 == OcuSyncBandwidth.Bandwidth10MHz) {
                arr_integer[0] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(1007);
                arr_integer[1] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(0x430);
                return arr_integer;
            }
            arr_integer[0] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(0x3F4);
            arr_integer[1] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(1067);
            return arr_integer;
        }
        if(ocuSyncBandwidth0 == OcuSyncBandwidth.Bandwidth10MHz) {
            arr_integer[0] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(DataOsdGetPushSDRNfParams.getInstance().getMinNf10M());
            arr_integer[1] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(DataOsdGetPushSDRNfParams.getInstance().getMaxNf10M());
            return arr_integer;
        }
        arr_integer[0] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(DataOsdGetPushSDRNfParams.getInstance().getMinNf20M());
        arr_integer[1] = SDRLinkHelper.convertFrequencyFormFrequencyPointIndex(DataOsdGetPushSDRNfParams.getInstance().getMaxNf20M());
        return arr_integer;
    }

    protected boolean dSD() {
    }

    private boolean dSE() {
    }

    protected OcuSyncBandwidth dSF() {
    }

    protected ChannelSelectionMode dSG() {
    }

    protected Integer[] dSH() {
    }

    public OcuSyncWarningMessage[] dSI() {
        OcuSyncWarningMessage[] arr_ocuSyncWarningMessage = new OcuSyncWarningMessage[this.lPn.size()];
        Iterator iterator0 = this.lPn.entrySet().iterator();
        for(int v = 0; iterator0.hasNext(); ++v) {
            Object object0 = iterator0.next();
            arr_ocuSyncWarningMessage[v] = (OcuSyncWarningMessage)((Map.Entry)object0).getKey();
        }
        return arr_ocuSyncWarningMessage;
    }

    protected void dSJ() {
    }

    private void dSK() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public boolean isSecondaryVideoOutputSupported() {
    }

    public void onEvent3BackgroundThread(DataGetPushMultiRcPairingStatus dataGetPushMultiRcPairingStatus0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushChannalStatus dataOsdGetPushChannalStatus0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCheckStatus dataOsdGetPushCheckStatus0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushSDRNfParams dataOsdGetPushSDRNfParams0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushSdrConfigInfo dataOsdGetPushSdrConfigInfo0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushSignalQuality dataOsdGetPushSignalQuality0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushWirelessState dataOsdGetPushWirelessState0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetSDRPushCustomCodeRate dataOsdGetSDRPushCustomCodeRate0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread2(DataOsdGetPushWirelessState dataOsdGetPushWirelessState0) {
        if(dataOsdGetPushWirelessState0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(dataOsdGetPushWirelessState0.getEventCode().value()), this.AY("sdrInterference"));
        }
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction.12 {
        static final int[] lPs;

        static {
        }
    }

}

