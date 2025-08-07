package antistatic.spinnerwheel;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;

public abstract class WheelScroller {
    public interface ScrollingListener {
        void onFinished();

        void onJustify();

        void onScroll(int arg1);

        void onStarted();

        void onTouch();

        void onTouchUp();
    }

    private final int MESSAGE_JUSTIFY;
    private final int MESSAGE_SCROLL;
    public static final int MIN_DELTA_FOR_SCROLLING;
    private static final int SCROLLING_DURATION;
    private ScrollingListener aWG;
    private Handler animationHandler;
    private Context context;
    private GestureDetector gestureDetector;
    private boolean isScrollingPerformed;
    private int lastScrollPosition;
    private float lastTouchedPosition;
    protected Scroller scroller;

    public WheelScroller(Context context0, ScrollingListener wheelScroller$ScrollingListener0) {
        this.MESSAGE_SCROLL = 0;
        this.MESSAGE_JUSTIFY = 1;
        this.animationHandler = new Handler() {
            final WheelScroller aWH;

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        };
        this.gestureDetector = new GestureDetector(context0, new GestureDetector.SimpleOnGestureListener() {
            final WheelScroller aWH;

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
                return true;
            }
        });
        this.gestureDetector.setIsLongpressEnabled(false);
        this.scroller = new Scroller(context0);
        this.aWG = wheelScroller$ScrollingListener0;
        this.context = context0;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelScroller wheelScroller0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelScroller wheelScroller0) {
    }

    static ScrollingListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelScroller wheelScroller0) {
        return wheelScroller0.aWG;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelScroller wheelScroller0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelScroller wheelScroller0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WheelScroller wheelScroller0, int v) {
    }

    private void clearMessages() {
    }

    protected void finishScrolling() {
    }

    protected abstract int getCurrentScrollerPosition();

    protected abstract int getFinalScrollerPosition();

    protected abstract float getMotionEventPosition(MotionEvent arg1);

    private void justify() {
    }

    public boolean onTouchEvent(MotionEvent motionEvent0) {
        int v = motionEvent0.getAction();
        switch(v) {
            case 0: {
                this.lastTouchedPosition = this.getMotionEventPosition(motionEvent0);
                this.scroller.forceFinished(true);
                this.clearMessages();
                this.aWG.onTouch();
                break;
            }
            case 1: {
                if(this.scroller.isFinished()) {
                    this.aWG.onTouchUp();
                }
                break;
            }
            default: {
                if(v == 2) {
                    int v1 = (int)(this.getMotionEventPosition(motionEvent0) - this.lastTouchedPosition);
                    if(v1 != 0) {
                        this.startScrolling();
                        this.aWG.onScroll(v1);
                        this.lastTouchedPosition = this.getMotionEventPosition(motionEvent0);
                    }
                }
            }
        }
        if(!this.gestureDetector.onTouchEvent(motionEvent0) && motionEvent0.getAction() == 1) {
            this.justify();
        }
        return true;
    }

    public void scroll(int v, int v1) {
        this.scroller.forceFinished(true);
        this.lastScrollPosition = 0;
        if(v1 == 0) {
            v1 = 400;
        }
        this.scrollerStartScroll(v, v1);
        this.setNextMessage(0);
        this.startScrolling();
    }

    protected abstract void scrollerFling(int arg1, int arg2, int arg3);

    protected abstract void scrollerStartScroll(int arg1, int arg2);

    public void setInterpolator(Interpolator interpolator0) {
    }

    private void setNextMessage(int v) {
    }

    private void startScrolling() {
    }

    public void stopScrolling() {
    }
}

