package com.dji.utmisslib.callback;

import com.dji.utmisslib.jni.JNIProguardKeepTag;
import java.util.HashMap;

public interface NetworkRequestCallback extends JNIProguardKeepTag {
    void result(boolean arg1, int arg2, String arg3, HashMap arg4);
}

