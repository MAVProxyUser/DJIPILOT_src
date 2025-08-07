package lecho.lib.hellocharts.view;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import lecho.lib.hellocharts.BuildConfig;
import lecho.lib.hellocharts.animation.PieChartRotationAnimator;
import lecho.lib.hellocharts.listener.PieChartOnValueSelectListener;
import lecho.lib.hellocharts.model.ChartData;
import lecho.lib.hellocharts.model.PieChartData;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.model.SliceValue;
import lecho.lib.hellocharts.provider.PieChartDataProvider;
import lecho.lib.hellocharts.renderer.PieChartRenderer;

public class PieChartView extends AbstractChartView implements PieChartDataProvider {
    private static final String TAG;
    protected PieChartData nJe;
    protected PieChartOnValueSelectListener nJf;
    protected PieChartRenderer nJg;
    protected PieChartRotationAnimator nJh;

    public PieChartView(Context context0) {
    }

    public PieChartView(Context context0, AttributeSet attributeSet0) {
    }

    public PieChartView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Illllllllllllllllllllllllll(int v, boolean z) {
    }

    public SliceValue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, SelectedValue selectedValue0) {
    }

    public boolean ewA() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void ewz() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public ChartData getChartData() {
    }

    public int getChartRotation() {
    }

    public float getCircleFillRatio() {
    }

    public RectF getCircleOval() {
    }

    public PieChartOnValueSelectListener getOnValueTouchListener() {
    }

    @Override  // lecho.lib.hellocharts.provider.PieChartDataProvider
    public PieChartData getPieChartData() {
    }

    public void setChartRotationEnabled(boolean z) {
    }

    public void setCircleFillRatio(float f) {
    }

    public void setCircleOval(RectF rectF0) {
    }

    public void setOnValueTouchListener(PieChartOnValueSelectListener pieChartOnValueSelectListener0) {
    }

    @Override  // lecho.lib.hellocharts.provider.PieChartDataProvider
    public void setPieChartData(PieChartData pieChartData0) {
        if(BuildConfig.DEBUG) {
            Log.d("PieChartView", "Setting data for ColumnChartView");
        }
        this.nJe = pieChartData0 == null ? PieChartData.evK() : pieChartData0;
        super.ewx();
    }
}

