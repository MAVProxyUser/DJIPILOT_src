package com.dji.utmisslib.callback;

import com.dji.utmisslib.jni.JNIProguardKeepTag;
import java.util.HashMap;

public interface NetworkHandlerCallback extends JNIProguardKeepTag {
    boolean get(String arg1, HashMap arg2, NetworkRequestCallback arg3, int arg4, int arg5);

    boolean post(String arg1, HashMap arg2, byte[] arg3, int arg4, NetworkRequestCallback arg5, int arg6, int arg7);
}

