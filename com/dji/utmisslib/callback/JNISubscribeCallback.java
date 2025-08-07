package com.dji.utmisslib.callback;

import com.dji.utmisslib.jni.JNIProguardKeepTag;

public interface JNISubscribeCallback extends JNIProguardKeepTag {
    void onResult(int arg1, int arg2);
}

