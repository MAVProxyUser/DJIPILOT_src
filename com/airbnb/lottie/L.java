package com.airbnb.lottie;

import androidx.core.os.TraceCompat;

public class L {
    public static boolean DBG;
    private static final int MAX_DEPTH;
    public static final String TAG;
    private static boolean bbY;
    private static String[] bbZ;
    private static long[] bca;
    private static int bcb;
    private static int bcc;

    static {
    }

    public static float OO0000(String s) {
    }

    public static void Uuuuuu(boolean z) {
    }

    public static void beginSection(String s) {
        if(!L.bbY) {
            return;
        }
        int v = L.bcb;
        if(v == 20) {
            ++L.bcc;
            return;
        }
        L.bbZ[v] = s;
        L.bca[v] = System.nanoTime();
        TraceCompat.beginSection(s);
        ++L.bcb;
    }
}

