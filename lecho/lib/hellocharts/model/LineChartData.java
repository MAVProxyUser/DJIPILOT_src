package lecho.lib.hellocharts.model;

import java.util.ArrayList;
import java.util.List;

public class LineChartData extends AbstractChartData {
    private float fUz;
    private List iDb;
    public static final float nFS;

    public LineChartData() {
    }

    public LineChartData(List list0) {
    }

    public LineChartData(LineChartData lineChartData0) {
    }

    public float bva() {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void eW(float f) {
    }

    public static LineChartData evI() {
    }

    public List evJ() {
    }

    public LineChartData fa(float f) {
    }

    @Override  // lecho.lib.hellocharts.model.ChartData
    public void finish() {
        for(Object object0: this.iDb) {
            ((Line)object0).finish();
        }
    }

    public LineChartData hk(List list0) {
        if(list0 == null) {
            this.iDb = new ArrayList();
            return this;
        }
        this.iDb = list0;
        return this;
    }
}

