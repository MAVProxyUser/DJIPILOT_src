package dji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.ui.R.id;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.FlightModeWidgetAppearances;

public class FlightModeWidget extends DULFrameLayoutWidget {
    private final String TAG;
    private String flightModeString;
    private FlightModeWidgetAppearances mVk;
    private FlightControllerKey mVl;
    private TextView mrE;

    public FlightModeWidget(Context context0) {
    }

    public FlightModeWidget(Context context0, AttributeSet attributeSet0) {
    }

    public FlightModeWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mVl = FlightControllerKey.create("FlightModeString");
        this.Wwwwwwwwwwwwwwwwwww(this.mVl);
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        super.initView(context0, attributeSet0, v);
        this.mrE = (TextView)this.findViewById(id.textview_flight_mode_string);
        if(this.mrE != null) {
            String s = (String)this.getContext().getResources().getText(0x7F111E06);  // string:string_default_value "N/A"
            this.mrE.setText(s);
        }
    }

    public void onFlyControllerModeChange(String s) {
    }
}

