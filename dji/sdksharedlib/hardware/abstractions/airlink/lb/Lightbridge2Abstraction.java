package dji.sdksharedlib.hardware.abstractions.airlink.lb;

import dji.common.VideoDataChannel;
import dji.common.airlink.ChannelSelectionMode;
import dji.common.airlink.LightbridgeDataRate;
import dji.common.airlink.LightbridgeFrequencyBand;
import dji.common.airlink.LightbridgeTransmissionMode;
import dji.common.error.DJIAirLinkError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.internal.airlink.WorkingFrequency;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataDm368GetPushStatus;
import dji.midware.data.model.P3.DataDm368SetParams.DM368CmdId;
import dji.midware.data.model.P3.DataDm368SetParams;
import dji.midware.data.model.P3.DataDm385GetParams;
import dji.midware.data.model.P3.DataOsdGetPushConfig;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.airlink.lb.merge.MergeGetOsdConfig.MergeGetCallback;
import dji.sdksharedlib.hardware.abstractions.airlink.lb.merge.MergeGetOsdConfig;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class Lightbridge2Abstraction extends LightbridgeAbstraction {
    private static final String TAG;
    private final int lNP;
    private static final int lNQ;
    private static final int lNR;
    protected MergeGetOsdConfig lNZ;
    VideoDataChannel lOb;
    private LB2AbstractionHelper lOc;

    public Lightbridge2Abstraction() {
        this.lNP = -1;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Kkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Kkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Kkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Kkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Kkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Kkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataDm385GetParams.getInstance().start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final Lightbridge2Abstraction lOd;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIAirLinkError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(LightbridgeTransmissionMode.find(DataDm385GetParams.getInstance().getTransmissionMode()));
                }
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Kkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction.2 implements DJIDataCallBack {
            final Lightbridge2Abstraction lOd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction.2(Lightbridge2Abstraction lightbridge2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Kkkkkkkkkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction.3 implements MergeGetCallback {
            final Lightbridge2Abstraction lOd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction.3(Lightbridge2Abstraction lightbridge2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.merge.MergeGetOsdConfig$MergeGetCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataOsdGetPushConfig dataOsdGetPushConfig0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.merge.MergeGetOsdConfig$MergeGetCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.lNZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MergeGetCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final Lightbridge2Abstraction lOd;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.merge.MergeGetOsdConfig$MergeGetCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataOsdGetPushConfig dataOsdGetPushConfig0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.merge.MergeGetOsdConfig$MergeGetCallback
            public void onFailure(Ccode ccode0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction.8 implements DJIDataCallBack {
            final Lightbridge2Abstraction lOd;
            final float lOf;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction.8(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, float f) {
                Lightbridge2Abstraction.this = lightbridge2Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lOf = f;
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

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction.6 implements DJIDataCallBack {
            final Lightbridge2Abstraction lOd;
            final int lOe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction.6(Lightbridge2Abstraction lightbridge2Abstraction0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIAirLinkError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.isDualEncodeModeSupported()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIAirLinkError.COMMAND_NOT_SUPPORTED_BY_FIRMWARE);
            return;
        }
        DataDm368SetParams dataDm368SetParams0 = new DataDm368SetParams();
        dataDm368SetParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DM368CmdId.EncodeMode, ((int)z) ^ 1);
        dataDm368SetParams0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, ((boolean)(((int)z)))) {
            final Lightbridge2Abstraction lOd;
            final InnerCallback val$callback;
            final boolean val$enabled;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction.9 implements DJIDataCallBack {
            final Lightbridge2Abstraction lOd;
            final int lOe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction.9(Lightbridge2Abstraction lightbridge2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static LB2AbstractionHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Lightbridge2Abstraction lightbridge2Abstraction0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataDm368GetPushStatus dataDm368GetPushStatus0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoDataChannel videoDataChannel0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelSelectionMode channelSelectionMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction.1 implements DJIDataCallBack {
            final Lightbridge2Abstraction lOd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction.1(Lightbridge2Abstraction lightbridge2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIAirLinkError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeDataRate lightbridgeDataRate0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("FrequencyBand")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeFrequencyBand lightbridgeFrequencyBand0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIAirLinkError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeTransmissionMode lightbridgeTransmissionMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WorkingFrequency workingFrequency0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    protected void dSy() {
        synchronized(this) {
            Object object0 = CacheHelper.AE("ChannelRange");
            if((object0 instanceof Integer[])) {
                this.lCB = (Integer[])object0;
            }
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void deb() {
        super.deb();
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void destroy() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public boolean isDualEncodeModeSupported() {
        return DataDm368GetPushStatus.getInstance().isDualEncodeModeSupported();
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public boolean isSecondaryVideoOutputSupported() {
    }

    public void onEvent3BackgroundThread(DataDm368GetPushStatus dataDm368GetPushStatus0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataOsdGetPushConfig dataOsdGetPushConfig0) {
        if(!dataOsdGetPushConfig0.isGetted()) {
            return;
        }
        LightbridgeFrequencyBand lightbridgeFrequencyBand0 = LightbridgeFrequencyBand.find(dataOsdGetPushConfig0.getWorkingFreq());
        this.lCA = lightbridgeFrequencyBand0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lightbridgeFrequencyBand0, this.AY("FrequencyBand"));
    }
}

