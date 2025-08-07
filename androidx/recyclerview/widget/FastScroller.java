package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;

class FastScroller extends ItemDecoration implements OnItemTouchListener {
    class AnimatorListener extends AnimatorListenerAdapter {
        final FastScroller aCP;
        private boolean jC;

        AnimatorListener(FastScroller fastScroller0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationCancel(Animator animator0) {
            this.jC = true;
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }
    }

    class AnimatorUpdater implements ValueAnimator.AnimatorUpdateListener {
        final FastScroller aCP;

        AnimatorUpdater(FastScroller fastScroller0) {
        }

        @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        }
    }

    private static final int[] EMPTY_STATE_SET;
    private static final int[] PRESSED_STATE_SET;
    private static final int STATE_DRAGGING;
    private static final int STATE_HIDDEN;
    int aCA;
    int aCB;
    float aCC;
    int aCD;
    int aCE;
    float aCF;
    private int aCG;
    private int aCH;
    private boolean aCI;
    private boolean aCJ;
    private final int[] aCK;
    private final int[] aCL;
    final ValueAnimator aCM;
    int aCN;
    private final OnScrollListener aCO;
    private static final int aCe;
    private static final int aCf;
    private static final int aCg;
    private static final int aCh;
    private static final int aCi;
    private static final int aCj;
    private static final int aCk;
    private static final int aCl;
    private static final int aCm;
    private static final int aCn;
    private static final int aCo;
    private static final int aCp;
    private static final int aCq;
    private final int aCr;
    final StateListDrawable aCs;
    final Drawable aCt;
    private final int aCu;
    private final int aCv;
    private final StateListDrawable aCw;
    private final Drawable aCx;
    private final int aCy;
    private final int aCz;
    private int adE;
    private RecyclerView mRecyclerView;
    private int mState;
    private final Runnable ue;
    private final int yC;

    static {
    }

    FastScroller(RecyclerView recyclerView0, StateListDrawable stateListDrawable0, Drawable drawable0, StateListDrawable stateListDrawable1, Drawable drawable1, int v, int v1, int v2) {
    }

    private void Illllllllllllllllllllllll(float f) {
        int[] arr_v = this.ng();
        float f1 = Math.max(arr_v[0], Math.min(arr_v[1], f));
        if((Math.abs(((float)this.aCE) - f1) < 2.0f)) {
            return;
        }
        int v = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aCF, f1, arr_v, this.mRecyclerView.computeHorizontalScrollRange(), this.mRecyclerView.computeHorizontalScrollOffset(), this.aCG);
        if(v != 0) {
            this.mRecyclerView.scrollBy(v, 0);
        }
        this.aCF = f1;
    }

    private void Illlllllllllllllllllllllll(float f) {
    }

    void O000000(int v, int v1) {
    }

    boolean Wwwwwwwwwwwwww(float f, float f1) {
    }

    boolean Wwwwwwwwwwwwwww(float f, float f1) {
        if(this.isLayoutRTL()) {
            if((f <= ((float)(this.aCu / 2)))) {
                return ((f1 >= ((float)(this.aCB - this.aCA / 2)))) && ((f1 <= ((float)(this.aCB + this.aCA / 2))));
            }
        }
        else if((f >= ((float)(this.aCG - this.aCu)))) {
            return ((f1 >= ((float)(this.aCB - this.aCA / 2)))) && ((f1 <= ((float)(this.aCB + this.aCA / 2))));
        }
        return false;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
        int v = this.aCH - this.aCy;
        int v1 = this.aCE - this.aCD / 2;
        this.aCw.setBounds(0, 0, this.aCD, this.aCy);
        this.aCx.setBounds(0, 0, this.aCG, this.aCz);
        canvas0.translate(0.0f, ((float)v));
        this.aCx.draw(canvas0);
        canvas0.translate(((float)v1), 0.0f);
        this.aCw.draw(canvas0);
        canvas0.translate(((float)(-v1)), ((float)(-v)));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemDecoration
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, RecyclerView recyclerView0, State recyclerView$State0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, int[] arr_v, int v, int v1, int v2) {
        int v3 = arr_v[1] - arr_v[0];
        if(v3 == 0) {
            return 0;
        }
        int v4 = v - v2;
        int v5 = (int)((f1 - f) / ((float)v3) * ((float)v4));
        int v6 = v1 + v5;
        return v6 >= v4 || v6 < 0 ? 0 : v5;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) {
        RecyclerView recyclerView1 = this.mRecyclerView;
        if(recyclerView1 == recyclerView0) {
            return;
        }
        if(recyclerView1 != null) {
            this.mX();
        }
        this.mRecyclerView = recyclerView0;
        if(this.mRecyclerView != null) {
            this.mW();
        }
    }

    void aT(int v) {
    }

    private void aU(int v) {
    }

    public void hide() {
    }

    boolean isHidden() {
    }

    private boolean isLayoutRTL() {
    }

    boolean isVisible() {
    }

    private void mW() {
    }

    private void mX() {
    }

    void mY() {
    }

    public boolean mZ() {
        return this.mState == 2;
    }

    private void na() {
    }

    Drawable nb() {
    }

    Drawable nc() {
    }

    Drawable nd() {
    }

    Drawable ne() {
        return this.aCs;
    }

    private int[] nf() {
    }

    private int[] ng() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
    public boolean onInterceptTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
    public void onTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
    }

    void setState(int v) {
    }

    public void show() {
        switch(this.aCN) {
            case 0: {
            label_3:
                this.aCN = 1;
                float[] arr_f = {((float)(((Float)this.aCM.getAnimatedValue()))), 1.0f};
                this.aCM.setFloatValues(arr_f);
                this.aCM.setDuration(500L);
                this.aCM.setStartDelay(0L);
                this.aCM.start();
                return;
            }
            case 3: {
                this.aCM.cancel();
                goto label_3;
            }
            default: {
                return;
            }
        }
    }

    class androidx.recyclerview.widget.FastScroller.1 implements Runnable {
        final FastScroller aCP;

        androidx.recyclerview.widget.FastScroller.1() {
            FastScroller.this = fastScroller0;
            super();
        }

        @Override
        public void run() {
        }
    }


    class androidx.recyclerview.widget.FastScroller.2 extends OnScrollListener {
        final FastScroller aCP;

        androidx.recyclerview.widget.FastScroller.2() {
            FastScroller.this = fastScroller0;
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$OnScrollListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0, int v, int v1) {
        }
    }

}

