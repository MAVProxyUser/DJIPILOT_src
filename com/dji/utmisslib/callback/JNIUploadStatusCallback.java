package com.dji.utmisslib.callback;

import com.dji.utmisslib.jni.JNIProguardKeepTag;

public interface JNIUploadStatusCallback extends JNIProguardKeepTag {
    void onChangeStatus(int arg1);
}

