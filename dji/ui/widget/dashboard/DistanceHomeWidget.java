package dji.ui.widget.dashboard;

import android.content.Context;
import android.util.AttributeSet;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.ui.base.DULMetricWidget;
import dji.ui.utils.DJICalculationUtil;

public class DistanceHomeWidget extends DULMetricWidget {
    private double jFu;
    private double jFv;
    private DJIKey nbP;
    private DJIKey nbQ;
    private double nbp;
    private double nbq;
    private FlightControllerKey ncp;
    private FlightControllerKey ncq;

    public DistanceHomeWidget(Context context0) {
    }

    public DistanceHomeWidget(Context context0, AttributeSet attributeSet0) {
    }

    public DistanceHomeWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.jFu = 0.0;
        this.jFv = 0.0;
        this.nbp = 0.0;
        this.nbq = 0.0;
        this.setDecimalFormat("###0.0");
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
        if(dJIKey0.equals(this.nbP)) {
            this.jFu = (double)(((Double)object0));
        }
        else if(dJIKey0.equals(this.nbQ)) {
            this.jFv = (double)(((Double)object0));
        }
        else if(dJIKey0.equals(this.ncp)) {
            this.nbp = (double)(((Double)object0));
        }
        else if(dJIKey0.equals(this.ncq)) {
            this.nbq = (double)(((Double)object0));
        }
        double f = this.jFu;
        if(f != 0.0) {
            double f1 = this.jFv;
            if(f1 != 0.0) {
                double f2 = this.nbp;
                if(f2 != 0.0) {
                    double f3 = this.nbq;
                    if(f3 != 0.0) {
                        this.msU = DJICalculationUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f2, f3, f, f1);
                    }
                }
            }
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.DULMetricWidget
    public String getTitle() {
    }

    @Override  // dji.ui.base.DULMetricWidget
    public String getUnitString() {
    }

    @Override  // dji.ui.base.DULMetricWidget
    public double getValueFromMetricValue() {
    }
}

