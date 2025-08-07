package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.view.View;
import butterknife.Unbinder;

public class VolumeWidget_ViewBinding implements Unbinder {
    private VolumeWidget dPJ;

    public VolumeWidget_ViewBinding(VolumeWidget volumeWidget0) {
    }

    public VolumeWidget_ViewBinding(VolumeWidget volumeWidget0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        VolumeWidget volumeWidget0 = this.dPJ;
        if(volumeWidget0 != null) {
            this.dPJ = null;
            volumeWidget0.mTvVoltage = null;
            volumeWidget0.mTvVoltageUnit = null;
            volumeWidget0.mTvTemplanture = null;
            volumeWidget0.mTvTemplantureUnit = null;
            volumeWidget0.mTvTotalValuemePercent = null;
            volumeWidget0.mTvBatteryStatus = null;
            volumeWidget0.mTvRecycleTime = null;
            volumeWidget0.mTvBatteryNum = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

