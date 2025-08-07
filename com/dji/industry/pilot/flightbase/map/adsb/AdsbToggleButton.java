package com.dji.industry.pilot.flightbase.map.adsb;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton;
import com.dji.industry.pandora.utils.CollectionUtil;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.flightcontroller.adsb.AirSenseAirplaneState;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;

public class AdsbToggleButton extends CheckableImageButton implements KeyView {
    private static final String TAG;
    private AirSenseAirplaneState[] cKT;
    private DJIKey dHi;
    private DJIKey dHj;
    private KeyPresenter drg;
    private boolean duD;

    public AdsbToggleButton(Context context0) {
        this(context0, null);
    }

    public AdsbToggleButton(Context context0, AttributeSet attributeSet0) {
    }

    public AdsbToggleButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CheckableImageButton checkableImageButton0, boolean z, boolean z1) {
    }

    private void initialize() {
        this.setVisibility(8);
        this.setOnCheckedChangeListener(-..Lambda.AdsbToggleButton.ZHhIg_jpOULHcWU0xq3P52lVKHs.INSTANCE);
        this.setChecked(true);
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dHi = FlightControllerKey.create("AirSenseSystemConnected");
        this.dHj = FlightControllerKey.create("AirSenseAirplaneStates");
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dHi);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dHj);
    }

    public static void lambda$ZHhIg_jpOULHcWU0xq3P52lVKHs(CheckableImageButton checkableImageButton0, boolean z, boolean z1) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(this.dHi.equals(dJIKey0)) {
            this.duD = ((Boolean)object0).booleanValue();
            return;
        }
        if(this.dHj.equals(dJIKey0)) {
            this.cKT = (AirSenseAirplaneState[])object0;
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if((this.duD) && (CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwww(this.cKT))) {
            this.setVisibility(0);
            return;
        }
        this.setVisibility(8);
    }
}

