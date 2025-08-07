package dji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.ImageView;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.internal.LineChartView;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.HistogramWidgetAppearances;

public class HistogramWidget extends DULFrameLayoutWidget implements View.OnClickListener, View.OnTouchListener {
    private static final String TAG;
    private static final boolean ehg;
    private boolean isVisible;
    private int mDeltaX;
    private int mDeltaY;
    private boolean mIsDragging;
    private LineChartView mVI;
    private ImageView mVJ;
    private DJIKey mVK;
    private DJIKey mVL;
    private HistogramWidgetAppearances mVM;
    private static final int mVN;
    private static final int mVO;
    private final float[] mwJ;

    public HistogramWidget(Context context0) {
    }

    public HistogramWidget(Context context0, AttributeSet attributeSet0) {
    }

    public HistogramWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(dJIKey0.equals(this.mVK)) {
            if(this.isVisible) {
                this.setVisibility(0);
                this.mVJ.setVisibility(0);
                this.mVI.show();
                return;
            }
            this.setVisibility(8);
            this.mVJ.setVisibility(8);
            this.mVI.hide();
            return;
        }
        if((dJIKey0.equals(this.mVL)) && (this.isVisible)) {
            this.mVI.setData(this.mwJ);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, Short[] arr_short) {
        if(arr_f == null) {
            return;
        }
        for(int v = 3; v < 61; ++v) {
            arr_f[v - 3] = (float)(((short)arr_short[v]));
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mVK = CameraKey.create("HistogramEnabled", this.keyIndex);
        this.mVL = CameraKey.create("HistogramLightValues", this.keyIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.mVK);
        this.Wwwwwwwwwwwwwwwwwww(this.mVL);
    }

    public int getComponentIndex() {
        return this.keyIndex;
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
    }
}

