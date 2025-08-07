package dji.thirdparty.spinnerwheel;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import dji.thirdparty.io.reactivex.android.schedulers.AndroidSchedulers;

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
    private Handler animationHandler;
    private Context context;
    private GestureDetector gestureDetector;
    private boolean isScrollingPerformed;
    private int lastScrollPosition;
    private float lastTouchedPosition;
    private ScrollingListener listener;
    protected Scroller scroller;

    public WheelScroller(Context context0, ScrollingListener wheelScroller$ScrollingListener0) {
        this.MESSAGE_SCROLL = 0;
        this.MESSAGE_JUSTIFY = 1;
        this.animationHandler = new Handler(Looper.getMainLooper()) {
            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        };
        this.listener = wheelScroller$ScrollingListener0;
        this.context = context0;
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable(context0) {
            final Context val$context;

            @Override
            public void run() {

                class dji.thirdparty.spinnerwheel.WheelScroller.1.1 extends GestureDetector.SimpleOnGestureListener {
                    dji.thirdparty.spinnerwheel.WheelScroller.1.1(dji.thirdparty.spinnerwheel.WheelScroller.1 wheelScroller$10) {
                    }

                    @Override  // android.view.GestureDetector$SimpleOnGestureListener
                    public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
                    }

                    @Override  // android.view.GestureDetector$SimpleOnGestureListener
                    public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
                        return true;
                    }
                }

            }
        });
    }

    static GestureDetector access$000(WheelScroller wheelScroller0) {
    }

    static GestureDetector access$002(WheelScroller wheelScroller0, GestureDetector gestureDetector0) {
    }

    static int access$100(WheelScroller wheelScroller0) {
        return wheelScroller0.lastScrollPosition;
    }

    static int access$102(WheelScroller wheelScroller0, int v) {
    }

    static void access$200(WheelScroller wheelScroller0, int v) {
    }

    static ScrollingListener access$300(WheelScroller wheelScroller0) {
    }

    static Handler access$400(WheelScroller wheelScroller0) {
    }

    static void access$500(WheelScroller wheelScroller0) {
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
    }

    public void scroll(int v, int v1) {
    }

    protected abstract void scrollerFling(int arg1, int arg2, int arg3);

    protected abstract void scrollerStartScroll(int arg1, int arg2);

    public void setInterpolator(Interpolator interpolator0) {
    }

    private void setNextMessage(int v) {
        this.clearMessages();
        this.animationHandler.sendEmptyMessage(v);
    }

    private void startScrolling() {
        if(!this.isScrollingPerformed) {
            this.isScrollingPerformed = true;
            this.listener.onStarted();
        }
    }

    public void stopScrolling() {
    }
}

