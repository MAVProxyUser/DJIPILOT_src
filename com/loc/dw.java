package com.loc;

import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import org.json.JSONObject;

public final class dw extends AMapLocation {
    protected String d;
    boolean e;
    String f;
    private String g;
    private String h;
    private int i;
    private String j;
    private String k;
    private JSONObject l;
    private String m;
    private String n;
    private String o;

    public dw(String s) {
    }

    public final String a() {
    }

    public final void a(String s) {
    }

    public final void a(JSONObject jSONObject0) {
    }

    public final void a(boolean z) {
        this.e = z;
    }

    public final String b() {
    }

    public final void b(String s) {
    }

    public final void b(JSONObject jSONObject0) {
    }

    public final int c() {
    }

    public final void c(String s) {
        int v;
        if(TextUtils.isEmpty(s)) {
            v = -1;
        }
        else if(s.equals("0")) {
            v = 0;
        }
        else if(s.equals("1")) {
            v = 1;
        }
        else {
            v = -1;
        }
        this.i = v;
        super.setCoordType((this.i == 0 ? "WGS84" : "GCJ02"));
    }

    public final String d() {
    }

    public final void d(String s) {
    }

    public final String e() {
    }

    public final void e(String s) {
    }

    public final JSONObject f() {
    }

    public final void f(String s) {
    }

    public final String g() {
    }

    public final void g(String s) {
        this.d = s;
    }

    public final dw h() {
    }

    public final void h(String s) {
    }

    public final boolean i() {
    }

    public final String j() {
    }

    public final String k() {
    }

    @Override  // com.amap.api.location.AMapLocation
    public final JSONObject toJson(int v) {
    }

    @Override  // com.amap.api.location.AMapLocation
    public final String toStr() {
    }

    @Override  // com.amap.api.location.AMapLocation
    public final String toStr(int v) {
    }
}

