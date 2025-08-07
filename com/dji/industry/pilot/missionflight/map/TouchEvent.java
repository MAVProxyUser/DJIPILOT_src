package com.dji.industry.pilot.missionflight.map;

import android.view.MotionEvent;

public interface TouchEvent {
    boolean onInterceptTouch(MotionEvent arg1);

    boolean onTouchEvent(MotionEvent arg1);
}

