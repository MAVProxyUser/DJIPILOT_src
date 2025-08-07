package dji.midware.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import dji.midware.encryption.util.LDMPlusEngine;
import java.util.concurrent.atomic.AtomicBoolean;

public class NetworkUtils {
    private static final String TAG;
    private static AtomicBoolean isOnline;
    private static AtomicBoolean lqA;
    private static AtomicBoolean lqB;
    private static final String lqC;

    static {
    }

    public static NetworkInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectivityManager connectivityManager0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectivityManager connectivityManager0, String s) {
    }

    static String access$000() {
    }

    public static void bN(boolean z) {
    }

    private static void dJo() {

        final class dji.midware.util.NetworkUtils.1 implements Runnable {
            @Override
            public void run() {
            }
        }

    }

    public static void dJp() {
    }

    public static boolean dJq() {
        return !LDMPlusEngine.getInstance().dyD() && !NetworkUtils.lqB.get();
    }

    static AtomicBoolean dJr() {
    }

    static AtomicBoolean dJs() {
        return NetworkUtils.lqA;
    }

    public static boolean isLDMEnabled() {
    }

    public static boolean isNetworkAvailable() {
        Context context0 = ContextUtil.getContext();
        if(context0 == null) {
            return false;
        }
        NetworkInfo networkInfo0 = ((ConnectivityManager)context0.getSystemService("connectivity")).getActiveNetworkInfo();
        return networkInfo0 != null && (networkInfo0.isConnected());
    }

    public static boolean isOnline() {
    }
}

