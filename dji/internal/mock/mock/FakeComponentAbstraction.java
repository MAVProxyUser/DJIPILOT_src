package dji.internal.mock.mock;

import dji.common.error.DJIError;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class FakeComponentAbstraction extends DJISDKCacheHWAbstraction {
    private static final String TAG;

    public void Kkkkkkkkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("FakeValue")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            if(v > 0) {
                dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
                return;
            }
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_ILLEGAL);
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheStoreLayer dJISDKCacheStoreLayer0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FakeSubComponentAbstraction(), "FakeSubComponent", 0, dJISDKCacheStoreLayer0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FakeSubComponentAbstraction(), "FakeSubComponent", 1, dJISDKCacheStoreLayer0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }
}

