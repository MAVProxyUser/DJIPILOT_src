package dji.sdksharedlib.hardware.accessory;

import android.text.TextUtils;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetSNOfMavicRC;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataOnBoardSDKGetPushBeaconInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.keycatalog.BeaconKeys;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class BeaconAbstraction extends DJISubComponentHWAbstraction {
    public void IIlllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void IIllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illlllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.accessory.BeaconAbstraction.2 implements DJIDataCallBack {
            final DataCommonGetVersion lZE;
            final BeaconAbstraction mey;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.accessory.BeaconAbstraction.2(BeaconAbstraction beaconAbstraction0, DataCommonGetVersion dataCommonGetVersion0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                String s = this.lZE.getFirmVer(".");
                if(!TextUtils.isEmpty(s)) {
                    CallbackUtils.onSuccess(this.val$callback, s);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJIError.UNABLE_TO_GET_FIRMWARE_VERSION);
            }
        }

    }

    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.accessory.BeaconAbstraction.1 implements DJIDataCallBack {
            final DataCommonGetSNOfMavicRC mcW;
            final BeaconAbstraction mey;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.accessory.BeaconAbstraction.1(BeaconAbstraction beaconAbstraction0, DataCommonGetSNOfMavicRC dataCommonGetSNOfMavicRC0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void O000000000(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
        Class class0 = this.getClass();
        this.Wwwwwwwwwwwwwwwwwwwwww(BeaconKeys.class, class0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataOnBoardSDKGetPushBeaconInfo dataOnBoardSDKGetPushBeaconInfo0) {
    }
}

