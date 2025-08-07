package dji.ui.widget.dashboard;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.ui.R.drawable;
import dji.ui.base.DULVelocityWidget;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.utils.DJIUnitUtil;

public class VerticalVelocityWidget extends DULVelocityWidget {
    private static final String TAG;
    private DJIKey ncw;
    private ImageView ncx;
    private int resource;
    private int visibility;

    public VerticalVelocityWidget(Context context0) {
    }

    public VerticalVelocityWidget(Context context0, AttributeSet attributeSet0) {
    }

    public VerticalVelocityWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULMetricWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
        if(dJIKey0.equals(this.ncw)) {
            this.msU = Math.abs(((Float)object0).floatValue());
            if(((float)(((Float)object0))) == 0.0f) {
                this.visibility = 4;
                return;
            }
            if((((float)(((Float)object0))) < 0.0f)) {
                this.visibility = 0;
                this.resource = drawable.speed_direction_up;
                return;
            }
            this.visibility = 0;
            this.resource = drawable.speed_direction_down;
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.ncw = FlightControllerKey.create("VelocityZ");
        this.Wwwwwwwwwwwwwwwwwww(this.ncw);
    }

    private void dN(float f) {
    }

    @Override  // dji.ui.base.DULMetricWidget
    public String getTitle() {
    }

    @Override  // dji.ui.base.DULMetricWidget
    public String getUnitString() {
        return DJIUnitUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VerticalVelocityWidget.msF).toUpperCase();
    }

    @Override  // dji.ui.base.DULMetricWidget
    public double getValueFromMetricValue() {
        return (double)DJIUnitUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.msU, VerticalVelocityWidget.msF);
    }

    @Override  // dji.ui.base.DULMetricWidget
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.DULVelocityWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

