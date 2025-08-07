package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

public class MissionViewPager extends ViewPager {
    private boolean fYA;
    private float fYB;
    private float fYC;
    private boolean fYz;

    public MissionViewPager(Context context0) {
        super(context0);
        this.fYz = false;
        this.fYA = false;
    }

    public MissionViewPager(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.fYz = false;
        this.fYA = false;
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    public void scrollTo(int v, int v1) {
    }

    public void setNoLeftScroll(boolean z) {
    }

    public void setNoScroll(boolean z) {
    }
}

