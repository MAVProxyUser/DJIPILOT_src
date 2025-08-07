package com.loc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.os.Handler;
import android.text.TextUtils;
import com.amap.api.location.AMapLocationClientOption.GeoLanguage;
import com.amap.api.location.AMapLocationClientOption;
import java.util.ArrayList;

public final class dr {
    final class a extends BroadcastReceiver {
        final dr a;

        a(dr dr0) {
        }

        @Override  // android.content.BroadcastReceiver
        public final void onReceive(Context context0, Intent intent0) {
        }
    }

    int A;
    dx B;
    boolean C;
    static int D;
    dv E;
    String F;
    public static boolean G;
    IntentFilter H;
    LocationManager I;
    private int J;
    private String K;
    private static boolean L;
    private String M;
    private static int N;
    private boolean O;
    private Handler P;
    private String Q;
    private ds R;
    Context a;
    ConnectivityManager b;
    eb c;
    ea d;
    ed e;
    dt f;
    ek g;
    ArrayList h;
    a i;
    AMapLocationClientOption j;
    dw k;
    long l;
    el m;
    boolean n;
    ei o;
    StringBuilder p;
    boolean q;
    boolean r;
    GeoLanguage s;
    boolean t;
    boolean u;
    WifiInfo v;
    boolean w;
    StringBuilder x;
    boolean y;
    public boolean z;

    static {
    }

    private static dw a(int v, String s) {
    }

    private dw a(dw dw0, ba ba0, dq dq0) {
    }

