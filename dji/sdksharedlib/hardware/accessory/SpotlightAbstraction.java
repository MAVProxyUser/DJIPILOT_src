package dji.sdksharedlib.hardware.accessory;

import android.text.TextUtils;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetSNOfMavicRC;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataOnBoardSDKGetPushSearchlightInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.keycatalog.SpotlightKeys;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class SpotlightAbstraction extends DJISubComponentHWAbstraction {
    public void IIllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illlllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.accessory.SpotlightAbstraction.2 implements DJIDataCallBack {
            final DataCommonGetVersion lZE;
            final SpotlightAbstraction meD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.accessory.SpotlightAbstraction.2(SpotlightAbstraction spotlightAbstraction0, DataCommonGetVersion dataCommonGetVersion0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("SerialNumber")
    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCommonGetSNOfMavicRC dataCommonGetSNOfMavicRC0 = new DataCommonGetSNOfMavicRC();
        ((DataCommonGetSNOfMavicRC)dataCommonGetSNOfMavicRC0.setDeviceType(DeviceType.OFDM).setReceiverId(3, DataCommonGetSNOfMavicRC.class)).start(new DJIDataCallBack(dataCommonGetSNOfMavicRC0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataCommonGetSNOfMavicRC mcW;
            final SpotlightAbstraction meD;
            final InnerCallback val$callback;

            {
                SpotlightAbstraction.this = spotlightAbstraction0;
                this.mcW = dataCommonGetSNOfMavicRC0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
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
        });
    }

    public void O000000000(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
        Class class0 = this.getClass();
        this.Wwwwwwwwwwwwwwwwwwwwww(SpotlightKeys.class, class0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
        DJIEventBusUtil.fj(this);
        super.destroy();
    }

    public void onEvent3BackgroundThread(DataOnBoardSDKGetPushSearchlightInfo dataOnBoardSDKGetPushSearchlightInfo0) {
    }
}

