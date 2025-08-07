package dji.thirdparty.spinnerwheel;

import android.content.Context;
import android.view.MotionEvent;

public class WheelVerticalScroller extends WheelScroller {
    public WheelVerticalScroller(Context context0, ScrollingListener wheelScroller$ScrollingListener0) {
    }

    @Override  // dji.thirdparty.spinnerwheel.WheelScroller
    protected int getCurrentScrollerPosition() {
    }

    @Override  // dji.thirdparty.spinnerwheel.WheelScroller
    protected int getFinalScrollerPosition() {
    }

    @Override  // dji.thirdparty.spinnerwheel.WheelScroller
    protected float getMotionEventPosition(MotionEvent motionEvent0) {
    }

    @Override  // dji.thirdparty.spinnerwheel.WheelScroller
    protected void scrollerFling(int v, int v1, int v2) {
        this.scroller.fling(0, v, 0, -v2, 0, 0, 0x80000001, 0x7FFFFFFF);
    }

    @Override  // dji.thirdparty.spinnerwheel.WheelScroller
    protected void scrollerStartScroll(int v, int v1) {
    }
}

