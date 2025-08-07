package com.dji.utmisslib.callback;

import com.dji.utmisslib.jni.JNIProguardKeepTag;

public interface JNIOrderIDCallback extends JNIProguardKeepTag {
    void onCallback(String arg1);
}

