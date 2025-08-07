package com.amap.api.mapcore.util;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.location.Location;
import android.os.RemoteException;
import com.amap.api.maps.model.Circle;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MyLocationStyle;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;

public class cv {
    public static class a implements TypeEvaluator {
        @Override  // android.animation.TypeEvaluator
        public Object evaluate(float f, Object object0, Object object1) {
        }
    }

    a a;
    ValueAnimator b;
    Animator.AnimatorListener c;
    ValueAnimator.AnimatorUpdateListener d;
    private IAMapDelegate e;
    private Marker f;
    private Circle g;
    private MyLocationStyle h;
    private LatLng i;
    private double j;
    private Context k;
    private aa l;
    private int m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;

    public cv(IAMapDelegate iAMapDelegate0, Context context0) {
        this.h = new MyLocationStyle();
        this.m = 4;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = false;
        this.a = null;
        this.c = new Animator.AnimatorListener() {
            final cv a;

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationCancel(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationRepeat(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationStart(Animator animator0) {
            }
        };
        this.d = new ValueAnimator.AnimatorUpdateListener() {
            final cv a;

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        };
        this.k = context0.getApplicationContext();
        this.e = iAMapDelegate0;
        this.l = new aa(this.k, iAMapDelegate0);
        this.a(4, true);
    }

    private void a(int v, boolean z) {
        this.m = v;
        this.n = false;
        this.p = false;
        this.o = false;
        this.r = false;
        this.s = false;
        switch(this.m) {
            case 1: {
                this.o = true;
                this.p = true;
                this.q = true;
                break;
            }
            case 2: {
                this.o = true;
                this.q = true;
                break;
            }
            case 3: {
                this.o = true;
                this.s = true;
                break;
            }
            case 4: {
                this.o = true;
                this.r = true;
                break;
            }
            case 5: {
                this.r = true;
                break;
            }
            case 7: {
                this.s = true;
            }
        }
        if(!this.r && !this.s) {
            Marker marker0 = this.f;
            if(marker0 != null) {
                marker0.setFlat(false);
            }
            this.i();
            this.h();
            this.g();
            return;
        }
        if(this.s) {
            this.l.a(true);
            if(!z) {
                try {
                    this.e.moveCamera(ah.a(17.0f));
                }
                catch(Throwable throwable0) {
                    throwable0.printStackTrace();
                    this.b(45.0f);
                    goto label_49;
                }
            }
            this.b(45.0f);
        }
        else {
            this.l.a(false);
        }
    label_49:
        this.l.a();
        Marker marker1 = this.f;
        if(marker1 != null) {
            marker1.setFlat(true);
        }
    }

    static void a(cv cv0) {
    }

    private void a(LatLng latLng0) {
    }

    public MyLocationStyle a() {
    }

    public void a(float f) {
    }

    public void a(int v) {
        this.a(v, false);
    }

    public void a(Location location0) {
    }

    public void a(MyLocationStyle myLocationStyle0) {
    }

    public void a(boolean z) {
    }

    static Circle b(cv cv0) {
        return cv0.g;
    }

    private void b(float f) {
    }

    public void b() {
        if(this.m == 3) {
            aa aa0 = this.l;
            if(aa0 != null) {
                aa0.a();
            }
        }
    }

    static Marker c(cv cv0) {
        return cv0.f;
    }

    private void c(float f) {
    }

    public void c() throws RemoteException {
    }

    private void d(float f) {
    }

    public String d() {
        return this.f == null ? null : this.f.getId();
    }

    public String e() throws RemoteException {
    }

    public void f() {
    }

    private void g() {
    }

    private void h() {
        this.b(0.0f);
    }

    private void i() {
    }

    private void j() {
    }

    private void k() {
    }

    private void l() {
    }

    private void m() {
    }
}

