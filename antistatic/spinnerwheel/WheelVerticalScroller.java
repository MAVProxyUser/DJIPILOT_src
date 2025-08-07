package antistatic.spinnerwheel;

import android.content.Context;
import android.view.MotionEvent;

public class WheelVerticalScroller extends WheelScroller {
    public WheelVerticalScroller(Context context0, ScrollingListener wheelScroller$ScrollingListener0) {
    }

    @Override  // antistatic.spinnerwheel.WheelScroller
    protected int getCurrentScrollerPosition() {
        return this.scroller.getCurrY();
    }

    @Override  // antistatic.spinnerwheel.WheelScroller
    protected int getFinalScrollerPosition() {
    }

    @Override  // antistatic.spinnerwheel.WheelScroller
    protected float getMotionEventPosition(MotionEvent motionEvent0) {
    }

    @Override  // antistatic.spinnerwheel.WheelScroller
    protected void scrollerFling(int v, int v1, int v2) {
    }

    @Override  // antistatic.spinnerwheel.WheelScroller
    protected void scrollerStartScroll(int v, int v1) {
        this.scroller.startScroll(0, 0, 0, v, v1);
    }
}

