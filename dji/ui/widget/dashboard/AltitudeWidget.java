package dji.ui.widget.dashboard;

import android.content.Context;
import android.util.AttributeSet;
import dji.keysdk.DJIKey;
import dji.ui.base.DULMetricWidget;
import dji.ui.utils.DJIUnitUtil;

public class AltitudeWidget extends DULMetricWidget {
    private DJIKey nbh;

    public AltitudeWidget(Context context0) {
    }

    public AltitudeWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public AltitudeWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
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
        return (double)DJIUnitUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.msU, AltitudeWidget.msF);
    }
}

