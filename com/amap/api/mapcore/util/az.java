package com.amap.api.mapcore.util;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import java.io.File;

public class az extends OfflineMapCity implements bi, bz {
    public final cd a;
    public final cd b;
    public final cd c;
    public final cd d;
    public final cd e;
    public final cd f;
    public final cd g;
    public final cd h;
    public final cd i;
    public final cd j;
    public final cd k;
    cd l;
    Context m;
    boolean n;
    public static final Parcelable.Creator o;
    private String p;
    private String q;
    private long r;

    static {
    }

    public az(Context context0, int v) {
    }

    public az(Context context0, OfflineMapCity offlineMapCity0) {
    }

    public az(Parcel parcel0) {
    }

    @Override  // com.amap.api.mapcore.util.bz
    public String A() {
    }

    @Override  // com.amap.api.mapcore.util.bt
    public String B() {
    }

    @Override  // com.amap.api.mapcore.util.bt
    public String C() {
    }

    static long a(az az0) {
    }

    static long a(az az0, long v) {
    }

    private void a(File file0, File file1, String s) {

        class com.amap.api.mapcore.util.az.1 implements a {
            final String a;
            final File b;
            final az c;

            com.amap.api.mapcore.util.az.1(String s, File file0) {
                az.this = az0;
                this.a = s;
                this.b = file0;
                super();
            }

            @Override  // com.amap.api.mapcore.util.br$a
            public void a(String s, String s1) {
            }

            @Override  // com.amap.api.mapcore.util.br$a
            public void a(String s, String s1, float f) {
            }

            @Override  // com.amap.api.mapcore.util.br$a
            public void a(String s, String s1, int v) {
            }

            @Override  // com.amap.api.mapcore.util.br$a
            public void b(String s, String s1) {
            }
        }

    }

    public String a() {
    }

    public void a(int v) {
    }

    @Override  // com.amap.api.mapcore.util.bs
    public void a(long v) {
    }

    @Override  // com.amap.api.mapcore.util.ca
    public void a(long v, long v1) {
    }

    @Override  // com.amap.api.mapcore.util.ca
    public void a(com.amap.api.mapcore.util.ca.a ca$a0) {
    }

    public void a(cd cd0) {
    }

    public void a(String s) {
        this.q = s;
    }

    public cd b(int v) {
    }

    @Override  // com.amap.api.mapcore.util.bi
    public String b() {
    }

    @Override  // com.amap.api.mapcore.util.bs
    public void b(String s) {
    }

    public cd c() {
    }

    public void d() {
    }

    @Override  // com.amap.api.maps.offlinemap.OfflineMapCity
    public int describeContents() {
        return 0;
    }

    public void e() {
    }

    public void f() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("CityOperation current State==>");
        stringBuilder0.append(this.c().b());
        if(this.l.equals(this.d)) {
            this.l.d();
            return;
        }
        if(this.l.equals(this.c)) {
            this.l.e();
            return;
        }
        if(!this.l.equals(this.g) && !this.l.equals(this.h)) {
            if(!this.l.equals(this.j) && !this.l.equals(this.i) && !this.l.a(this.k)) {
                this.c().h();
                return;
            }
            this.l.c();
            return;
        }
        this.k();
        this.n = true;
    }

    public void g() {
    }

    public void h() {
    }

    public void i() {
    }

    public void j() {
    }

    public void k() {
    }

    public void l() {
    }

    public void m() {
    }

    @Override  // com.amap.api.mapcore.util.ca
    public void n() {
    }

    @Override  // com.amap.api.mapcore.util.ca
    public void o() {
    }

    @Override  // com.amap.api.mapcore.util.ca
    public void p() {
        this.e();
    }

    @Override  // com.amap.api.mapcore.util.bs
    public void q() {
    }

    @Override  // com.amap.api.mapcore.util.bs
    public void r() {
    }

    @Override  // com.amap.api.mapcore.util.bs
    public void s() {
        this.e();
    }

    protected void t() {
    }

    public String u() {
    }

    public String v() {
        if(TextUtils.isEmpty(this.p)) {
            return null;
        }
        String s = this.u();
        return s.substring(0, s.lastIndexOf(46));
    }

    public boolean w() {
        bx.a();
        return false;
    }

    @Override  // com.amap.api.maps.offlinemap.OfflineMapCity
    public void writeToParcel(Parcel parcel0, int v) {
    }

    public bk x() {
    }

    @Override  // com.amap.api.mapcore.util.bz
    public boolean y() {
    }

    @Override  // com.amap.api.mapcore.util.bz
    public String z() {
    }

    final class com.amap.api.mapcore.util.az.2 implements Parcelable.Creator {
        public az a(Parcel parcel0) {
        }

        public az[] a(int v) {
            return new az[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.a(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }


    class com.amap.api.mapcore.util.az.3 {
        static final int[] a;

        static {
            com.amap.api.mapcore.util.az.3.a = new int[com.amap.api.mapcore.util.ca.a.values().length];
            try {
                com.amap.api.mapcore.util.az.3.a[com.amap.api.mapcore.util.ca.a.a.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amap.api.mapcore.util.az.3.a[com.amap.api.mapcore.util.ca.a.c.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amap.api.mapcore.util.az.3.a[com.amap.api.mapcore.util.ca.a.b.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

