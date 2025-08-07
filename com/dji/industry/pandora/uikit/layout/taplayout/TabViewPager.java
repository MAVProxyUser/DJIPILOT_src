package com.dji.industry.pandora.uikit.layout.taplayout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

public class TabViewPager extends ViewPager {
    private boolean chV;

    public TabViewPager(Context context0) {
    }

    public TabViewPager(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // androidx.viewpager.widget.ViewPager
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        return (this.chV) && (super.onInterceptTouchEvent(motionEvent0));
    }

    @Override  // androidx.viewpager.widget.ViewPager
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        return (this.chV) && (super.onTouchEvent(motionEvent0));
    }

    @Override  // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int v, boolean z) {
    }

    public void setPagingEnabled(boolean z) {
        this.chV = z;
    }
}

