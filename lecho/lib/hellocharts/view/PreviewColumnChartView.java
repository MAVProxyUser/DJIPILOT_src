package lecho.lib.hellocharts.view;

import android.content.Context;
import android.util.AttributeSet;
import lecho.lib.hellocharts.computator.PreviewChartComputator;
import lecho.lib.hellocharts.gesture.PreviewChartTouchHandler;
import lecho.lib.hellocharts.model.ColumnChartData;
import lecho.lib.hellocharts.renderer.PreviewColumnChartRenderer;

public class PreviewColumnChartView extends ColumnChartView {
    private static final String TAG;
    protected PreviewColumnChartRenderer nJi;

    public PreviewColumnChartView(Context context0) {
    }

    public PreviewColumnChartView(Context context0, AttributeSet attributeSet0) {
    }

    public PreviewColumnChartView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.nIK = new PreviewChartComputator();
        this.nJi = new PreviewColumnChartRenderer(context0, this, this);
        this.nIM = new PreviewChartTouchHandler(context0, this);
        this.setChartRenderer(this.nJi);
        this.setColumnChartData(ColumnChartData.evw());
    }

    @Override  // lecho.lib.hellocharts.view.AbstractChartView
    public boolean canScrollHorizontally(int v) {
    }

    public int getPreviewColor() {
    }

    public void setPreviewColor(int v) {
    }
}

