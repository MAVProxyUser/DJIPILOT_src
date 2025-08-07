package com.dji.industry.pilot.flightbase.setting.flyc.items;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class CompassStatusWidget_ViewBinding implements Unbinder {
    private CompassStatusWidget dUl;
    private View dUm;

    public CompassStatusWidget_ViewBinding(CompassStatusWidget compassStatusWidget0) {
    }

    public CompassStatusWidget_ViewBinding(CompassStatusWidget compassStatusWidget0, View view0) {

        class com.dji.industry.pilot.flightbase.setting.flyc.items.CompassStatusWidget_ViewBinding.1 extends DebouncingOnClickListener {
            final CompassStatusWidget dUn;
            final CompassStatusWidget_ViewBinding dUo;

            com.dji.industry.pilot.flightbase.setting.flyc.items.CompassStatusWidget_ViewBinding.1(CompassStatusWidget_ViewBinding compassStatusWidget_ViewBinding0, CompassStatusWidget compassStatusWidget0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        CompassStatusWidget compassStatusWidget0 = this.dUl;
        if(compassStatusWidget0 != null) {
            this.dUl = null;
            compassStatusWidget0.mSettingUiFlycCompassLy2 = null;
            compassStatusWidget0.mSettingUiFlycCompassLy3 = null;
            compassStatusWidget0.mSettingUiFlycTitles = null;
            compassStatusWidget0.mSettingUiFlyValues = null;
            compassStatusWidget0.mSettingUiFlyDescs = null;
            this.dUm.setOnClickListener(null);
            this.dUm = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

