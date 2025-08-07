package com.amap.api.maps;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View.OnTouchListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;

public class SwipeDismissTouchListener implements View.OnTouchListener {
    public interface DismissCallbacks {
        boolean canDismiss(Object arg1);

        void onDismiss(View arg1, Object arg2);

        void onNotifySwipe();
    }

    public static final int A_HALF;
    public static final int MIN_VIEW_WIDTH;
    public static final int ONE_THIRD;
    private int a;
    private int b;
    private int c;
    private long d;
    private View e;
    private DismissCallbacks f;
    private int g;
    private float h;
    private float i;
    private boolean j;
    private int k;
    private Object l;
    private VelocityTracker m;
    private float n;
    private boolean o;
    private boolean p;

    public SwipeDismissTouchListener(View view0, Object object0, DismissCallbacks swipeDismissTouchListener$DismissCallbacks0) {
    }

    private void a() {

        class com.amap.api.maps.SwipeDismissTouchListener.2 extends AnimatorListenerAdapter {
            final ViewGroup.LayoutParams a;
            final int b;
            final SwipeDismissTouchListener c;

            com.amap.api.maps.SwipeDismissTouchListener.2(SwipeDismissTouchListener swipeDismissTouchListener0, ViewGroup.LayoutParams viewGroup$LayoutParams0, int v) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        }


        class com.amap.api.maps.SwipeDismissTouchListener.3 implements ValueAnimator.AnimatorUpdateListener {
            final ViewGroup.LayoutParams a;
            final SwipeDismissTouchListener b;

            com.amap.api.maps.SwipeDismissTouchListener.3(SwipeDismissTouchListener swipeDismissTouchListener0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
                this.a.height = (int)(((Integer)valueAnimator0.getAnimatedValue()));
                SwipeDismissTouchListener.b(this.b).setLayoutParams(this.a);
            }
        }

    }

    static void a(SwipeDismissTouchListener swipeDismissTouchListener0) {
    }

    static View b(SwipeDismissTouchListener swipeDismissTouchListener0) {
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {

        class com.amap.api.maps.SwipeDismissTouchListener.1 extends AnimatorListenerAdapter {
            final SwipeDismissTouchListener a;

            com.amap.api.maps.SwipeDismissTouchListener.1(SwipeDismissTouchListener swipeDismissTouchListener0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        }

    }
}

