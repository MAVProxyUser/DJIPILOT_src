package com.dji.industry.pilot.flightbase.setting.flyc.items;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class ImuStatusWidget_ViewBinding implements Unbinder {
    private ImuStatusWidget dUA;
    private View dUB;

    public ImuStatusWidget_ViewBinding(ImuStatusWidget imuStatusWidget0) {
    }

    public ImuStatusWidget_ViewBinding(ImuStatusWidget imuStatusWidget0, View view0) {

        class com.dji.industry.pilot.flightbase.setting.flyc.items.ImuStatusWidget_ViewBinding.1 extends DebouncingOnClickListener {
            final ImuStatusWidget dUC;
            final ImuStatusWidget_ViewBinding dUD;

            com.dji.industry.pilot.flightbase.setting.flyc.items.ImuStatusWidget_ViewBinding.1(ImuStatusWidget_ViewBinding imuStatusWidget_ViewBinding0, ImuStatusWidget imuStatusWidget0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        ImuStatusWidget imuStatusWidget0 = this.dUA;
        if(imuStatusWidget0 != null) {
            this.dUA = null;
            imuStatusWidget0.mSettingUiFlycImuLy2 = null;
            imuStatusWidget0.mSettingUiFlycImuLy3 = null;
            imuStatusWidget0.mSettingUiFlycAccTitles = null;
            imuStatusWidget0.mSettingUiFlycImuAccs = null;
            imuStatusWidget0.mSettingUiFlycImuGyros = null;
            this.dUB.setOnClickListener(null);
            this.dUB = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

