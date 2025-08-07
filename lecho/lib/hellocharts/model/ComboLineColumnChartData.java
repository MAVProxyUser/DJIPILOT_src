package lecho.lib.hellocharts.model;

public class ComboLineColumnChartData extends AbstractChartData {
    private ColumnChartData nFV;
    private LineChartData nFW;

    public ComboLineColumnChartData() {
    }

    public ComboLineColumnChartData(ColumnChartData columnChartData0, LineChartData lineChartData0) {
    }

    public ComboLineColumnChartData(ComboLineColumnChartData comboLineColumnChartData0) {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void eW(float f) {
    }

    public static ComboLineColumnChartData evz() {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void finish() {
    }

    public ColumnChartData getColumnChartData() {
        return this.nFV;
    }

    public LineChartData getLineChartData() {
    }

    public void setColumnChartData(ColumnChartData columnChartData0) {
        if(columnChartData0 == null) {
            this.nFV = new ColumnChartData();
            return;
        }
        this.nFV = columnChartData0;
    }

    public void setLineChartData(LineChartData lineChartData0) {
    }
}

