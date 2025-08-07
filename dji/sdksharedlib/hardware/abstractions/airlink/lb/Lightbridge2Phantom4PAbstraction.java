package dji.sdksharedlib.hardware.abstractions.airlink.lb;

import dji.common.airlink.ChannelSelectionMode;
import dji.common.airlink.LightbridgeDataRate;
import dji.common.airlink.LightbridgeFrequencyBand;
import dji.common.error.DJIError;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataOsdGetPushConfig;
import dji.midware.data.model.P3.DataRemoteControllerGetParam.ParamType;
import dji.midware.data.model.P3.DataRemoteControllerGetParam;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.airlink.lb.merge.MergeGetOsdConfig.MergeGetCallback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class Lightbridge2Phantom4PAbstraction extends Lightbridge2Abstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction
    public void Kkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Phantom4PAbstraction.4 implements DJIDataCallBack {
            final Lightbridge2Phantom4PAbstraction lOh;
            final DataRemoteControllerGetParam lOj;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Phantom4PAbstraction.4(DataRemoteControllerGetParam dataRemoteControllerGetParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                Lightbridge2Phantom4PAbstraction.this = lightbridge2Phantom4PAbstraction0;
                this.lOj = dataRemoteControllerGetParam0;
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

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction
    public void Kkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Phantom4PAbstraction.3 implements DJIDataCallBack {
            final Lightbridge2Phantom4PAbstraction lOh;
            final DataRemoteControllerGetParam lOj;
            final ParamType lOk;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Phantom4PAbstraction.3(DataRemoteControllerGetParam dataRemoteControllerGetParam0, ParamType dataRemoteControllerGetParam$ParamType0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                Lightbridge2Phantom4PAbstraction.this = lightbridge2Phantom4PAbstraction0;
                this.lOj = dataRemoteControllerGetParam0;
                this.lOk = dataRemoteControllerGetParam$ParamType0;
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

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction
    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Phantom4PAbstraction.1 implements MergeGetCallback {
            final Lightbridge2Phantom4PAbstraction lOh;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Phantom4PAbstraction.1(Lightbridge2Phantom4PAbstraction lightbridge2Phantom4PAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.merge.MergeGetOsdConfig$MergeGetCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataOsdGetPushConfig dataOsdGetPushConfig0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.merge.MergeGetOsdConfig$MergeGetCallback
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwww(f, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeDataRate lightbridgeDataRate0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeFrequencyBand lightbridgeFrequencyBand0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Phantom4PAbstraction.2 implements DJIDataCallBack {
            final Lightbridge2Phantom4PAbstraction lOh;
            final LightbridgeFrequencyBand lOi;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Phantom4PAbstraction.2(Lightbridge2Phantom4PAbstraction lightbridge2Phantom4PAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, LightbridgeFrequencyBand lightbridgeFrequencyBand0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.Lightbridge2Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.lb.LightbridgeAbstraction
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        if(dJISDKCacheParamValue1 != null && dJISDKCacheParamValue1.getData() != null) {
            if(dJISDKCacheKey0.dXy().equals("FrequencyBand")) {
                this.Kkkkkkkkkkkkk(new InnerCallback() {
                    final Lightbridge2Phantom4PAbstraction lOh;

                    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
                    public void onFails(DJIError dJIError0) {
                    }

                    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
                    public void onSuccess(Object object0) {
                    }
                });
                return;
            }
            if(dJISDKCacheKey0.dXy().equals("ChannelRange")) {
                this.dSy();
                return;
            }
            if(dJISDKCacheKey0.dXy().equals("ChannelSelectionMode")) {
                this.lOp = (ChannelSelectionMode)CacheHelper.AE("ChannelSelectionMode");
                return;
            }
            if(dJISDKCacheKey0.dXy().equals("SupportedFrequencyBands")) {
                this.lOq = (LightbridgeFrequencyBand[])CacheHelper.AE("SupportedFrequencyBands");
            }
        }
    }
}