    private dw a(boolean z, boolean z1, dq dq0) {
        String s5;
        String s4;
        int v2;
        eg eg0;
        long v1;
        ba ba0;
        String s3;
        String s2;
        ej ej0;
        byte[] arr_b;
        try {
            if(TextUtils.isEmpty(this.Q)) {
                this.Q = u.b((n.a(this.a) + "," + n.h(this.a)));
            }
            StringBuilder stringBuilder0 = this.p;
            stringBuilder0.append("#id:");
            stringBuilder0.append(this.Q);
        }
        catch(Throwable unused_ex) {
        }
        String s = "";
        dw dw0 = new dw("");
        String s1 = null;
        try {
            if(this.m == null) {
                this.m = new el();
            }
            if(this.j == null) {
                this.j = new AMapLocationClientOption();
            }
            this.m.a(this.a, this.j.isNeedAddress(), this.j.isOffset(), this.d, this.c, this.b, this.F);
            arr_b = this.m.a();
        }
        catch(Throwable throwable0) {
            dq0.f("#0301");
            this.p.append("get parames error:" + throwable0.getMessage() + "#0301");
            er.a(null, 0x7EF);
            dw dw1 = dr.a(3, this.p.toString());
            dw1.h(this.x.toString());
            return dw1;
        }
        this.l = et.b();
        dq0.a(this.l);
        try {
            en.c(this.a);
            ej0 = this.o.a(this.a, arr_b, en.a(), en.b(), z1);
            s2 = ej0.c();
            s3 = ej0.h();
            l.a(this.a);
            int v = (TextUtils.isEmpty(s3)) || !s3.contains("dualstack") ? 0 : 1;
            boolean z2 = l.a();
            if(z2) {
                if(!l.c() || v == 0) {
                    goto label_59;
                }
                dq0.a("v6");
                if(!l.b()) {
                    s1 = eg.a(this.a).a(ej0, eg.b);
                }
                boolean z3 = TextUtils.isEmpty(s1);
                goto label_40;
            }
            else {
                goto label_59;
            }
            goto label_82;
        }
        catch(Throwable throwable1) {
        }
        goto label_89;
    label_40:
        if(z3) {
            goto label_53;
        }
        else {
            try {
                ba0 = this.o.a(ej0, 2);
                v1 = et.b();
                dq0.b(s1);
                dq0.c("SUCCESS");
            }
            catch(Throwable unused_ex) {
                try {
                    this.a(dq0, ej0, s2, s3, s1, eg.b);
                    ba0 = l.b() ? this.o.a(ej0, 4) : this.o.a(ej0, 1);
                    v1 = et.b();
                    dq0.d("SUCCESS");
                    eg.a(this.a).a(eg.b);
                    eg0 = eg.a(this.a);
                    v2 = eg.b;
                    goto label_82;
                label_53:
                    ba0 = this.o.a(ej0);
                    v1 = et.b();
                    dq0.d("SUCCESS");
                    eg0 = eg.a(this.a);
                    v2 = eg.b;
                    goto label_82;
                label_59:
                    dq0.a("v4");
                    s4 = eg.a(this.a).a(ej0, eg.a);
                    boolean z4 = TextUtils.isEmpty(s4);
                    goto label_62;
                }
                catch(Throwable throwable1) {
                    goto label_89;
                }
            }
        }
        eg0 = eg.a(this.a);
        v2 = eg.b;
        goto label_82;
    label_62:
        if(z4) {
            goto label_76;
        }
        else {
            try {
                ba0 = this.o.a(ej0, 1);
                v1 = et.b();
                dq0.b(s4);
                dq0.c("SUCCESS");
                eg.a(this.a).a(true, eg.a);
                goto label_79;
            }
            catch(Throwable unused_ex) {
            }
            try {
                this.a(dq0, ej0, s2, s3, s4, eg.a);
                ba0 = this.o.a(ej0, 1);
                v1 = et.b();
                dq0.d("SUCCESS");
                eg.a(this.a).a(eg.a);
                goto label_79;
            label_76:
                ba0 = this.o.a(ej0, 1);
                v1 = et.b();
                dq0.d("SUCCESS");
            label_79:
                eg0 = eg.a(this.a);
                v2 = eg.a;
            label_82:
                eg0.a(true, v2);
                if(this.R != null) {
                    this.R.d();
                }
                goto label_124;
            }
            catch(Throwable throwable1) {
                goto label_89;
            }
        }
        goto label_79;
    label_89:
        et.b();
        dq0.d("FAIL");
        eg.a(this.a).a(false, eg.a);
        en.a(throwable1, "Aps", "getApsLoc req");
        er.a("/mobile/binary", throwable1);
        if(!et.d(this.a)) {
            dq0.f("#0401");
            this.p.append("网络异常，未连接到网络，请连接网络#0401");
        }
        else if(!(throwable1 instanceof j)) {
            dq0.f("#0403," + throwable1.getMessage());
            this.p.append("网络异常,请求异常#0403");
        }
        else if(((j)throwable1).a().contains("网络异常状态码")) {
            dq0.f("#0404");
            StringBuilder stringBuilder1 = this.p;
            stringBuilder1.append("网络异常，状态码错误#0404");
            stringBuilder1.append(((j)throwable1).f());
        }
        else if(((j)throwable1).f() != 23 && Math.abs(et.b() - this.l - this.j.getHttpTimeOut()) >= 500L) {
            dq0.f("#0403," + throwable1.getMessage());
            this.p.append("网络异常,请求异常#0403");
        }
        else {
            dq0.f("#0402");
            this.p.append("网络异常，连接超时#0402");
        }
        dw dw2 = dr.a(4, this.p.toString());
        dw2.h(this.x.toString());
        return dw2;
    label_124:
        dq0.b(v1);
        if(ba0 == null) {
            s5 = "";
        }
        else {
            if(!TextUtils.isEmpty(ba0.c)) {
                this.p.append("#csid:" + ba0.c);
            }
            s5 = ba0.d;
            dw0.h(this.x.toString());
        }
        if(!z) {
            dw dw3 = this.a(dw0, ba0, dq0);
            if(dw3 != null) {
                return dw3;
            }
            byte[] arr_b1 = ec.b(ba0.a);
            if(arr_b1 == null) {
                dw0.setErrorCode(5);
                dq0.f("#0503");
                this.p.append("解密数据失败#0503");
                dw0.setLocationDetail(this.p.toString());
                er.a(s5, 0x805);
                return dw0;
            }
            dw0 = this.g.a(dw0, arr_b1, dq0);
            if(!et.a(dw0)) {
                this.K = dw0.b();
                er.a(s5, (TextUtils.isEmpty(this.K) ? 0x80D : 0x80E));
                dw0.setErrorCode(6);
                dq0.f("#0601");
                StringBuilder stringBuilder3 = this.p;
                StringBuilder stringBuilder4 = new StringBuilder("location faile retype:");
                stringBuilder4.append(dw0.d());
                stringBuilder4.append(" rdesc:");
                if(!TextUtils.isEmpty(this.K)) {
                    s = this.K;
                }
                stringBuilder4.append(s);
                stringBuilder4.append("#0601");
                stringBuilder3.append(stringBuilder4.toString());
                dw0.h(this.x.toString());
                dw0.setLocationDetail(this.p.toString());
                return dw0;
            }
            if(dw0.getErrorCode() == 0 && dw0.getLocationType() == 0) {
                if(!"-5".equals(dw0.d()) && !"1".equals(dw0.d()) && !"2".equals(dw0.d()) && !"14".equals(dw0.d()) && !"24".equals(dw0.d()) && !"-1".equals(dw0.d())) {
                    dw0.setLocationType(6);
                }
                else {
                    dw0.setLocationType(5);
                }
            }
            dw0.setOffset(this.r);
            dw0.a(this.q);
            dw0.f(String.valueOf(this.s));
        }
        dw0.e("new");
        dw0.setLocationDetail(this.p.toString());
        this.F = dw0.a();
        return dw0;
    }

