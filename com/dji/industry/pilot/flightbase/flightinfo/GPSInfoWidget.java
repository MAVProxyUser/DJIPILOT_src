package com.dji.industry.pilot.flightbase.flightinfo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pandora.utils.PreferencesUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.Location2D;
import dji.common.flightcontroller.GPSSignalLevel;
import dji.keysdk.DJIKey;
import java.util.Locale;

public class GPSInfoWidget extends FrameLayout implements KeyView {
    private KeyPresenter drg;
    private DJIKey dsT;
    private int dyX;
    private GPSSignalLevel dyY;
    private DJIKey dyZ;
    private DJIKey dza;
    private DJIKey dzb;
    private DJIKey dzc;
    private Location2D dzd;
    private boolean dze;
    private double mLatitude;
    private double mLongitude;
    TextView mOsdLocation;
    private boolean mRTKHealthy;

    public GPSInfoWidget(Context context0) {
    }

    public GPSInfoWidget(Context context0, AttributeSet attributeSet0) {
    }

    public GPSInfoWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public GPSInfoWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void E(View view0) {
    }

    protected void OO000000000(Context context0) {
        LayoutInflater.from(context0).inflate(0x7F0D03BC, this);  // layout:widget_gps_info
        ButterKnife.bind(this);
        this.asD();
        int v = 0;
        this.dyX = PreferencesUtil.getInt("pref_key_gps_format_pattern", 0);
        if(this.dyX == 0) {
            this.dyX = 4;
        }
        if(!PreferencesUtil.getBoolean("pref_key_show_gps", true)) {
            v = 8;
        }
        this.setVisibility(v);
        this.setOnClickListener(new -..Lambda.GPSInfoWidget.nsAKs7iiYz6CUQ85o6FXt44UqeY(this));
    }

    protected void asD() {
    }

    private void asH() {
    }

    public void atM() {
        if(this.dyY.value() >= GPSSignalLevel.LEVEL_3.value() && ((this.dzd == null || (this.dzd.Wwwwwwwwwwwwwwwwwww(this.mLatitude, this.mLongitude)) || (this.dze)) && !Double.isNaN(this.mLatitude) && !Double.isNaN(this.mLongitude))) {
            this.dzd = new Location2D(this.mLatitude, this.mLongitude);
            String[] arr_s = ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mLatitude, this.mLongitude, this.dyX, this.mRTKHealthy);
            this.mOsdLocation.setText(String.format(Locale.US, "%s , %s", arr_s[0], arr_s[1]));
        }
    }

    public static void lambda$nsAKs7iiYz6CUQ85o6FXt44UqeY(GPSInfoWidget gPSInfoWidget0, View view0) {
        gPSInfoWidget0.E(view0);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventGPSFormatPatternChanged(Integer integer0) {
    }

    public void onEventGPSShownChanged(Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

