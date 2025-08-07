package com.dji.industry.pilot.view;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import com.dji.industry.pandora.utils.Size;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import java.util.List;

public class SwappableLayout extends FrameLayout implements Animator.AnimatorListener {
    public static abstract class Behavior {
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, ViewState swappableLayout$ViewState0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, ViewState swappableLayout$ViewState0) {
            return false;
        }

        public boolean aM(View view0) {
            return false;
        }
    }

    public interface OnInterceptTouchListener {
        boolean onInterceptTouch(MotionEvent arg1);
    }

    public static class RecycleSwapView {
        private View gJJ;
        private View gJK;

        public RecycleSwapView(View view0, View view1) {
        }

        public View bPR() {
            return this.gJJ;
        }

        public View bPS() {
        }
    }

    public interface SwapListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ViewState extends Enum {
        public static final enum ViewState Maximal;
        public static final enum ViewState Medium;
        public static final enum ViewState Minimal;
        private static final ViewState[] gJL;

        static {
        }

        private ViewState(String s, int v) {
        }

        public static ViewState valueOf(String s) {
        }

        public static ViewState[] values() {
        }
    }

    private static final int aOG;
    private boolean dEl;
    private Size gJA;
    private FrameLayout.LayoutParams gJB;
    private List gJC;
    private int gJD;
    private OnInterceptTouchListener gJE;
    private View gJx;
    private View gJy;
    private Behavior gJz;

    public SwappableLayout(Context context0) {
    }

    public SwappableLayout(Context context0, AttributeSet attributeSet0) {
    }

    public SwappableLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    public SwappableLayout(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public void Illlllllllllllllllllllllllll(View view0, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, ViewState swappableLayout$ViewState0) {
        if((this.isAttachedToWindow()) && ((view0 instanceof SwapListener))) {
            ((SwapListener)view0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(swappableLayout$ViewState0);
            if(this.gJz != null && (this.gJz.aM(view0))) {
                this.gJz.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, swappableLayout$ViewState0);
            }
        }
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, ViewState swappableLayout$ViewState0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwappableLayout swappableLayout0, View view0) {
    }

    static FrameLayout.LayoutParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwappableLayout swappableLayout0) {
        return swappableLayout0.gJB;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, long v) {

        class com.dji.industry.pilot.view.SwappableLayout.2 extends AnimatorListenerAdapter {
            final SwappableLayout gJH;
            final View gJI;

            com.dji.industry.pilot.view.SwappableLayout.2(SwappableLayout swappableLayout0, View view0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, int v) {

        class com.dji.industry.pilot.view.SwappableLayout.1 extends AnimatorListenerAdapter {
            final View gJF;
            final View gJG;
            final SwappableLayout gJH;

            com.dji.industry.pilot.view.SwappableLayout.1(SwappableLayout swappableLayout0, View view0, View view1) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1) {
            }

            public static void lambda$trvn-AjRYN1MEfXAR_1rA7gEp_I(com.dji.industry.pilot.view.SwappableLayout.1 swappableLayout$10, View view0, View view1) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
                this.gJH.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gJF, ViewState.Maximal);
                View view0 = SwappableLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gJH);
                this.gJH.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, ViewState.Medium);
                this.gJH.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gJG, ViewState.Medium);
            }
        }

    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwappableLayout swappableLayout0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwappableLayout swappableLayout0, View view0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwappableLayout swappableLayout0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, long v) {
        if(view0 == this.gJy) {
            return;
        }
        this.gJx = view0;
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
        this.gJB.width = frameLayout$LayoutParams0.width;
        this.gJB.height = frameLayout$LayoutParams0.height;
        this.gJB.gravity = frameLayout$LayoutParams0.gravity;
        int v1 = Long.compare(v, 0L);
        if(v1 > 0) {
            this.gJx.setScaleX(((float)frameLayout$LayoutParams0.width) / ((float)this.gJy.getWidth()));
            this.gJx.setScaleY(((float)frameLayout$LayoutParams0.height) / ((float)this.gJy.getHeight()));
        }
        FrameLayout.LayoutParams frameLayout$LayoutParams1 = (FrameLayout.LayoutParams)this.gJy.getLayoutParams();
        frameLayout$LayoutParams0.width = this.getWidth();
        frameLayout$LayoutParams0.height = this.getHeight();
        frameLayout$LayoutParams0.gravity = frameLayout$LayoutParams1.gravity;
        this.gJx.setLayoutParams(frameLayout$LayoutParams0);
        if(v1 > 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gJx, frameLayout$LayoutParams0.width, frameLayout$LayoutParams0.height, this.gJB.gravity);
        }
        this.bPQ();
        this.gJx.animate().scaleX(1.0f).scaleY(1.0f).setListener(this).setDuration(v).start();
    }

    private void bL(View view0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, 300L);
    }

    private void bM(View view0) {

        class com.dji.industry.pilot.view.SwappableLayout.3 extends AnimatorListenerAdapter {
            final SwappableLayout gJH;
            final View gJI;

            com.dji.industry.pilot.view.SwappableLayout.3(SwappableLayout swappableLayout0, View view0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    private void bPO() {
    }

    public boolean bPP() {
    }

    private void bPQ() {
    }

    private void bju() {
        this.bringChildToFront(this.gJy);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gJx, ViewState.Maximal);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gJy, ViewState.Medium);
        this.gJy = this.gJx;
        this.gJx = null;
        this.dEl = false;
    }

    public View getCurrentView() {
    }

    private Size getMediumSize() {
    }

    public static void lambda$NlCLiq25zFie16_B-S8vMihBEoU(SwappableLayout swappableLayout0) {
        swappableLayout0.bju();
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationCancel(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationRepeat(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventRequestMaximal(View view0) {
    }

    public void onEventRequestMaximalImmediately(View view0) {
    }

    @Subscribe(tags = {@Tag("view_state_request_medium")}, thread = EventThread.MAIN_THREAD)
    public void onEventRequestMedium(View view0) {
        if(!this.dEl && view0 != null && ((ViewState)view0.getTag(0x7F0A0F0A)) != ViewState.Medium) {  // id:tag_view_state
            this.dEl = true;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, 80L);
        }
    }

    public void onEventRequestMediumImmediately(View view0) {
    }

    public void onEventRequestMinimal(View view0) {
    }

    public void onEventRequestRecycleSwapMaximalFromRight(RecycleSwapView swappableLayout$RecycleSwapView0) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    public void setBehavior(Behavior swappableLayout$Behavior0) {
    }

    public void setDefaultMaximalView(View view0) {
    }

    public void setMaximalDisplayPanel(View view0) {
    }

    public void setOnInterceptTwoFingerListener(OnInterceptTouchListener swappableLayout$OnInterceptTouchListener0) {
        this.gJE = swappableLayout$OnInterceptTouchListener0;
    }
}

