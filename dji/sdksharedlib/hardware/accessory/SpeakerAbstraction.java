package dji.sdksharedlib.hardware.accessory;

import android.text.TextUtils;
import dji.common.accessory.SettingsDefinitions.PlayMode;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.internal.FirmwareVersionLoader;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetSNOfMavicRC;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataOnBoardSDKGetPushSpeakerInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class SpeakerAbstraction extends DJISubComponentHWAbstraction {
    public void IIllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illlllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.accessory.SpeakerAbstraction.2 implements DJIDataCallBack {
            final DataCommonGetVersion lZE;
            final SpeakerAbstraction meC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.accessory.SpeakerAbstraction.2(DataCommonGetVersion dataCommonGetVersion0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                SpeakerAbstraction.this = speakerAbstraction0;
                this.lZE = dataCommonGetVersion0;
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

    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.accessory.SpeakerAbstraction.1 implements DJIDataCallBack {
            final DataCommonGetSNOfMavicRC mcW;
            final SpeakerAbstraction meC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.accessory.SpeakerAbstraction.1(DataCommonGetSNOfMavicRC dataCommonGetSNOfMavicRC0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                SpeakerAbstraction.this = speakerAbstraction0;
                this.mcW = dataCommonGetSNOfMavicRC0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(TextUtils.isEmpty(this.mcW.getSN())) {
                    CallbackUtils.onFailure(this.val$callback, DJIError.COMMON_EXECUTION_FAILED);
                    return;
                }
                String s = this.mcW.getSN();
                CallbackUtils.onSuccess(this.val$callback, s);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayMode settingsDefinitions$PlayMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
        super.dej();
        if(DataOnBoardSDKGetPushSpeakerInfo.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataOnBoardSDKGetPushSpeakerInfo.getInstance());
        }
        FirmwareVersionLoader.getInstance();
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public void eF(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void onEvent3BackgroundThread(DataOnBoardSDKGetPushSpeakerInfo dataOnBoardSDKGetPushSpeakerInfo0) {
    }
}

