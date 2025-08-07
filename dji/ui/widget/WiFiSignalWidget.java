package dji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import dji.common.airlink.WiFiFrequencyBand;
import dji.keysdk.DJIKey;
import dji.ui.R.drawable;
import dji.ui.R.id;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.WifiSignalWidgetAppearances;

public class WiFiSignalWidget extends DULFrameLayoutWidget {
    private WiFiFrequencyBand band;
    private int mWQ;
    private int mYa;
    private ImageView mYb;
    private TextView mYc;
    private WifiSignalWidgetAppearances mYd;
    private DJIKey mYe;
    private DJIKey mYf;

    public WiFiSignalWidget(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        super.initView(context0, attributeSet0, v);
        this.mYb = (ImageView)this.findViewById(id.imageview_signal_icon);
        this.mYb.setImageResource(drawable.ic_topbar_wifi_level_1);
        this.mYc = (TextView)this.findViewById(id.wifi_band);
    }

    public void onWifiSignalChange(int v) {
    }
}

