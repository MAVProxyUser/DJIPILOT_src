package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.view.View;
import android.widget.ImageView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class ThermalMeteringButton_ViewBinding implements Unbinder {
    private ThermalMeteringButton ftu;

    public ThermalMeteringButton_ViewBinding(ThermalMeteringButton thermalMeteringButton0) {
        this(thermalMeteringButton0, thermalMeteringButton0);
    }

    public ThermalMeteringButton_ViewBinding(ThermalMeteringButton thermalMeteringButton0, View view0) {
        this.ftu = thermalMeteringButton0;
        thermalMeteringButton0.mImageView = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A05B0, "field \'mImageView\'", ImageView.class);  // id:image_view
        thermalMeteringButton0.mStateView = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A0E88, "field \'mStateView\'", ImageView.class);  // id:state_view
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

