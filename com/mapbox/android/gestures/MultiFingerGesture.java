package com.mapbox.android.gestures;

import android.content.Context;
import android.graphics.PointF;
import android.os.Build.VERSION;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;

public abstract class MultiFingerGesture extends BaseGesture {
    private DisplayMetrics bwR;
    private static final float cgQ;
    private static final int hXh;
    private final float hXi;
    private float hXj;
    private final PermittedActionsGuard hXk;
    final List hXl;
    final HashMap hXm;
    private PointF hXn;

    public MultiFingerGesture(Context context0, AndroidGesturesManager androidGesturesManager0) {
        super(context0, androidGesturesManager0);
        this.hXk = new PermittedActionsGuard();
        this.hXl = new ArrayList();
        this.hXm = new HashMap();
        this.hXn = new PointF();
        this.hXi = (float)ViewConfiguration.get(context0).getScaledEdgeSlop();
        this.coz();
    }

    @Override  // com.mapbox.android.gestures.BaseGesture
    protected boolean Av(int v) {
    }

    public void Ay(int v) {
    }

    private boolean Kkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    private void Kkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    @Override  // com.mapbox.android.gestures.BaseGesture
    protected boolean Kkkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    public void aL(float f) {
    }

    public float aO(int v, int v1) {
        if(this.aU(v, v1)) {
            PointerDistancePair pointerDistancePair0 = new PointerDistancePair(((Integer)this.hXl.get(v)), ((Integer)this.hXl.get(v1)));
            return ((MultiFingerDistancesObject)this.hXm.get(pointerDistancePair0)).coy();
        }
        throw new NoSuchElementException("There is no such pair of pointers!");
    }

    public float aP(int v, int v1) {
    }

    public float aQ(int v, int v1) {
    }

    public float aR(int v, int v1) {
    }

    public float aS(int v, int v1) {
    }

    public float aT(int v, int v1) {
    }

    private boolean aU(int v, int v1) {
    }

    boolean coA() {
        return this.Rs().getPressure() / this.coc().getPressure() > 0.67f;
    }

    private boolean coB() {
    }

    protected boolean coC() {
        float f = ((float)this.bwR.widthPixels) - this.hXi;
        float f1 = this.hXi;
        float f2 = ((float)this.bwR.heightPixels) - f1;
        for(Object object0: this.hXl) {
            int v = this.Rs().findPointerIndex(((Integer)object0).intValue());
            float f3 = Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.Rs(), v);
            float f4 = Utils.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.Rs(), v);
            if((f3 < f1 || f4 < f1 || f3 > f || f4 > f2 ? 1 : 0) == 0) {
                continue;
            }
            return true;
        }
        return this.coB();
    }

    private void coD() {
        this.hXm.clear();
        for(int v = 0; v < this.hXl.size() - 1; ++v) {
            for(int v1 = v + 1; v1 < this.hXl.size(); ++v1) {
                int v2 = (int)(((Integer)this.hXl.get(v)));
                int v3 = (int)(((Integer)this.hXl.get(v1)));
                float f = this.coc().getX(this.coc().findPointerIndex(v2));
                float f1 = this.coc().getY(this.coc().findPointerIndex(v2));
                float f2 = this.coc().getX(this.coc().findPointerIndex(v3));
                float f3 = this.coc().getY(this.coc().findPointerIndex(v3)) - f1;
                float f4 = this.Rs().getX(this.Rs().findPointerIndex(v2));
                float f5 = this.Rs().getY(this.Rs().findPointerIndex(v2));
                MultiFingerDistancesObject multiFingerDistancesObject0 = new MultiFingerDistancesObject(f2 - f, f3, this.Rs().getX(this.Rs().findPointerIndex(v3)) - f4, this.Rs().getY(this.Rs().findPointerIndex(v3)) - f5);
                this.hXm.put(new PointerDistancePair(v2, v3), multiFingerDistancesObject0);
            }
        }
    }

    public int coE() {
    }

    public PointF coF() {
        return this.hXn;
    }

    public float coG() {
        return this.hXj;
    }

    protected boolean cok() {
        return false;
    }

    protected int coo() {
        return 2;
    }

    private void coz() {
        if(this.hjH != null) {
            this.bwR = new DisplayMetrics();
            Display display0 = this.hjH.getDefaultDisplay();
            if(Build.VERSION.SDK_INT >= 17) {
                display0.getRealMetrics(this.bwR);
                return;
            }
            display0.getMetrics(this.bwR);
            return;
        }
        this.bwR = this.context.getResources().getDisplayMetrics();
    }

    protected void reset() {
    }
}

