package dji.thirdparty.spinnerwheel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import dji.ui.R.styleable;

public class WheelHorizontalView extends AbstractWheelView {
    private final String LOG_TAG;
    private static int itemID;
    private int itemWidth;
    protected int mSelectionDividerWidth;

    static {
    }

    public WheelHorizontalView(Context context0) {
    }

    public WheelHorizontalView(Context context0, AttributeSet attributeSet0) {
    }

    public WheelHorizontalView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheel
    protected void createItemsLayout() {
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheel
    protected WheelScroller createScroller(ScrollingListener wheelScroller$ScrollingListener0) {
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheel
    protected void doItemsLayout() {
        this.mItemsLayout.layout(0, 0, this.getMeasuredWidth(), this.getMeasuredHeight());
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheelView
    protected void drawItems(Canvas canvas0) {
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheel
    protected int getBaseDimension() {
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheel
    protected int getItemDimension() {
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheel
    protected float getMotionEventPosition(MotionEvent motionEvent0) {
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheelView
    protected void initAttributes(AttributeSet attributeSet0, int v) {
        super.initAttributes(attributeSet0, v);
        TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, styleable.WheelHorizontalView, v, 0);
        this.mSelectionDividerWidth = typedArray0.getDimensionPixelSize(styleable.WheelHorizontalView_selectionDividerWidth, 2);
        typedArray0.recycle();
        this.createItemsLayout();
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheelView
    protected void measureLayout() {
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheelView
    protected void onScrollTouchedUp() {
    }

    public void setSelectionDividerWidth(int v) {
    }

    @Override  // dji.thirdparty.spinnerwheel.AbstractWheelView
    public void setSelectorPaintCoeff(float f) {
    }
}

