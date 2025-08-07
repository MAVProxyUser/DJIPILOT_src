package com.dji.industry.pandora.uikit.gesture;

import android.content.Context;
import android.view.MotionEvent;

public class TranslateGestureDetector extends BaseGestureDetector {
    public interface OnTranslateGestureListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranslateGestureDetector arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranslateGestureDetector arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranslateGestureDetector arg1);
    }

    public static class SimpleOnTranslateGestureListener implements OnTranslateGestureListener {
        @Override  // com.dji.industry.pandora.uikit.gesture.TranslateGestureDetector$OnTranslateGestureListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranslateGestureDetector translateGestureDetector0) {
        }

        @Override  // com.dji.industry.pandora.uikit.gesture.TranslateGestureDetector$OnTranslateGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranslateGestureDetector translateGestureDetector0) {
        }

        @Override  // com.dji.industry.pandora.uikit.gesture.TranslateGestureDetector$OnTranslateGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TranslateGestureDetector translateGestureDetector0) {
        }
    }

    private final OnTranslateGestureListener chd;

    public TranslateGestureDetector(Context context0, OnTranslateGestureListener translateGestureDetector$OnTranslateGestureListener0) {
        super(context0);
        this.chd = translateGestureDetector$OnTranslateGestureListener0;
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.BaseGestureDetector
    public void HN() {
    }

    public float Ro() {
        return this.cgM.getX() - this.cgL.getX();
    }

    public float Rp() {
        return this.cgM.getY() - this.cgL.getY();
    }

    public float Rq() {
    }

    public float Rr() {
    }

    public MotionEvent Rs() {
        return this.cgM;
    }

    private boolean Wwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.BaseGestureDetector
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.BaseGestureDetector
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MotionEvent motionEvent0) {
    }
}

