package com.mapbox.android.gestures;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MoveGestureDetector extends ProgressiveGesture {
    public interface OnMoveGestureListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector arg1, float arg2, float arg3);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector arg1, float arg2, float arg3);
    }

    public static class SimpleOnMoveGestureListener implements OnMoveGestureListener {
        @Override  // com.mapbox.android.gestures.MoveGestureDetector$OnMoveGestureListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0, float f, float f1) {
        }

        @Override  // com.mapbox.android.gestures.MoveGestureDetector$OnMoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
        }

        @Override  // com.mapbox.android.gestures.MoveGestureDetector$OnMoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0, float f, float f1) {
        }
    }

    private static final int hWS;
    private static final Set hWT;
    private PointF hWU;
    private boolean hWV;
    float hWW;
    float hWX;
    private RectF hWY;
    private float hWZ;
    private final Map hXa;

    static {
    }

    public MoveGestureDetector(Context context0, AndroidGesturesManager androidGesturesManager0) {
    }

    @Override  // com.mapbox.android.gestures.MultiFingerGesture
    protected boolean Av(int v) {
    }

    public void Aw(int v) {
        this.setMoveThreshold(this.context.getResources().getDimension(v));
    }

    public MoveDistancesObject Ax(int v) {
    }

    @Override  // com.mapbox.android.gestures.ProgressiveGesture
    protected boolean Kkkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
        switch(motionEvent0.getActionMasked()) {
            case 1: {
                this.hXa.clear();
                return super.Kkkkkkkkkkkkkkkkkkk(motionEvent0);
            }
            case 3: {
                this.hXa.clear();
                return super.Kkkkkkkkkkkkkkkkkkk(motionEvent0);
            }
            case 0: 
            case 5: {
                this.hWV = true;
                float f = motionEvent0.getX(motionEvent0.getActionIndex());
                float f1 = motionEvent0.getY(motionEvent0.getActionIndex());
                Integer integer0 = motionEvent0.getPointerId(motionEvent0.getActionIndex());
                MoveDistancesObject moveDistancesObject0 = new MoveDistancesObject(f, f1);
                this.hXa.put(integer0, moveDistancesObject0);
                return super.Kkkkkkkkkkkkkkkkkkk(motionEvent0);
            }
            case 6: {
                this.hWV = true;
                Integer integer1 = motionEvent0.getPointerId(motionEvent0.getActionIndex());
                this.hXa.remove(integer1);
                return super.Kkkkkkkkkkkkkkkkkkk(motionEvent0);
            }
            default: {
                return super.Kkkkkkkkkkkkkkkkkkk(motionEvent0);
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    @Override  // com.mapbox.android.gestures.ProgressiveGesture
    protected Set coj() {
    }

    @Override  // com.mapbox.android.gestures.MultiFingerGesture
    protected boolean cok() {
    }

    private void col() {
    }

    boolean com() {
        Iterator iterator0 = this.hXa.values().iterator();
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            int v = Math.abs(((MoveDistancesObject)object0).coh()) >= this.hWZ || Math.abs(((MoveDistancesObject)object0).coi()) >= this.hWZ ? 1 : 0;
            return (this.hWY == null || !this.hWY.contains(this.coF().x, this.coF().y)) && v != 0;
        }
        return false;
    }

    @Override  // com.mapbox.android.gestures.ProgressiveGesture
    protected void con() {
        super.con();
        ((OnMoveGestureListener)this.hWC).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.velocityX, this.velocityY);
    }

    @Override  // com.mapbox.android.gestures.MultiFingerGesture
    protected int coo() {
    }

    public float cop() {
    }

    public RectF coq() {
        return this.hWY;
    }

    public float cor() {
    }

    public float cos() {
    }

    @Override  // com.mapbox.android.gestures.MultiFingerGesture
    protected void reset() {
    }

    public void setMoveThreshold(float f) {
        this.hWZ = f;
    }
}

