package com.dji.industry.pilot.flightbase.setting.omniperception.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

public class OmniPerceptionMenuViewPager extends ViewPager {
    private boolean bOZ;

    public OmniPerceptionMenuViewPager(Context context0) {
    }

    public OmniPerceptionMenuViewPager(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // androidx.viewpager.widget.ViewPager
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // androidx.viewpager.widget.ViewPager
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public void setScanScroll(boolean z) {
        this.bOZ = z;
    }
}

