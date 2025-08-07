package dji.internal.mock.mock;

import dji.common.error.DJIError;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Setter;

public class FakeSubComponentAbstraction extends DJISubComponentHWAbstraction {
    public static class FakeStructParam {
    }

    private static final String TAG;

    public void Kkkkkkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("FakeSubValue")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            if(this.lMY != null) {
                if(this.lMY.dXx() == v) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
                    return;
                }
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_ILLEGAL);
                return;
            }
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v, FakeStructParam fakeSubComponentAbstraction$FakeStructParam0, boolean z) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }
}

