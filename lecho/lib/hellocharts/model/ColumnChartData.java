package lecho.lib.hellocharts.model;

import java.util.ArrayList;
import java.util.List;

public class ColumnChartData extends AbstractChartData {
    private List columns;
    private float fUz;
    public static final float nFR;
    public static final float nFS;
    private float nFT;
    private boolean nFU;

    public ColumnChartData() {
    }

    public ColumnChartData(List list0) {
    }

    public ColumnChartData(ColumnChartData columnChartData0) {
        super(columnChartData0);
        this.nFT = 0.75f;
        this.fUz = 0.0f;
        this.columns = new ArrayList();
        this.nFU = false;
        this.nFU = columnChartData0.nFU;
        this.nFT = columnChartData0.nFT;
        for(Object object0: columnChartData0.columns) {
            this.columns.add(new Column(((Column)object0)));
        }
    }

    public float bva() {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void eW(float f) {
    }

    public ColumnChartData eY(float f) {
        if((f < 0.0f)) {
            f = 0.0f;
        }
        if((f > 1.0f)) {
            f = 1.0f;
        }
        this.nFT = f;
        return this;
    }

    public ColumnChartData eZ(float f) {
    }

    public static ColumnChartData evw() {
    }

    public List evx() {
        return this.columns;
    }

    public float evy() {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void finish() {
    }

    public ColumnChartData hj(List list0) {
    }

    public boolean sometimesNaive() {
    }

    public ColumnChartData xK(boolean z) {
    }
}

