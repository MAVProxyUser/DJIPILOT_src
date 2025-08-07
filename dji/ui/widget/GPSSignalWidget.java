package dji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import dji.common.flightcontroller.GPSSignalLevel;
import dji.common.flightcontroller.RTKState;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.model.base.BaseWidgetAppearances;
import java.util.Locale;

public class GPSSignalWidget extends DULFrameLayoutWidget {
    private GPSSignalLevel jFt;
    private RTKState lFv;
    private TextView mVA;
    private DJIKey mVB;
    private DJIKey mVC;
    private DJIKey mVD;
    private DJIKey mVE;
    private DJIKey mVF;
    private boolean mVG;
    private boolean mVH;
    private ImageView mVy;
    private TextView mVz;
    private BaseWidgetAppearances msQ;
    private int satelliteCount;

    public GPSSignalWidget(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mVB = FlightControllerKey.create("GPSSignalLevel");
        this.Wwwwwwwwwwwwwwwwwww(this.mVB);
        this.mVC = FlightControllerKey.createRTKKey("RTKEnabled");
        this.Wwwwwwwwwwwwwwwwwww(this.mVC);
        this.mVD = FlightControllerKey.create("SatelliteCount");
        this.Wwwwwwwwwwwwwwwwwww(this.mVD);
        this.mVE = FlightControllerKey.createRTKKey("RTKState");
        this.Wwwwwwwwwwwwwwwwwww(this.mVE);
        this.mVF = FlightControllerKey.createRTKKey("IsRTKConnected");
        this.Wwwwwwwwwwwwwwwwwww(this.mVF);
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void onGPSSignalStatusChange(GPSSignalLevel gPSSignalLevel0) {
    }

    public void onRTKEnabled() {
    }

    public void onSatelliteNumberChange(int v) {
        if(this.mVG) {
            RTKState rTKState0 = this.lFv;
            if(rTKState0 != null) {
                v = rTKState0.getMobileStation1SatelliteCount();
            }
        }
        this.mVz.setText(String.format(Locale.US, "%d", v));
    }
}

