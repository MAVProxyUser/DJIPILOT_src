package dji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import dji.common.airlink.LightbridgeFrequencyBand;
import dji.common.airlink.OcuSyncFrequencyBand;
import dji.keysdk.AirLinkKey;
import dji.keysdk.DJIKey;
import dji.keysdk.MobileNetworkKey;
import dji.ui.R.drawable;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.VideoSignalWidgetAppearances;

public class VideoSignalWidget extends DULFrameLayoutWidget {
    private TextView mWP;
    private int mWQ;
    private DJIKey mWU;
    private boolean mWX;
    private OcuSyncFrequencyBand mXA;
    private Integer mXB;
    private VideoSignalWidgetAppearances mXC;
    private AirLinkKey mXD;
    private AirLinkKey mXE;
    private AirLinkKey mXF;
    private AirLinkKey mXG;
    private AirLinkKey mXH;
    private ImageView mXx;
    private int mXy;
    private LightbridgeFrequencyBand mXz;

    public VideoSignalWidget(Context context0, AttributeSet attributeSet0) {
    }

    private void Vz(int v) {
        if(v <= 0) {
            this.mXy = drawable.ic_topbar_signal_level_0;
            return;
        }
        if(v > 0 && v <= 20) {
            this.mXy = drawable.ic_topbar_signal_level_1;
            return;
        }
        if(v > 20 && v <= 40) {
            this.mXy = drawable.ic_topbar_signal_level_2;
            return;
        }
        if(v > 40 && v <= 60) {
            this.mXy = drawable.ic_topbar_signal_level_3;
            return;
        }
        if(v > 60 && v <= 80) {
            this.mXy = drawable.ic_topbar_signal_level_4;
            return;
        }
        this.mXy = drawable.ic_topbar_signal_level_5;
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mXD = AirLinkKey.createLightbridgeLinkKey("DownlinkSignalQuality");
        this.mXE = AirLinkKey.createOcuSyncLinkKey("DownlinkSignalQuality");
        this.mXF = AirLinkKey.createLightbridgeLinkKey("FrequencyBand");
        this.mXG = AirLinkKey.createOcuSyncLinkKey("FrequencyBand");
        this.mXH = AirLinkKey.createOcuSyncLinkKey("FrequencyPointIndex");
        this.mWU = MobileNetworkKey.createLinkKey("IsMobileNetworkUsing");
        this.Wwwwwwwwwwwwwwwwwww(this.mXD);
        this.Wwwwwwwwwwwwwwwwwww(this.mXE);
        this.Wwwwwwwwwwwwwwwwwww(this.mXF);
        this.Wwwwwwwwwwwwwwwwwww(this.mXG);
        this.Wwwwwwwwwwwwwwwwwww(this.mXH);
        this.Wwwwwwwwwwwwwwwwwww(this.mWU);
    }

    public void ecU() {
    }

    private void ecV() {
    }

    private String getAutoFrequencyBandStr() {
    }

    private String getLbFrequencyBandStr() {
    }

    private String getOcuFrequencyBandStr() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void onVideoSignalStrengthChange(int v) {
    }
}

