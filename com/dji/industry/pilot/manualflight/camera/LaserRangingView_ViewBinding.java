package com.dji.industry.pilot.manualflight.camera;

import android.view.View;
import android.widget.ImageView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class LaserRangingView_ViewBinding implements Unbinder {
    private LaserRangingView eYF;

    public LaserRangingView_ViewBinding(LaserRangingView laserRangingView0) {
    }

    public LaserRangingView_ViewBinding(LaserRangingView laserRangingView0, View view0) {
        this.eYF = laserRangingView0;
        laserRangingView0.mImgBg = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A01F5, "field \'mImgBg\'", ImageView.class);  // id:camera_laser_ic
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

