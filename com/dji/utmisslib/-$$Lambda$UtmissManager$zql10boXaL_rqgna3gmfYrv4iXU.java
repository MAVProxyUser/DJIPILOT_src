package com.dji.utmisslib;

import com.dji.utmisslib.callback.JNISubscribeCallback;
import com.dji.utmisslib.common.CallBack2;

public final class -..Lambda.UtmissManager.zql10boXaL_rqgna3gmfYrv4iXU implements JNISubscribeCallback {
    private final CallBack2 f$0;

    public -..Lambda.UtmissManager.zql10boXaL_rqgna3gmfYrv4iXU(CallBack2 callBack20) {
    }

    @Override  // com.dji.utmisslib.callback.JNISubscribeCallback
    public final void onResult(int v, int v1) {
        UtmissManager.lambda$setSubscribeHandle$1(this.f$0, v, v1);
    }
}

