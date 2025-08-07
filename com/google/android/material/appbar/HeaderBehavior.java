package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

public abstract class HeaderBehavior extends ViewOffsetBehavior {
    class FlingRunnable implements Runnable {
        private final View layout;
        private final CoordinatorLayout parent;

        FlingRunnable(HeaderBehavior headerBehavior0, CoordinatorLayout coordinatorLayout0, View view0) {
        }

        @Override
        public void run() {
        }
    }

    private static final int INVALID_POINTER;
    private int activePointerId;
    private Runnable flingRunnable;
    private boolean isBeingDragged;
    private int lastMotionY;
    OverScroller scroller;
    private int touchSlop;
    private VelocityTracker velocityTracker;

    public HeaderBehavior() {
    }

    public HeaderBehavior(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.activePointerId = -1;
        this.touchSlop = -1;
    }

    boolean canDragView(View view0) {
        return false;
    }

    private void ensureVelocityTracker() {
        if(this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
    }

    final boolean fling(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, float f) {
    }

    int getMaxDragOffset(View view0) {
    }

    int getScrollRangeForDragFling(View view0) {
    }

    int getTopBottomOffsetForScrollingSibling() {
    }

    void onFlingFinished(CoordinatorLayout coordinatorLayout0, View view0) {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        if(this.touchSlop < 0) {
            this.touchSlop = ViewConfiguration.get(coordinatorLayout0.getContext()).getScaledTouchSlop();
        }
        if(motionEvent0.getAction() == 2 && (this.isBeingDragged)) {
            return true;
        }
        int v = motionEvent0.getActionMasked();
        if(v == 0) {
            this.isBeingDragged = false;
            int v4 = (int)motionEvent0.getX();
            int v5 = (int)motionEvent0.getY();
            if((this.canDragView(view0)) && (coordinatorLayout0.isPointInChildBounds(view0, v4, v5))) {
                this.lastMotionY = v5;
                this.activePointerId = motionEvent0.getPointerId(0);
                this.ensureVelocityTracker();
            }
        }
        else {
            switch(v) {
                case 1: {
                label_8:
                    this.isBeingDragged = false;
                    this.activePointerId = -1;
                    VelocityTracker velocityTracker0 = this.velocityTracker;
                    if(velocityTracker0 != null) {
                        velocityTracker0.recycle();
                        this.velocityTracker = null;
                    }
                    break;
                }
                case 2: {
                    int v1 = this.activePointerId;
                    if(v1 != -1) {
                        int v2 = motionEvent0.findPointerIndex(v1);
                        if(v2 != -1) {
                            int v3 = (int)motionEvent0.getY(v2);
                            if(Math.abs(v3 - this.lastMotionY) > this.touchSlop) {
                                this.isBeingDragged = true;
                                this.lastMotionY = v3;
                            }
                        }
                    }
                    break;
                }
                default: {
                    if(v != 3) {
                        break;
                    }
                    goto label_8;
                }
            }
        }
        VelocityTracker velocityTracker1 = this.velocityTracker;
        if(velocityTracker1 != null) {
            velocityTracker1.addMovement(motionEvent0);
        }
        return this.isBeingDragged;
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
    }

    final int scroll(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, int v2) {
        return this.setHeaderTopBottomOffset(coordinatorLayout0, view0, this.getTopBottomOffsetForScrollingSibling() - v, v1, v2);
    }

    int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout0, View view0, int v) {
    }

    int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, int v2) {
    }
}

