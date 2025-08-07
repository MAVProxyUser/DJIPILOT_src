package lecho.lib.hellocharts.renderer;

import android.content.Context;
import lecho.lib.hellocharts.provider.ColumnChartDataProvider;
import lecho.lib.hellocharts.provider.LineChartDataProvider;
import lecho.lib.hellocharts.view.Chart;

public class ComboLineColumnChartRenderer extends ComboChartRenderer {
    private ColumnChartRenderer nHQ;
    private LineChartRenderer nHR;

    public ComboLineColumnChartRenderer(Context context0, Chart chart0, ColumnChartDataProvider columnChartDataProvider0, LineChartDataProvider lineChartDataProvider0) {
        this(context0, chart0, new ColumnChartRenderer(context0, chart0, columnChartDataProvider0), new LineChartRenderer(context0, chart0, lineChartDataProvider0));
    }

    public ComboLineColumnChartRenderer(Context context0, Chart chart0, ColumnChartDataProvider columnChartDataProvider0, LineChartRenderer lineChartRenderer0) {
    }

    public ComboLineColumnChartRenderer(Context context0, Chart chart0, ColumnChartRenderer columnChartRenderer0, LineChartDataProvider lineChartDataProvider0) {
        this(context0, chart0, columnChartRenderer0, new LineChartRenderer(context0, chart0, lineChartDataProvider0));
    }

    public ComboLineColumnChartRenderer(Context context0, Chart chart0, ColumnChartRenderer columnChartRenderer0, LineChartRenderer lineChartRenderer0) {
        super(context0, chart0);
        this.nHQ = columnChartRenderer0;
        this.nHR = lineChartRenderer0;
        this.nHO.add(this.nHQ);
        this.nHO.add(this.nHR);
    }
}

