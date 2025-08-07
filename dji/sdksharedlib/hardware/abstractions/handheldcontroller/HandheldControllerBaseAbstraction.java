package dji.sdksharedlib.hardware.abstractions.handheldcontroller;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataOsdGetPushPowerStatus;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class HandheldControllerBaseAbstraction extends DJISDKCacheHWAbstraction {
    private static final String TAG;

    public void Illlllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.handheldcontroller.HandheldControllerBaseAbstraction.1 implements DJIDataCallBack {
            final HandheldControllerBaseAbstraction maM;
            final InnerCallback val$callback;
            final DataCommonGetVersion val$dcgv;

            dji.sdksharedlib.hardware.abstractions.handheldcontroller.HandheldControllerBaseAbstraction.1(HandheldControllerBaseAbstraction handheldControllerBaseAbstraction0, DataCommonGetVersion dataCommonGetVersion0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushPowerStatus dataOsdGetPushPowerStatus0) {
    }
}

