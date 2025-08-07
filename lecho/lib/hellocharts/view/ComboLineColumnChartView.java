package lecho.lib.hellocharts.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import lecho.lib.hellocharts.BuildConfig;
import lecho.lib.hellocharts.listener.ComboLineColumnChartOnValueSelectListener;
import lecho.lib.hellocharts.model.ChartData;
import lecho.lib.hellocharts.model.ColumnChartData;
import lecho.lib.hellocharts.model.ComboLineColumnChartData;
import lecho.lib.hellocharts.model.LineChartData;
import lecho.lib.hellocharts.provider.ColumnChartDataProvider;
import lecho.lib.hellocharts.provider.ComboLineColumnChartDataProvider;
import lecho.lib.hellocharts.provider.LineChartDataProvider;
import lecho.lib.hellocharts.renderer.ColumnChartRenderer;
import lecho.lib.hellocharts.renderer.LineChartRenderer;

public class ComboLineColumnChartView extends AbstractChartView implements ComboLineColumnChartDataProvider {
    class ComboColumnChartDataProvider implements ColumnChartDataProvider {
        final ComboLineColumnChartView nJb;

        private ComboColumnChartDataProvider(ComboLineColumnChartView comboLineColumnChartView0) {
        }

        ComboColumnChartDataProvider(ComboLineColumnChartView comboLineColumnChartView0, lecho.lib.hellocharts.view.ComboLineColumnChartView.1 comboLineColumnChartView$10) {
        }

        @Override  // lecho.lib.hellocharts.provider.ColumnChartDataProvider
        public ColumnChartData getColumnChartData() {
        }

        @Override  // lecho.lib.hellocharts.provider.ColumnChartDataProvider
        public void setColumnChartData(ColumnChartData columnChartData0) {
        }
    }

    class ComboLineChartDataProvider implements LineChartDataProvider {
        final ComboLineColumnChartView nJb;

        private ComboLineChartDataProvider(ComboLineColumnChartView comboLineColumnChartView0) {
        }

        ComboLineChartDataProvider(ComboLineColumnChartView comboLineColumnChartView0, lecho.lib.hellocharts.view.ComboLineColumnChartView.1 comboLineColumnChartView$10) {
        }

        @Override  // lecho.lib.hellocharts.provider.LineChartDataProvider
        public LineChartData getLineChartData() {
        }

        @Override  // lecho.lib.hellocharts.provider.LineChartDataProvider
        public void setLineChartData(LineChartData lineChartData0) {
            this.nJb.nIX.setLineChartData(lineChartData0);
        }
    }

    private static final String TAG;
    protected ComboLineColumnChartData nIX;
    protected ColumnChartDataProvider nIY;
    protected LineChartDataProvider nIZ;
    protected ComboLineColumnChartOnValueSelectListener nJa;

    public ComboLineColumnChartView(Context context0) {
    }

    public ComboLineColumnChartView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public ComboLineColumnChartView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ColumnChartRenderer columnChartRenderer0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, LineChartRenderer lineChartRenderer0) {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public void ewz() {
    }

    @Override  // lecho.lib.hellocharts.view.Chart
    public ChartData getChartData() {
    }

    @Override  // lecho.lib.hellocharts.provider.ComboLineColumnChartDataProvider
    public ComboLineColumnChartData getComboLineColumnChartData() {
    }

    public ComboLineColumnChartOnValueSelectListener getOnValueTouchListener() {
    }

    @Override  // lecho.lib.hellocharts.provider.ComboLineColumnChartDataProvider
    public void setComboLineColumnChartData(ComboLineColumnChartData comboLineColumnChartData0) {
        if(BuildConfig.DEBUG) {
            Log.d("ComboLineColumnChartView", "Setting data for ComboLineColumnChartView");
        }
        this.nIX = comboLineColumnChartData0 == null ? null : comboLineColumnChartData0;
        super.ewx();
    }

    public void setOnValueTouchListener(ComboLineColumnChartOnValueSelectListener comboLineColumnChartOnValueSelectListener0) {
    }

    class lecho.lib.hellocharts.view.ComboLineColumnChartView.1 {
    }

}

