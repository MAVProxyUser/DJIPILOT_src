package com.dji.analytics.d;

import android.content.Context;
import com.dji.analytics.DJIA;
import com.dji.analytics.ReportConfig;
import com.dji.analytics.f.g;
import java.util.HashMap;

public class a {
    class com.dji.analytics.d.a.a extends Thread {
        private String b;
        final a bPN;
        private byte[] c;

        com.dji.analytics.d.a.a(a a0, String s, byte[] arr_b) {
        }

        @Override
        public void run() {
        }
    }

    static final class b {
        private static final a bPN;

        static {
            b.bPN = new a(null);
        }

        static a JJ() {
            return b.bPN;
        }
    }

    private Context a;
    private String b;
    private Boolean bPK;
    private static com.dji.analytics.d.a.a bPL;
    private ReportConfig bPM;
    private String c;
    private static final Object e;
    private static final Object g;

    static {
    }

    private a() {
        this.c = null;
        this.bPK = null;
    }

    a(com.dji.analytics.d.a.1 a$10) {
    }

    public static a JJ() {
    }

    private HashMap JK() {
        HashMap hashMap0 = new HashMap(0x20);
        String s = this.e();
        if(DJIA.bPC) {
            DJIA.bPD.Kkkkkkkkkkk(DJIA.LOG_TAG, "djia uuid=<<<<<<" + s + ">>>>>>");
        }
        hashMap0.put("uuid", s);
        hashMap0.put("mbrand", com.dji.analytics.f.a.a());
        hashMap0.put("mmodel", com.dji.analytics.f.a.b());
        hashMap0.put("msize", com.dji.analytics.f.a.c(this.a));
        hashMap0.put("ostype", 2 + "");
        hashMap0.put("osver", com.dji.analytics.f.a.d());
        hashMap0.put("country", com.dji.analytics.f.a.f());
        hashMap0.put("lang", com.dji.analytics.f.a.e());
        hashMap0.put("channel", "GooglePlay");
        hashMap0.put("appver", a.JJ().d());
        hashMap0.put("Token", this.b);
        return hashMap0;
    }

    static ReportConfig Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(a a0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(a a0, boolean z) {
    }

    private void a(boolean z) {
    }

    public void a(Context context0, String s) {
        this.a = context0;
        this.b = s;
        this.bPM = DJIA.JA();
    }

    boolean b() {
        Object object0 = a.e;
        synchronized(object0) {
            if(this.bPK == null) {
                this.bPK = Boolean.valueOf(g.JO().c());
            }
            if(DJIA.bPC) {
                DJIA.bPD.Kkkkkkkkkkk("DJIA", "mIsBaseInfoSent is " + this.bPK);
            }
            return this.bPK.booleanValue();
        }
    }

    public void c() {
    }

    public String d() {
    }

    public String e() {
    }

    class com.dji.analytics.d.a.1 {
    }

}

