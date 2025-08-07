package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.view.View;
import butterknife.Unbinder;

public class RtkEnabledWidget_ViewBinding implements Unbinder {
    private RtkEnabledWidget euK;

    public RtkEnabledWidget_ViewBinding(RtkEnabledWidget rtkEnabledWidget0) {
        this(rtkEnabledWidget0, rtkEnabledWidget0);
    }

    public RtkEnabledWidget_ViewBinding(RtkEnabledWidget rtkEnabledWidget0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        RtkEnabledWidget rtkEnabledWidget0 = this.euK;
        if(rtkEnabledWidget0 != null) {
            this.euK = null;
            rtkEnabledWidget0.mRTKEnabledSwitchCell = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

