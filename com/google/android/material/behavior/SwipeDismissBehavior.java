package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper.Callback;
import androidx.customview.widget.ViewDragHelper;

public class SwipeDismissBehavior extends Behavior {
    public interface OnDismissListener {
        void onDismiss(View arg1);

        void onDragStateChanged(int arg1);
    }

    class SettleRunnable implements Runnable {
        private final boolean dismiss;
        private final View view;

        SettleRunnable(SwipeDismissBehavior swipeDismissBehavior0, View view0, boolean z) {
        }

        @Override
        public void run() {
        }
    }

    private static final float DEFAULT_ALPHA_END_DISTANCE;
    private static final float DEFAULT_ALPHA_START_DISTANCE;
    private static final float DEFAULT_DRAG_DISMISS_THRESHOLD;
    public static final int STATE_DRAGGING;
    public static final int STATE_IDLE;
    public static final int STATE_SETTLING;
    public static final int SWIPE_DIRECTION_ANY;
    public static final int SWIPE_DIRECTION_END_TO_START;
    public static final int SWIPE_DIRECTION_START_TO_END;
    float alphaEndSwipeDistance;
    float alphaStartSwipeDistance;
    private final Callback dragCallback;
    float dragDismissThreshold;
    private boolean interceptingEvents;
    OnDismissListener listener;
    private float sensitivity;
    private boolean sensitivitySet;
    int swipeDirection;
    ViewDragHelper viewDragHelper;

    public boolean canSwipeDismissView(View view0) {
    }

    static float clamp(float f, float f1, float f2) {
    }

    static int clamp(int v, int v1, int v2) {
    }

    private void ensureViewDragHelper(ViewGroup viewGroup0) {
    }

    static float fraction(float f, float f1, float f2) {
    }

    public int getDragState() {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        ViewDragHelper viewDragHelper0 = this.viewDragHelper;
        if(viewDragHelper0 != null) {
            viewDragHelper0.Wwwwwwwwwwwwwwwwwwwww(motionEvent0);
            return true;
        }
        return false;
    }

    public void setDragDismissDistance(float f) {
        this.dragDismissThreshold = SwipeDismissBehavior.clamp(0.0f, f, 1.0f);
    }

    public void setEndAlphaSwipeDistance(float f) {
    }

    public void setListener(OnDismissListener swipeDismissBehavior$OnDismissListener0) {
    }

    public void setSensitivity(float f) {
    }

    public void setStartAlphaSwipeDistance(float f) {
        this.alphaStartSwipeDistance = SwipeDismissBehavior.clamp(0.0f, f, 1.0f);
    }

    public void setSwipeDirection(int v) {
        this.swipeDirection = v;
    }

    class com.google.android.material.behavior.SwipeDismissBehavior.1 extends Callback {
        private static final int INVALID_POINTER_ID;
        private int activePointerId;
        private int originalCapturedViewLeft;

        com.google.android.material.behavior.SwipeDismissBehavior.1(SwipeDismissBehavior swipeDismissBehavior0) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public int clampViewPositionHorizontal(View view0, int v, int v1) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public int clampViewPositionVertical(View view0, int v, int v1) {
            return view0.getTop();
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public int getViewHorizontalDragRange(View view0) {
            return view0.getWidth();
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public void onViewCaptured(View view0, int v) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public void onViewDragStateChanged(int v) {
            if(SwipeDismissBehavior.this.listener != null) {
                SwipeDismissBehavior.this.listener.onDragStateChanged(v);
            }
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public void onViewPositionChanged(View view0, int v, int v1, int v2, int v3) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public void onViewReleased(View view0, float f, float f1) {
            boolean z;
            int v1;
            this.activePointerId = -1;
            int v = view0.getWidth();
            if(this.shouldDismiss(view0, f)) {
                v1 = view0.getLeft() >= this.originalCapturedViewLeft ? this.originalCapturedViewLeft + v : this.originalCapturedViewLeft - v;
                z = true;
            }
            else {
                v1 = this.originalCapturedViewLeft;
                z = false;
            }
            if(SwipeDismissBehavior.this.viewDragHelper.Illlllllllllllllllllllllllll(v1, view0.getTop())) {
                ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, new SettleRunnable(SwipeDismissBehavior.this, view0, z));
                return;
            }
            if((z) && SwipeDismissBehavior.this.listener != null) {
                SwipeDismissBehavior.this.listener.onDismiss(view0);
            }
        }

        private boolean shouldDismiss(View view0, float f) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public boolean tryCaptureView(View view0, int v) {
        }
    }

}

