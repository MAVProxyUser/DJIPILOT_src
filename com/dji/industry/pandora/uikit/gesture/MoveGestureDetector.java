package com.dji.industry.pandora.uikit.gesture;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;

public class MoveGestureDetector extends BaseGestureDetector {
    public interface OnMoveGestureListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector arg1);
    }

    public static class SimpleOnMoveGestureListener implements OnMoveGestureListener {
        @Override  // com.dji.industry.pandora.uikit.gesture.MoveGestureDetector$OnMoveGestureListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
        }

        @Override  // com.dji.industry.pandora.uikit.gesture.MoveGestureDetector$OnMoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
        }

        @Override  // com.dji.industry.pandora.uikit.gesture.MoveGestureDetector$OnMoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
        }
    }

    private static final PointF cgS;
    private final OnMoveGestureListener cgT;
    private PointF cgU;
    private PointF cgV;
    private PointF cgW;
    private PointF cgX;

    static {
    }

    public MoveGestureDetector(Context context0, OnMoveGestureListener moveGestureDetector$OnMoveGestureListener0) {
        super(context0);
        this.cgW = new PointF();
        this.cgX = new PointF();
        this.cgT = moveGestureDetector$OnMoveGestureListener0;
    }

    public PointF Rl() {
    }

    private PointF Wwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.BaseGestureDetector
    protected void Wwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.BaseGestureDetector
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.BaseGestureDetector
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MotionEvent motionEvent0) {
    }

    public float getFocusX() {
    }

    public float getFocusY() {
        return this.cgW.y;
    }
}

