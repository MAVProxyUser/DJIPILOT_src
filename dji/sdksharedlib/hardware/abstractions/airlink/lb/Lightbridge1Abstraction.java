package dji.sdksharedlib.hardware.abstractions.airlink.lb;

import dji.common.airlink.ChannelSelectionMode;
import dji.common.airlink.LightbridgeDataRate;
import dji.common.airlink.LightbridgeFrequencyBand;
import dji.common.airlink.LightbridgeTransmissionMode;
import dji.common.error.DJIAirLinkError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.internal.airlink.WorkingFrequency;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataOsdGetPushConfig;
import dji.midware.data.model.P3.DataOsdSetConfig;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.airlink.lb.merge.MergeGetOsdConfig.MergeGetCallback;
import dji.sdksharedlib.hardware.abstractions.airlink.lb.merge.MergeGetOsdConfig;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class Lightbridge1Abstraction extends LightbridgeAbstraction {
    private static final String TAG;
    private static final int lNY;
    protected MergeGetOsdConfig lNZ;

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    @Getter("SupportedFrequencyBands")
    public void Kkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, new LightbridgeFrequencyBand[]{LightbridgeFrequencyBand.FREQUENCY_BAND_2_DOT_4_GHZ});
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Kkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Kkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge1Abstraction.4 implements DJIDataCallBack {
            final Lightbridge1Abstraction lOa;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge1Abstraction.4(Lightbridge1Abstraction lightbridge1Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
    public void Kkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_UNSUPPORTED);
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Kkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Kkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Kkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge1Abstraction.1 implements DJIDataCallBack {
            final Lightbridge1Abstraction lOa;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge1Abstraction.1(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                Lightbridge1Abstraction.this = lightbridge1Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                DJILog.d("ProgressTAG", "I Get", new Object[0]);
                ChannelSelectionMode channelSelectionMode0 = DataOsdGetPushConfig.getInstance().getIsAuto() ? ChannelSelectionMode.AUTO : ChannelSelectionMode.MANUAL;
                this.val$callback.onSuccess(channelSelectionMode0);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Kkkkkkkkkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge1Abstraction.2 implements MergeGetCallback {
            final Lightbridge1Abstraction lOa;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge1Abstraction.2(Lightbridge1Abstraction lightbridge1Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge1Abstraction.3 implements MergeGetCallback {
            final Lightbridge1Abstraction lOa;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge1Abstraction.3(Lightbridge1Abstraction lightbridge1Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
    public void Wwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelSelectionMode channelSelectionMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeDataRate lightbridgeDataRate0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(lightbridgeDataRate0 != null && !lightbridgeDataRate0.equals(LightbridgeDataRate.UNKNOWN)) {
            DataOsdSetConfig.getInstance().Ov(lightbridgeDataRate0.value()).start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0, DJIAirLinkError.class));
            return;
        }
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIAirLinkError.COMMON_PARAM_ILLEGAL);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeFrequencyBand lightbridgeFrequencyBand0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public boolean isSecondaryVideoOutputSupported() {
    }
}

