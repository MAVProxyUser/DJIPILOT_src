package com.loc;

import android.text.TextUtils;
import com.amap.api.location.AMapLocation;

public final class dv {
    dw a;
    long b;
    long c;
    int d;
    long e;
    AMapLocation f;
    long g;
    private boolean h;

    public final AMapLocation a(AMapLocation aMapLocation0) {
    }

    public final dw a(dw dw0) {
        dw dw1 = dw0;
        if(et.b() - this.e > 30000L) {
            this.a = dw1;
            this.e = et.b();
            return this.a;
        }
        this.e = et.b();
        if((et.a(this.a)) && (et.a(dw0))) {
            if(dw0.getTime() == this.a.getTime() && ((dw0.getAccuracy() < 300.0f))) {
                return dw1;
            }
            if(dw0.getProvider().equals("gps")) {
                this.b = et.b();
            }
            else if(dw0.c() == this.a.c() && ((dw0.getBuildingId().equals(this.a.getBuildingId())) || (TextUtils.isEmpty(dw0.getBuildingId())))) {
                this.d = dw0.getLocationType();
                float f = et.a(dw1, this.a);
                float f1 = this.a.getAccuracy();
                float f2 = dw0.getAccuracy();
                float f3 = f2 - f1;
                long v = et.b();
                long v1 = v - this.b;
                int v2 = 0;
                int v3 = Float.compare(f1, 299.0f);
                if(v3 > 0 && ((f2 > 299.0f))) {
                    v2 = 1;
                }
                if((f1 > 100.0f || f2 <= 299.0f) && v2 == 0) {
                    if(f2 < 100.0f && v3 > 0) {
                        this.b = v;
                        this.a = dw1;
                        this.c = 0L;
                        return this.a;
                    }
                    if((f2 <= 299.0f)) {
                        this.c = 0L;
                    }
                    if(!(f < 10.0f) || !(((double)f) > 0.1) || !(f2 > 5.0f)) {
                        if(f3 < 300.0f || v1 >= 30000L) {
                            this.b = et.b();
                        }
                        else {
                            dw1 = this.b(this.a);
                        }
                    }
                    else if((f3 >= -300.0f)) {
                        dw1 = this.b(this.a);
                    }
                    else if((f1 / f2 >= 2.0f)) {
                        this.b = v;
                    }
                    else {
                        dw1 = this.b(this.a);
                    }
                }
                else {
                    long v4 = this.c;
                    if(v4 == 0L) {
                        this.c = v;
                        dw1 = this.b(this.a);
                        this.a = dw1;
                        return this.a;
                    }
                    if(v - v4 > 30000L) {
                        this.b = v;
                        this.a = dw1;
                        this.c = 0L;
                        return this.a;
                    }
                    dw1 = this.b(this.a);
                }
            }
            else {
                this.b = et.b();
            }
        }
        else {
            this.b = et.b();
        }
        this.a = dw1;
        return this.a;
    }

    public final void a() {
        this.a = null;
        this.b = 0L;
        this.c = 0L;
        this.f = null;
        this.g = 0L;
    }

    public final void a(boolean z) {
    }

    private dw b(dw dw0) {
    }
}

