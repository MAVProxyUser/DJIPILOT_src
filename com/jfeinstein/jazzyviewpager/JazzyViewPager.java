package com.jfeinstein.jazzyviewpager;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.ViewPager.LayoutParams;
import androidx.viewpager.widget.ViewPager;
import java.util.HashMap;

public class JazzyViewPager extends ViewPager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class State extends Enum {
        public static final enum State hVu;
        public static final enum State hVv;
        public static final enum State hVw;
        private static final State[] hVx;

        static {
        }

        private State(String s, int v) {
        }

        public static State valueOf(String s) {
            return (State)Enum.valueOf(State.class, s);
        }

        public static State[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TransitionEffect extends Enum {
        public static final enum TransitionEffect Accordion;
        public static final enum TransitionEffect CubeIn;
        public static final enum TransitionEffect CubeOut;
        public static final enum TransitionEffect FlipHorizontal;
        public static final enum TransitionEffect FlipVertical;
        public static final enum TransitionEffect RotateDown;
        public static final enum TransitionEffect RotateUp;
        public static final enum TransitionEffect Stack;
        public static final enum TransitionEffect Standard;
        public static final enum TransitionEffect Tablet;
        public static final enum TransitionEffect ZoomIn;
        public static final enum TransitionEffect ZoomOut;
        private static final TransitionEffect[] hVy;

        static {
        }

        private TransitionEffect(String s, int v) {
        }

        public static TransitionEffect valueOf(String s) {
        }

        public static TransitionEffect[] values() {
        }
    }

    public static final String TAG;
    private boolean hVc;
    private boolean hVd;
    public static int hVe;
    private TransitionEffect hVf;
    private HashMap hVg;
    private static final float hVh;
    private static final float hVi;
    private static final float hVj;
    private static final boolean hVk;
    private State hVl;
    private int hVm;
    private View hVn;
    private View hVo;
    private float hVp;
    private float hVq;
    private Camera hVr;
    private float[] hVs;
    private Matrix mMatrix;
    private float mScale;
    private boolean oQ;

    static {
    }

    public JazzyViewPager(Context context0) {
    }

    public JazzyViewPager(Context context0, AttributeSet attributeSet0) {
    }

    public View Au(int v) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(View view0, boolean z) {
    }

    protected void Wwwwww(int v, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(View view0, String s) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f, boolean z) {
    }

    protected float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v, int v1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, LayoutParams viewPager$LayoutParams0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, LayoutParams viewPager$LayoutParams0) {
    }

    private boolean aK(float f) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, int v1) {
    }

    private View bR(View view0) {
    }

    private void cnF() {
    }

    private void cnG() {
    }

    public boolean getFadeEnabled() {
    }

    @Override  // androidx.viewpager.widget.ViewPager
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // androidx.viewpager.widget.ViewPager
    public void onPageScrolled(int v, float f, int v1) {
    }

    public void setFadeEnabled(boolean z) {
        this.hVc = z;
    }

    public void setOutlineColor(int v) {
    }

    public void setOutlineEnabled(boolean z) {
        this.hVd = z;
        this.cnF();
    }

    public void setPagingEnabled(boolean z) {
    }

    public void setTransitionEffect(TransitionEffect jazzyViewPager$TransitionEffect0) {
        this.hVf = jazzyViewPager$TransitionEffect0;
    }

    class com.jfeinstein.jazzyviewpager.JazzyViewPager.1 {
        static final int[] hVt;

        static {
        }
    }

}

