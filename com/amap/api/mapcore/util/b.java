package com.amap.api.mapcore.util;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.maps.model.CustomMapStyleOptions;
import com.amap.api.maps.model.MyTrafficStyle;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.MapConfig;

public class b implements a {
    private IAMapDelegate a;
    private CustomMapStyleOptions b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private int g;
    private Context h;
    private byte[] i;
    private byte[] j;
    private byte[] k;
    private byte[] l;
    private byte[] m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private dg s;
    private dg t;
    private byte[] u;
    private byte[] v;
    private boolean w;
    private MyTrafficStyle x;

    public b(IAMapDelegate iAMapDelegate0, Context context0) {
    }

    private void a(String s, boolean z) {
    }

    public static byte[] a(byte[] arr_b) {
    }

    public void a() {
    }

    public void a(CustomMapStyleOptions customMapStyleOptions0) {
        if(this.b == null) {
            return;
        }
        if(customMapStyleOptions0 == null) {
            return;
        }
        synchronized(this) {
            if(!this.n) {
                this.n = true;
                if(this.b.isEnable()) {
                    this.c = true;
                }
            }
            if(this.b.isEnable() != customMapStyleOptions0.isEnable()) {
                this.b.setEnable(customMapStyleOptions0.isEnable());
                this.c = true;
                eo.b(this.h, customMapStyleOptions0.isEnable());
            }
            if(this.b.isEnable()) {
                if(!TextUtils.equals(this.b.getStyleId(), customMapStyleOptions0.getStyleId())) {
                    this.b.setStyleId(customMapStyleOptions0.getStyleId());
                    String s = this.b.getStyleId();
                    if(!TextUtils.isEmpty(s) && this.a != null && this.a.getMapConfig() != null && (this.a.getMapConfig().isProFunctionAuthEnable())) {
                        if(this.s == null) {
                            this.s = new dg(this.h, this, 1);
                        }
                        this.s.a(s);
                        this.s.b();
                        if(this.t == null) {
                            this.t = new dg(this.h, this, 0);
                        }
                        this.t.a(s);
                        this.t.b();
                    }
                }
                if(!TextUtils.equals(this.b.getStyleDataPath(), customMapStyleOptions0.getStyleDataPath())) {
                    this.b.setStyleDataPath(customMapStyleOptions0.getStyleDataPath());
                    this.d = true;
                }
                if(this.b.getStyleData() != customMapStyleOptions0.getStyleData()) {
                    this.b.setStyleData(customMapStyleOptions0.getStyleData());
                    this.d = true;
                }
                if(!TextUtils.equals(this.b.getStyleTexturePath(), customMapStyleOptions0.getStyleTexturePath())) {
                    this.b.setStyleTexturePath(customMapStyleOptions0.getStyleTexturePath());
                    this.e = true;
                }
                if(this.b.getStyleTextureData() != customMapStyleOptions0.getStyleTextureData()) {
                    this.b.setStyleTextureData(customMapStyleOptions0.getStyleTextureData());
                    this.e = true;
                }
                if(!TextUtils.equals(this.b.getStyleExtraPath(), customMapStyleOptions0.getStyleExtraPath())) {
                    this.b.setStyleExtraPath(customMapStyleOptions0.getStyleExtraPath());
                    this.f = true;
                }
                if(this.b.getStyleExtraData() != customMapStyleOptions0.getStyleExtraData()) {
                    this.b.setStyleExtraData(customMapStyleOptions0.getStyleExtraData());
                    this.f = true;
                }
                eo.a(this.h, true);
            }
            else {
                this.i();
                eo.a(this.h, false);
            }
            return;
        }
    }

    @Override  // com.amap.api.mapcore.util.dg$a
    public void a(byte[] arr_b, int v) {
        if(this.b != null) {
            synchronized(this) {
                if(this.a != null) {
                    MapConfig mapConfig0 = this.a.getMapConfig();
                    if(mapConfig0 != null && (mapConfig0.isProFunctionAuthEnable())) {
                        mapConfig0.setUseProFunction(true);
                        if(v == 1) {
                            this.u = arr_b;
                            this.d = true;
                        }
                        else if(v == 0) {
                            this.v = arr_b;
                            this.f = true;
                        }
                    }
                }
                return;
            }
        }
    }

    private void b(byte[] arr_b) {
    }

    public void b() {
        if(this.b == null) {
            return;
        }
        synchronized(this) {
            if(this.a != null && this.a.getMapConfig() != null && !this.a.getMapConfig().isProFunctionAuthEnable()) {
                this.b.setStyleId(null);
                this.u = null;
                this.v = null;
            }
            this.e = true;
            this.d = true;
            if(this.r) {
                this.f = true;
            }
            this.c = true;
            return;
        }
    }

    private boolean c(byte[] arr_b) {
    }

    public void c() {
    }

    public boolean d() {
    }

    public void e() {
    }

    private void f() {
    }

    private void g() {
    }

    private void h() {
    }

    private void i() {
    }
}

