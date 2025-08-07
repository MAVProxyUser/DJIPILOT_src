package com.dji.analytics.d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.dji.analytics.DJIA;
import com.dji.analytics.ReportConfig;

public class b {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class a extends Enum {
        public static final enum a a;
        public static final enum a b;
        private static final a[] bPP;
        public static final enum a c;

        static {
            a.a = new a("WIFI_CONN", 0);
            a.b = new a("MOBILE_CONN", 1);
            a.c = new a("LOST", 2);
            a.bPP = new a[]{a.a, a.b, a.c};
        }

        private a(String s, int v) {
        }

        public static a valueOf(String s) {
        }

        public static a[] values() {
        }
    }

    private static volatile a a;
    private static BroadcastReceiver bPO;

    static {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReportConfig reportConfig0) {
        if(reportConfig0 == null) {
            return false;
        }
        if(b.a == a.c) {
            if(DJIA.bPC) {
                DJIA.bPD.Kkkkkkkkkkk("DJIA", "NetState is lost");
            }
            return false;
        }
        if(b.a == a.b) {
            if(DJIA.bPC) {
                DJIA.bPD.Kkkkkkkkkkk(DJIA.LOG_TAG, "NetState is mobile_conn");
            }
            return reportConfig0.is4GEnable;
        }
        return true;
    }

    public static void a() {
    }

    public static void a(Context context0) {
    }

    public static void b(Context context0) {
        a b$a0;
        if(context0 == null) {
            return;
        }
        NetworkInfo networkInfo0 = ((ConnectivityManager)context0.getSystemService("connectivity")).getActiveNetworkInfo();
        if(networkInfo0 == null || !networkInfo0.isConnected()) {
            b$a0 = a.c;
        }
        else if(networkInfo0.getType() == 1) {
            b$a0 = a.a;
        }
        else {
            b$a0 = a.b;
        }
        b.a = b$a0;
        if(DJIA.bPC) {
            DJIA.bPD.Kkkkkkkkkkk(DJIA.LOG_TAG, "ProbeNetworkState NetState is " + b.a);
        }
    }

    final class com.dji.analytics.d.b.1 extends BroadcastReceiver {
        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
        }
    }

}

