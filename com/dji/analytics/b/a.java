package com.dji.analytics.b;

import android.content.ContentValues;
import android.content.Context;
import com.dji.analytics.ReportConfig;
import java.util.HashMap;

public class a {
    static final class com.dji.analytics.b.a.a {
        private static final a bPJ;

        static {
            com.dji.analytics.b.a.a.bPJ = new a(null);
        }
    }

    private b bPH;
    private ReportConfig bPI;

    private a() {
        this.bPH = null;
        this.bPI = null;
    }

    a(com.dji.analytics.b.a.1 a$10) {
    }

    public static a JH() {
        return com.dji.analytics.b.a.a.bPJ;
    }

    public HashMap JI() {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s, int v) {
        if(this.bPH == null) {
            return false;
        }
        synchronized(this) {
            ContentValues contentValues0 = new ContentValues();
            contentValues0.put("state", Integer.valueOf(v));
            b b0 = this.bPH;
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("reportid in (");
            stringBuilder0.append(a.a(arr_s));
            stringBuilder0.append(")");
            return b0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("dji_analytics_reports", contentValues0, stringBuilder0.toString(), null);
        }
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(com.dji.analytics.a.a a0) {
    }

    private static String a(String[] arr_s) {
    }

    public void a(Context context0) {
    }

    public void b() {
    }

    public boolean c() {
        boolean z;
        synchronized(this) {
            z = this.bPH != null && (this.bPH.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("dji_analytics_reports", "", null));
        }
        return z;
    }

    class com.dji.analytics.b.a.1 {
    }

}

