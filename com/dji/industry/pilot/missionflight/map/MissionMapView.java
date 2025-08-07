package com.dji.industry.pilot.missionflight.map;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.dji.mapkit.core.MapkitOptions;
import com.dji.mapkit.core.maps.DJIMapView;

public class MissionMapView extends DJIMapView {
    public interface OnInterceptTouchListener {
        boolean onInterceptTouch(MotionEvent arg1);
    }

    private OnInterceptTouchListener fBr;

    public MissionMapView(Activity activity0, MapkitOptions mapkitOptions0) {
    }

    public MissionMapView(Context context0) {
    }

    public MissionMapView(Context context0, AttributeSet attributeSet0) {
    }

    public MissionMapView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
    }

    public void setOnInterceptListener(OnInterceptTouchListener missionMapView$OnInterceptTouchListener0) {
        this.fBr = missionMapView$OnInterceptTouchListener0;
    }
}

