package antistatic.spinnerwheel;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import dji.frame.widget.R.attr;

public class WheelHorizontalView extends AbstractWheelView {
    private final String LOG_TAG;
    private static int itemID;
    private int itemWidth;
    protected int mSelectionDividerWidth;

    static {
    }

    public WheelHorizontalView(Context context0) {
        this(context0, null);
    }

    public WheelHorizontalView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, attr.abstractWheelViewStyle);
    }

    public WheelHorizontalView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private int Ooooooooooo(int v, int v1) {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected WheelScroller Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScrollingListener wheelScroller$ScrollingListener0) {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected void createItemsLayout() {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected void doItemsLayout() {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheelView
    protected void drawItems(Canvas canvas0) {
        canvas0.save();
        int v = this.getMeasuredWidth();
        int v1 = this.getMeasuredHeight();
        int v2 = this.getItemDimension();
        this.mSpinBitmap.eraseColor(0);
        Canvas canvas1 = new Canvas(this.mSpinBitmap);
        Canvas canvas2 = new Canvas(this.mSpinBitmap);
        canvas1.translate(((float)(-((this.mCurrentItemIdx - this.mFirstItemIdx) * v2 + (v2 - this.getWidth()) / 2) + this.mScrollingOffset)), ((float)this.mItemsPadding));
        this.mItemsLayout.draw(canvas1);
        this.mSeparatorsBitmap.eraseColor(0);
        Canvas canvas3 = new Canvas(this.mSeparatorsBitmap);
        if(this.mSelectionDivider != null) {
            int v3 = (this.getWidth() - v2 - this.mSelectionDividerWidth) / 2;
            int v4 = this.mSelectionDividerWidth + v3;
            canvas3.save();
            canvas3.clipRect(v3, 0, v4, v1);
            this.mSelectionDivider.setBounds(v3, 0, v4, v1);
            this.mSelectionDivider.draw(canvas3);
            canvas3.restore();
            canvas3.save();
            int v5 = v3 + v2;
            int v6 = v4 + v2;
            canvas3.clipRect(v5, 0, v6, v1);
            this.mSelectionDivider.setBounds(v5, 0, v6, v1);
            this.mSelectionDivider.draw(canvas3);
            canvas3.restore();
        }
        canvas2.drawRect(0.0f, 0.0f, ((float)v), ((float)v1), this.mSelectorWheelPaint);
        canvas3.drawRect(0.0f, 0.0f, ((float)v), ((float)v1), this.mSeparatorsPaint);
        canvas0.drawBitmap(this.mSpinBitmap, 0.0f, 0.0f, null);
        canvas0.drawBitmap(this.mSeparatorsBitmap, 0.0f, 0.0f, null);
        canvas0.restore();
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected int getBaseDimension() {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected int getItemDimension() {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected float getMotionEventPosition(MotionEvent motionEvent0) {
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
    protected void onScrollTouchedUp() {
    }

    public void setSelectionDividerWidth(int v) {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheelView
    public void setSelectorPaintCoeff(float f) {
    }
}

