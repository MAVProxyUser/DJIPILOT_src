package com.dji.utmisslib.callback;

import com.dji.utmisslib.UtmissUploadRecord;
import com.dji.utmisslib.jni.JNIProguardKeepTag;

public interface JNIUploadRecordCallback extends JNIProguardKeepTag {
    void onCallback(UtmissUploadRecord arg1);
}

