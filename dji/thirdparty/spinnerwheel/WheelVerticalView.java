package dji.thirdparty.spinnerwheel;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import dji.ui.R.attr;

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
        this(context0, attributeSet0, attr.abstractWheelViewStyle);
    }

    public WheelVerticalView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private int calculateLayoutWidth(int v, int v1) {
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheel
    protected void createItemsLayout() {
        if(this.mItemsLayout == null) {
            this.mItemsLayout = new LinearLayout(this.getContext());
            this.mItemsLayout.setOrientation(1);
        }
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheel
    protected WheelScroller createScroller(ScrollingListener wheelScroller$ScrollingListener0) {
        return new WheelVerticalScroller(this.getContext(), wheelScroller$ScrollingListener0);
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheel
    protected void doItemsLayout() {
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheelView
    protected void drawItems(Canvas canvas0) {
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheel
    protected int getBaseDimension() {
        return this.getHeight();
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheel
    protected int getItemDimension() {
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheel
    protected float getMotionEventPosition(MotionEvent motionEvent0) {
        return motionEvent0.getY();
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheelView
    protected void initAttributes(AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheelView
    protected void measureLayout() {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheelView
    public void setSelectorPaintCoeff(float f) {
    }
}

