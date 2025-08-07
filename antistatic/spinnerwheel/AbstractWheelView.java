package antistatic.spinnerwheel;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.ObjectAnimator;

public abstract class AbstractWheelView extends AbstractWheel {
    protected static final int DEF_ITEMS_DIMMED_ALPHA;
    protected static final int DEF_ITEM_OFFSET_PERCENT;
    protected static final int DEF_ITEM_PADDING;
    protected static final int DEF_SELECTION_DIVIDER_ACTIVE_ALPHA;
    protected static final int DEF_SELECTION_DIVIDER_DIMMED_ALPHA;
    protected static final int DEF_SELECTION_DIVIDER_SIZE;
    private final String LOG_TAG;
    protected static final String PROPERTY_SELECTOR_PAINT_COEFF;
    protected static final String PROPERTY_SEPARATORS_PAINT_ALPHA;
    private static int itemID;
    protected Animator mDimSelectorWheelAnimator;
    protected Animator mDimSeparatorsAnimator;
    protected int mItemOffsetPercent;
    protected int mItemsDimmedAlpha;
    protected int mItemsPadding;
    protected Drawable mSelectionDivider;
    protected int mSelectionDividerActiveAlpha;
    protected int mSelectionDividerDimmedAlpha;
    protected Paint mSelectorWheelPaint;
    protected Bitmap mSeparatorsBitmap;
    protected Paint mSeparatorsPaint;
    protected Bitmap mSpinBitmap;

    static {
    }

    public AbstractWheelView(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected abstract void drawItems(Canvas arg1);

    private void fadeSelectorWheel(long v) {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected void initAttributes(AttributeSet attributeSet0, int v) {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected void initData(Context context0) {
        super.initData(context0);
        this.mDimSelectorWheelAnimator = ObjectAnimator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, "selectorPaintCoeff", new float[]{1.0f, 0.5f});
        this.mDimSeparatorsAnimator = ObjectAnimator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, "separatorsPaintAlpha", new int[]{this.mSelectionDividerActiveAlpha, this.mSelectionDividerDimmedAlpha});
        this.mSeparatorsPaint = new Paint();
        this.mSeparatorsPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.mSeparatorsPaint.setAlpha(this.mSelectionDividerDimmedAlpha);
        this.mSelectorWheelPaint = new Paint();
        this.mSelectorWheelPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    private void lightSeparators(long v) {
        this.mDimSeparatorsAnimator.Cccc(v);
        this.mDimSeparatorsAnimator.start();
    }

    protected abstract void measureLayout();

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        if(this.aWC != null && this.aWC.getItemsCount() > 0) {
            if(this.rebuildItems()) {
                this.measureLayout();
            }
            this.doItemsLayout();
            this.drawItems(canvas0);
        }
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected void onScrollFinished() {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected void onScrollTouched() {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected void onScrollTouchedUp() {
    }

    @Override  // antistatic.spinnerwheel.AbstractWheel
    protected void recreateAssets(int v, int v1) {
    }

    public void setSelectionDivider(Drawable drawable0) {
    }

    public abstract void setSelectorPaintCoeff(float arg1);

    public void setSeparatorsPaintAlpha(int v) {
    }
}

