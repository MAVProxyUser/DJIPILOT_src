package dji.ui.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

public class DULSegmentedView extends View {
    public interface OnSegmentSelectedListener {
        void Uc(int arg1);
    }

    private static final String TAG;
    private int cjJ;
    private Context context;
    private int count;
    private int defaultHeight;
    private Drawable mvf;
    private Drawable mvg;
    private Drawable mvh;
    private ColorStateList mvi;
    private CharSequence[] mvj;
    private boolean mvk;
    private Paint mvl;
    private int mvm;
    private int mvn;
    private OnSegmentSelectedListener mvo;
    private int textSize;

    static {
    }

    public DULSegmentedView(Context context0) {
    }

    public DULSegmentedView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public DULSegmentedView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private int O00(float f, float f1) {
    }

    public int OO000(float f) {
    }

    public Drawable getDividerDrawable() {
    }

    public OnSegmentSelectedListener getOnSegmentSelectedListener() {
    }

    public CharSequence[] getSegmentStrings() {
    }

    public Drawable getSegmentedControlBgDrawable() {
    }

    public Drawable getSegmentedControlFgDrawable() {
        return this.mvf;
    }

    public int getSelectedIndex() {
    }

    public ColorStateList getTextColorState() {
        return this.mvi;
    }

    public int getTextSize() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        this.mvg.setBounds(0, 0, this.getWidth(), this.getHeight());
        this.mvg.draw(canvas0);
        canvas0.save();
        int v = this.getWidth() / this.count;
        this.mvf.setBounds(0, 0, this.getWidth(), this.getHeight());
        canvas0.clipRect(this.cjJ * v, 0, this.cjJ * v + v, this.getHeight());
        this.mvf.draw(canvas0);
        canvas0.restore();
        canvas0.save();
        int v1 = this.mvm;
        if(v1 != -1 && v1 != this.cjJ) {
            canvas0.clipRect(v1 * v, 0, v1 * v + v, this.getHeight());
            this.mvf.draw(canvas0);
        }
        canvas0.restore();
        if(this.mvj != null) {
            for(int v2 = 0; v2 < this.count; ++v2) {
                if(v2 == this.mvm) {
                    int v3 = this.mvi.getColorForState(View.PRESSED_ENABLED_STATE_SET, 0xFF000000);
                    this.mvl.setColor(v3);
                }
                else if(v2 == this.cjJ) {
                    int v4 = this.mvi.getColorForState(View.ENABLED_SELECTED_STATE_SET, -1);
                    this.mvl.setColor(v4);
                }
                else {
                    this.mvl.setColor(this.mvi.getDefaultColor());
                }
                int v5 = v2 * v;
                Rect rect0 = new Rect();
                this.mvl.getTextBounds(this.mvj[v2].toString(), 0, this.mvj[v2].length(), rect0);
                float f = ((float)(this.getHeight() / 2)) - rect0.exactCenterY();
                canvas0.save();
                canvas0.clipRect(v5, 0, v5 + v, this.getHeight());
                canvas0.drawText(this.mvj[v2].toString(), ((float)(v / 2 + v5)), f, this.mvl);
                canvas0.restore();
            }
        }
        if(this.mvk) {
            for(int v6 = v; v6 < this.count * v; v6 += v) {
                int v7 = this.mvh.getIntrinsicWidth() / 2;
                this.mvh.setBounds(v6 - v7, 0, v7 + v6, this.getHeight());
                this.mvh.draw(canvas0);
            }
        }
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        switch(motionEvent0.getAction()) {
            case 0: {
                this.mvm = this.O00(motionEvent0.getX(), motionEvent0.getY());
                this.invalidate();
                return true;
            }
            case 1: {
                this.mvm = this.O00(motionEvent0.getX(), motionEvent0.getY());
                int v = this.mvm;
                if(v != -1 && v != this.cjJ) {
                    this.cjJ = v;
                    this.mvm = -1;
                    OnSegmentSelectedListener dULSegmentedView$OnSegmentSelectedListener0 = this.mvo;
                    if(dULSegmentedView$OnSegmentSelectedListener0 != null) {
                        dULSegmentedView$OnSegmentSelectedListener0.Uc(this.cjJ);
                    }
                }
                this.invalidate();
                return true;
            }
            case 2: {
                return true;
            }
            case 3: {
                this.mvm = -1;
                this.invalidate();
                return true;
            }
            default: {
                return super.onTouchEvent(motionEvent0);
            }
        }
    }

    public void setDividerDrawable(Drawable drawable0) {
    }

    public void setOnSegmentSelectedListener(OnSegmentSelectedListener dULSegmentedView$OnSegmentSelectedListener0) {
    }

    public void setSegmentStrings(CharSequence[] arr_charSequence) {
    }

    public void setSegmentedControlBgDrawable(Drawable drawable0) {
    }

    public void setSegmentedControlFgDrawable(Drawable drawable0) {
    }

    public void setSelectedIndex(int v) {
    }

    public void setTextColorState(ColorStateList colorStateList0) {
    }

    public void setTextSize(int v) {
    }
}

