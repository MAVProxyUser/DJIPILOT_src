package lecho.lib.hellocharts.view;

import android.content.Context;
import android.util.AttributeSet;
import lecho.lib.hellocharts.listener.ColumnChartOnValueSelectListener;
import lecho.lib.hellocharts.model.ChartData;
import lecho.lib.hellocharts.model.ColumnChartData;
import lecho.lib.hellocharts.provider.ColumnChartDataProvider;

public class ColumnChartView extends AbstractChartView implements ColumnChartDataProvider {
    private static final String TAG;
    private ColumnChartData nIV;
    private ColumnChartOnValueSelectListener nIW;

    public ColumnChartView(Context context0) {
    }

    public ColumnChartView(Context context0, AttributeSet attributeSet0) {
    }

    public ColumnChartView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void ewz() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public ChartData getChartData() {
        return this.getChartData();
    }

    public ColumnChartData getChartData() {
    }

    @Override  // lecho.lib.hellocharts.provider.ColumnChartDataProvider
    public ColumnChartData getColumnChartData() {
    }

    public ColumnChartOnValueSelectListener getOnValueTouchListener() {
    }

    @Override  // lecho.lib.hellocharts.provider.ColumnChartDataProvider
    public void setColumnChartData(ColumnChartData columnChartData0) {
    }

    public void setOnValueTouchListener(ColumnChartOnValueSelectListener columnChartOnValueSelectListener0) {
    }
}

