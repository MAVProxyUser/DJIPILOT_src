package com.mapbox.android.gestures;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;

public abstract class BaseGesture {
    protected final Context context;
    private MotionEvent hWA;
    private long hWB;
    protected Object hWC;
    private final AndroidGesturesManager hWy;
    private MotionEvent hWz;
    protected final WindowManager hjH;
    private boolean isEnabled;

    public BaseGesture(Context context0, AndroidGesturesManager androidGesturesManager0) {
    }

    protected boolean Av(int v) {
    }

    protected abstract boolean Kkkkkkkkkkkkkkkkkkk(MotionEvent arg1);

    private boolean Kkkkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    public MotionEvent Rs() {
        return this.hWz;
    }

    public long cob() {
    }

    public MotionEvent coc() {
    }

    protected void ek(Object object0) {
    }

    public boolean isEnabled() {
    }

    protected boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    protected void removeListener() {
    }

    public void setEnabled(boolean z) {
    }
}

