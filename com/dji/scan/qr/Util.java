package com.dji.scan.qr;

import android.os.Looper;

public class Util {
    public static void caS() {
        if(Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        throw new IllegalStateException("Must be called from the main thread.");
    }
}

