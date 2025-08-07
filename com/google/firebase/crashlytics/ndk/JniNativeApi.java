package com.google.firebase.crashlytics.ndk;

import android.content.res.AssetManager;
import com.google.firebase.crashlytics.internal.Logger;

class JniNativeApi implements NativeApi {
    private static final boolean LIB_CRASHLYTICS_LOADED;

    static {
        boolean z;
        try {
            System.loadLibrary("crashlytics");
        }
        catch(UnsatisfiedLinkError unsatisfiedLinkError0) {
            Logger.getLogger().e("libcrashlytics could not be loaded. This APK may not have been compiled for this device\'s architecture. NDK crashes will not be reported to Crashlytics:\n" + unsatisfiedLinkError0.getLocalizedMessage());
            z = false;
            goto label_8;
        }
        z = true;
    label_8:
        JniNativeApi.LIB_CRASHLYTICS_LOADED = z;
    }

    @Override  // com.google.firebase.crashlytics.ndk.NativeApi
    public boolean initialize(String s, AssetManager assetManager0) {
    }

    private native boolean nativeInit(String arg1, Object arg2) {
    }
}

