package dji.ui.widget.dashboard;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import dji.common.remotecontroller.GPSData;
import dji.keysdk.DJIKey;
import dji.ui.R.string;
import dji.ui.base.DULMetricWidget;
import dji.ui.utils.DJICalculationUtil;

public class DistanceRCWidget extends DULMetricWidget {
    private double jFu;
    private double jFv;
    private DJIKey nbP;
    private DJIKey nbQ;
    private double ncr;
    private double ncs;
    private DJIKey nct;

    public DistanceRCWidget(Context context0) {
    }

    public DistanceRCWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public DistanceRCWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.jFu = 0.0;
        this.jFv = 0.0;
        this.ncr = 0.0;
        this.ncs = 0.0;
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
        else if((dJIKey0.equals(this.nct)) && ((GPSData)object0) != null) {
            this.ncr = ((GPSData)object0).getLocation().getLatitude();
            this.ncs = ((GPSData)object0).getLocation().getLongitude();
        }
        double f = this.jFu;
        if(f != 0.0) {
            double f1 = this.jFv;
            if(f1 != 0.0) {
                double f2 = this.ncr;
                if(f2 != 0.0) {
                    double f3 = this.ncs;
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
        return this.getResources().getString(string.distance_to_rc_title);
    }

    @Override  // dji.ui.base.DULMetricWidget
    public String getUnitString() {
    }

    @Override  // dji.ui.base.DULMetricWidget
    public double getValueFromMetricValue() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }
}

