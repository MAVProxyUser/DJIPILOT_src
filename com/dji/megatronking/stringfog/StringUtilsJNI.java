package com.dji.megatronking.stringfog;

import android.util.Log;

public class StringUtilsJNI {
    static {
        try {
            System.loadLibrary("sfjni");
        }
        catch(UnsatisfiedLinkError unsatisfiedLinkError0) {
            unsatisfiedLinkError0.printStackTrace();
            Log.e("sfjni", "Couldn\'t load lib");
        }
    }

    public static native byte[] nativeGetXXXX(String arg0) {
    }

    public static native void test() {
    }
}

