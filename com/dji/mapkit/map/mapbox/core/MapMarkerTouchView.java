package com.dji.mapkit.map.mapbox.core;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class MapMarkerTouchView extends RelativeLayout {
    private View.OnTouchListener gZC;

    public MapMarkerTouchView(Context context0) {
    }

    public MapMarkerTouchView(Context context0, AttributeSet attributeSet0) {
    }

    public MapMarkerTouchView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MapMarkerTouchView(Context context0, AttributeSet attributeSet0, int v, int v1, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    public final View.OnTouchListener getTouchListener() {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        View.OnTouchListener view$OnTouchListener0 = this.gZC;
        return view$OnTouchListener0 == null ? super.onTouchEvent(motionEvent0) : view$OnTouchListener0.onTouch(this, motionEvent0);
    }

    public final void setTouchListener(View.OnTouchListener view$OnTouchListener0) {
    }
}

