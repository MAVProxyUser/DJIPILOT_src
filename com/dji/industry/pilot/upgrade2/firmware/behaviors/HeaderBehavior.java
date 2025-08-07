package com.dji.industry.pilot.upgrade2.firmware.behaviors;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout.Behavior;
import com.google.android.material.appbar.AppBarLayout;

public class HeaderBehavior extends Behavior {
    private Rect aNW;
    private View.OnTouchListener fug;
    private boolean mEnable;

    public HeaderBehavior() {
        this.aNW = new Rect();
        this.mEnable = true;
    }

    public HeaderBehavior(Context context0, AttributeSet attributeSet0) {
    }

    boolean Kkk(View view0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, MotionEvent motionEvent0) {
        View.OnTouchListener view$OnTouchListener0 = this.fug;
        if(view$OnTouchListener0 != null) {
            view$OnTouchListener0.onTouch(appBarLayout0, motionEvent0);
        }
        return (this.mEnable) && (super.onTouchEvent(coordinatorLayout0, appBarLayout0, motionEvent0));
    }

    View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, MotionEvent motionEvent0) {
    }

    @Override  // com.google.android.material.appbar.HeaderBehavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
    }

    @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int[] arr_v, int v2) {
    }

    @Override  // com.google.android.material.appbar.AppBarLayout$Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v, int v1, int[] arr_v, int v2) {
    }

    @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
    public void onNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int v2, int v3, int v4) {
    }

    @Override  // com.google.android.material.appbar.AppBarLayout$Behavior
    public void onNestedScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v, int v1, int v2, int v3, int v4) {
        if(!this.Kkk(view0, v3) && (this.mEnable)) {
            super.onNestedScroll(coordinatorLayout0, appBarLayout0, view0, v, v1, v2, v3, v4);
        }
    }

    @Override  // com.google.android.material.appbar.HeaderBehavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
    }

    public void setEnable(boolean z) {
    }

    public void setOnTouchListener(View.OnTouchListener view$OnTouchListener0) {
    }
}

