package com.guanaj.easyswipemenulibrary;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.widget.Scroller;
import java.util.ArrayList;

public class EasySwipeMenuLayout extends ViewGroup {
    private static final String TAG;
    private float aEq;
    private Scroller aVF;
    private View cX;
    private View gJJ;
    private View gJK;
    private static EasySwipeMenuLayout hUA;
    private static State hUB;
    private float hUC;
    private float hUD;
    State hUE;
    private final ArrayList hUp;
    private int hUq;
    private int hUr;
    private int hUs;
    private ViewGroup.MarginLayoutParams hUt;
    private boolean hUu;
    private PointF hUv;
    private PointF hUw;
    private boolean hUx;
    private boolean hUy;
    private int hUz;

    public EasySwipeMenuLayout(Context context0) {
    }

    public EasySwipeMenuLayout(Context context0, AttributeSet attributeSet0) {
    }

    public EasySwipeMenuLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    private State At(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State state0) {
    }

    public boolean cny() {
        return this.hUx;
    }

    public boolean cnz() {
        return this.hUy;
    }

    @Override  // android.view.View
    public void computeScroll() {
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
        switch(motionEvent0.getAction()) {
            case 0: {
                this.hUu = false;
                if(this.hUv == null) {
                    this.hUv = new PointF();
                }
                this.hUv.set(motionEvent0.getRawX(), motionEvent0.getRawY());
                if(this.hUw == null) {
                    this.hUw = new PointF();
                }
                this.hUw.set(motionEvent0.getRawX(), motionEvent0.getRawY());
                EasySwipeMenuLayout easySwipeMenuLayout0 = EasySwipeMenuLayout.hUA;
                if(easySwipeMenuLayout0 != null) {
                    if(easySwipeMenuLayout0 != this) {
                        easySwipeMenuLayout0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State.CLOSE);
                    }
                    this.getParent().requestDisallowInterceptTouchEvent(true);
                    return super.dispatchTouchEvent(motionEvent0);
                }
                return super.dispatchTouchEvent(motionEvent0);
            }
            case 2: {
                float f = this.hUv.x - motionEvent0.getRawX();
                float f1 = this.hUv.y - motionEvent0.getRawY();
                if(Math.abs(f1) <= ((float)this.hUz) || Math.abs(f1) <= Math.abs(f)) {
                    this.scrollBy(((int)f), 0);
                    if(this.getScrollX() >= 0) {
                        if(this.getScrollX() > 0) {
                            if(!this.hUx || this.gJK == null) {
                                this.scrollTo(0, 0);
                            }
                            else if(this.getScrollX() > this.gJK.getRight() - this.cX.getRight() - this.hUt.rightMargin) {
                                this.scrollTo(this.gJK.getRight() - this.cX.getRight() - this.hUt.rightMargin, 0);
                            }
                        }
                    }
                    else if(!this.hUy || this.gJJ == null) {
                        this.scrollTo(0, 0);
                    }
                    else if(this.getScrollX() < this.gJJ.getLeft()) {
                        this.scrollTo(this.gJJ.getLeft(), 0);
                    }
                    if((Math.abs(f) > ((float)this.hUz))) {
                        this.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    this.hUv.set(motionEvent0.getRawX(), motionEvent0.getRawY());
                    return super.dispatchTouchEvent(motionEvent0);
                }
                return super.dispatchTouchEvent(motionEvent0);
            }
            case 1: 
            case 3: {
                this.hUD = this.hUw.x - motionEvent0.getRawX();
                if((Math.abs(this.hUD) > ((float)this.hUz))) {
                    this.hUu = true;
                }
                this.hUE = this.At(this.getScrollX());
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hUE);
                return super.dispatchTouchEvent(motionEvent0);
            }
            default: {
                return super.dispatchTouchEvent(motionEvent0);
            }
        }
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    public float getFraction() {
    }

    public static State getStateCache() {
        return EasySwipeMenuLayout.hUB;
    }

    public static EasySwipeMenuLayout getViewCache() {
    }

    private boolean isLeftToRight() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        this.setClickable(true);
        int v2 = this.getChildCount();
        int v3 = View.MeasureSpec.getMode(v) != 0x40000000 || View.MeasureSpec.getMode(v1) != 0x40000000 ? 1 : 0;
        this.hUp.clear();
        int v4 = 0;
        int v5 = 0;
        int v7 = 0;
        for(int v6 = 0; v6 < v2; ++v6) {
            View view0 = this.getChildAt(v6);
            if(view0.getVisibility() != 8) {
                this.measureChildWithMargins(view0, v, 0, v1, 0);
                ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
                int v8 = Math.max(v5, view0.getMeasuredWidth() + viewGroup$MarginLayoutParams0.leftMargin + viewGroup$MarginLayoutParams0.rightMargin);
                int v9 = Math.max(v7, view0.getMeasuredHeight() + viewGroup$MarginLayoutParams0.topMargin + viewGroup$MarginLayoutParams0.bottomMargin);
                int v10 = EasySwipeMenuLayout.combineMeasuredStates(v4, view0.getMeasuredState());
                if(v3 != 0 && (viewGroup$MarginLayoutParams0.width == -1 || viewGroup$MarginLayoutParams0.height == -1)) {
                    this.hUp.add(view0);
                }
                v5 = v8;
                v7 = v9;
                v4 = v10;
            }
        }
        int v11 = Math.max(v7, this.getSuggestedMinimumHeight());
        this.setMeasuredDimension(EasySwipeMenuLayout.resolveSizeAndState(Math.max(v5, this.getSuggestedMinimumWidth()), v, v4), EasySwipeMenuLayout.resolveSizeAndState(v11, v1, v4 << 16));
        int v12 = this.hUp.size();
        if(v12 > 1) {
            for(int v13 = 0; v13 < v12; ++v13) {
                View view1 = (View)this.hUp.get(v13);
                ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams1 = (ViewGroup.MarginLayoutParams)view1.getLayoutParams();
                view1.measure((viewGroup$MarginLayoutParams1.width == -1 ? View.MeasureSpec.makeMeasureSpec(Math.max(0, this.getMeasuredWidth() - viewGroup$MarginLayoutParams1.leftMargin - viewGroup$MarginLayoutParams1.rightMargin), 0x40000000) : EasySwipeMenuLayout.getChildMeasureSpec(v, viewGroup$MarginLayoutParams1.leftMargin + viewGroup$MarginLayoutParams1.rightMargin, viewGroup$MarginLayoutParams1.width)), (viewGroup$MarginLayoutParams1.height == -1 ? View.MeasureSpec.makeMeasureSpec(Math.max(0, this.getMeasuredHeight() - viewGroup$MarginLayoutParams1.topMargin - viewGroup$MarginLayoutParams1.bottomMargin), 0x40000000) : EasySwipeMenuLayout.getChildMeasureSpec(v1, viewGroup$MarginLayoutParams1.topMargin + viewGroup$MarginLayoutParams1.bottomMargin, viewGroup$MarginLayoutParams1.height)));
            }
        }
    }

    public void resetStatus() {
    }

    public void setCanLeftSwipe(boolean z) {
    }

    public void setCanRightSwipe(boolean z) {
    }

    public void setFraction(float f) {
        this.aEq = f;
    }
}

