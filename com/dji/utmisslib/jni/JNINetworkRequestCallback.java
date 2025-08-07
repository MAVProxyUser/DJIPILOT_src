package com.dji.utmisslib.jni;

import com.dji.utmisslib.callback.NetworkRequestCallback;
import java.util.HashMap;

public class JNINetworkRequestCallback implements NetworkRequestCallback {
    private static native void native_callback_result(boolean arg0, int arg1, String arg2, HashMap arg3) {
    }

    @Override  // com.dji.utmisslib.callback.NetworkRequestCallback
    public void result(boolean z, int v, String s, HashMap hashMap0) {
    }
}

