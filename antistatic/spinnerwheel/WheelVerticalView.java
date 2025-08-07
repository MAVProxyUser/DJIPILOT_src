package antistatic.spinnerwheel;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;

public class WheelVerticalView extends AbstractWheelView {
    private final String LOG_TAG;
    private static int itemID;
    private int mItemHeight;
    protected int mSelectionDividerHeight;

    static {
    }

    public WheelVerticalView(Context context0) {
    }

    public WheelVerticalView(Context context0, AttributeSet attributeSet0) {
    }

    public WheelVerticalView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        int v1 = WheelVerticalView.itemID + 1;
        WheelVerticalView.itemID = v1;
        this.LOG_TAG = WheelVerticalView.class.getName() + " #" + v1;
        this.mItemHeight = 0;
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected WheelScroller Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScrollingListener wheelScroller$ScrollingListener0) {
    }

    private int calculateLayoutWidth(int v, int v1) {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected void createItemsLayout() {
        if(this.mItemsLayout == null) {
            this.mItemsLayout = new LinearLayout(this.getContext());
            this.mItemsLayout.setOrientation(1);
        }
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected void doItemsLayout() {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheelView
    protected void drawItems(Canvas canvas0) {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected int getBaseDimension() {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected int getItemDimension() {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected float getMotionEventPosition(MotionEvent motionEvent0) {
        return motionEvent0.getY();
    }

    @Override  // antistatic.spinnerwheel.AbstractWheelView
    protected void initAttributes(AttributeSet attributeSet0, int v) {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheelView
    protected void measureLayout() {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheelView
    public void setSelectorPaintCoeff(float f) {
    }
}