    private StringBuilder a(StringBuilder stringBuilder0) {
    }

    private void a(dq dq0, ej ej0, String s, String s1, String s2, int v) {
        dq0.b(s2);
        dq0.c("FAIL");
        eg.a(this.a).a(false, v);
        ej0.a(s);
        ej0.b(s1);
        if(this.o.a() > 5) {
            ej0.a(5000);
            ej0.b(5000);
        }
    }

    public final dw a(double f, double f1) {
    }

    public final dw a(dq dq0) throws Throwable {
        float f;
        int v1;
        this.c();
        dq0.e("conitue");
        if(this.a == null) {
            dq0.f("#0101");
            this.p.append("context is null#0101");
            return dr.a(1, this.p.toString());
        }
        ++this.J;
        if(this.J == 1) {
            eb eb0 = this.c;
            if(eb0 != null) {
                eb0.a(this.n);
            }
        }
        long v = this.l;
        if(this.O) {
            v1 = et.b() - v >= 800L || (et.a(this.k) ? 1710882769030L - this.k.getTime() : 0L) > 10000L ? 0 : 1;
        }
        else {
            this.O = true;
            v1 = 0;
        }
        if(v1 != 0 && (et.a(this.k))) {
            if((this.t) && (em.b(this.k.getTime()))) {
                this.k.setLocationType(2);
            }
            return this.k;
        }
        dx dx0 = this.B;
        if(dx0 != null) {
            if(this.C) {
                dx0.a();
            }
            else {
                dx0.b();
            }
        }
        try {
            this.c.b((this.j.isOnceLocationLatest()) || !this.j.isOnceLocation());
            this.h = this.c.e();
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "Aps", "getLocation getScanResultsParam");
        }
        try {
            this.d.a(false, this.l());
        }
        catch(Throwable throwable1) {
            en.a(throwable1, "Aps", "getLocation getCgiListParam");
        }
        this.M = this.c(dq0);
        if(TextUtils.isEmpty(this.M)) {
            return dr.a(this.A, this.p.toString());
        }
        this.x = this.a(this.x);
        if(this.c.l()) {
            dw dw0 = dr.a(15, "networkLocation has been mocked!#1502");
            dq0.f("#1502");
            dw0.setMock(true);
            dw0.setTrustedLevel(4);
            return dw0;
        }
        boolean z = this.l == 0L ? true : et.b() - this.l > 20000L;
        dw dw1 = this.e.a(this.d, z, this.k, this.c, this.x, this.M, this.a, false);
        if(et.a(dw1)) {
            dw1.setTrustedLevel(2);
            this.c(dw1);
        }
        else {
            dw1 = this.a(false, true, dq0);
            if(et.a(dw1)) {
                dw1.e("new");
                this.e.a(this.x.toString());
                this.e.a(this.d.d());
                this.c(dw1);
            }
            else {
                dw dw2 = this.e.a(this.d, false, this.k, this.c, this.x, this.M, this.a, true);
                if(et.a(dw2)) {
                    dq0.f("#0001");
                    dw2.setTrustedLevel(2);
                    this.c(dw2);
                    dw1 = dw2;
                }
            }
        }
        try {
            if(this.c != null && dw1 != null) {
                long v2 = eb.b();
                if(v2 <= 15L) {
                    dw1.setTrustedLevel(1);
                }
                else if(v2 <= 120L) {
                    dw1.setTrustedLevel(2);
                }
                else if(v2 <= 600L) {
                    dw1.setTrustedLevel(3);
                }
                else {
                    dw1.setTrustedLevel(4);
                }
            }
        }
        catch(Throwable unused_ex) {
        }
        this.e.a(this.M, this.x, dw1, this.a, true);
        this.x.delete(0, this.x.length());
        if(dw1 != null) {
            if(this.C) {
                dx dx1 = this.B;
                if(dx1 == null) {
                    goto label_107;
                }
                dw1.setAltitude(dx1.f);
                dw1.setBearing(this.B.c());
                f = (float)this.B.d();
            }
            else {
            label_107:
                dw1.setAltitude(0.0);
                f = 0.0f;
                dw1.setBearing(0.0f);
            }
            dw1.setSpeed(f);
        }
        this.c(dw1);
        return this.k;
    }

    public final dw a(dw dw0) {
    }

    public final dw a(boolean z, dq dq0) {
    }

    public final void a() {
    }

    public final void a(Context context0) {
    }

    public final void a(Handler handler0) {
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption0) {
    }

    public final void b() {
    }

    public final void b(Context context0) {
    }

    public final void b(dq dq0) {
    }

    public final void b(dw dw0) {
    }

    private String c(dq dq0) {
    }

    private void c(dw dw0) {
        if(dw0 != null) {
            this.k = dw0;
        }
    }

    public final void c() {
        if(this.p.length() > 0) {
            this.p.delete(0, this.p.length());
        }
    }

    public final void d() {
        try {
            this.a(this.a);
            this.a(this.j);
            dq dq0 = new dq();
            this.b(dq0);
            this.b(this.a(true, true, dq0));
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "Aps", "doFusionLocation");
        }
    }

    public final void e() {
    }

    public final void f() {
    }

    public final dw g() {
    }

    public final void h() {
    }

    public final void i() {
    }

    private void j() {
    }

    private void k() {
        try {
            if(this.i == null) {
                this.i = new a(this);
            }
            if(this.H == null) {
                this.H = new IntentFilter();
                this.H.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                this.H.addAction("android.net.wifi.SCAN_RESULTS");
            }
            this.a.registerReceiver(this.i, this.H);
        }
        catch(Throwable throwable0) {
            en.a(throwable0, "Aps", "initBroadcastListener");
        }
    }

    private boolean l() {
        this.h = this.c.e();
        return this.h == null || this.h.size() <= 0;
    }

    final class com.loc.dr.1 {
        static final int[] a;

        static {
        }
    }

}

