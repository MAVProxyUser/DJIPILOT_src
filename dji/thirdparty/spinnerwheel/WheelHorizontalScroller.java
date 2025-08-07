package dji.thirdparty.spinnerwheel;

import android.content.Context;
import android.view.MotionEvent;

public class WheelHorizontalScroller extends WheelScroller {
    public WheelHorizontalScroller(Context context0, ScrollingListener wheelScroller$ScrollingListener0) {
    }

    @Override  // dji.thirdparty.spinnerwheel.WheelScroller
    protected int getCurrentScrollerPosition() {
        return this.scroller.getCurrX();
    }

    @Override  // dji.thirdparty.spinnerwheel.WheelScroller
    protected int getFinalScrollerPosition() {
    }

    @Override  // dji.thirdparty.spinnerwheel.WheelScroller
    protected float getMotionEventPosition(MotionEvent motionEvent0) {
    }

    @Override  // dji.thirdparty.spinnerwheel.WheelScroller
    protected void scrollerFling(int v, int v1, int v2) {
    }

    @Override  // dji.thirdparty.spinnerwheel.WheelScroller
    protected void scrollerStartScroll(int v, int v1) {
    }
}

