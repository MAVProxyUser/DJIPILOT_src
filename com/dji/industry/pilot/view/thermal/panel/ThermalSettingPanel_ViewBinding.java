package com.dji.industry.pilot.view.thermal.panel;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class ThermalSettingPanel_ViewBinding implements Unbinder {
    private ThermalSettingPanel gKV;
    private View gKW;
    private View gKX;

    public ThermalSettingPanel_ViewBinding(ThermalSettingPanel thermalSettingPanel0) {
    }

    public ThermalSettingPanel_ViewBinding(ThermalSettingPanel thermalSettingPanel0, View view0) {

        class com.dji.industry.pilot.view.thermal.panel.ThermalSettingPanel_ViewBinding.1 extends DebouncingOnClickListener {
            final ThermalSettingPanel gKY;
            final ThermalSettingPanel_ViewBinding gKZ;

            com.dji.industry.pilot.view.thermal.panel.ThermalSettingPanel_ViewBinding.1(ThermalSettingPanel_ViewBinding thermalSettingPanel_ViewBinding0, ThermalSettingPanel thermalSettingPanel0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.view.thermal.panel.ThermalSettingPanel_ViewBinding.2 extends DebouncingOnClickListener {
            final ThermalSettingPanel gKY;
            final ThermalSettingPanel_ViewBinding gKZ;

            com.dji.industry.pilot.view.thermal.panel.ThermalSettingPanel_ViewBinding.2(ThermalSettingPanel thermalSettingPanel0) {
                ThermalSettingPanel_ViewBinding.this = thermalSettingPanel_ViewBinding0;
                this.gKY = thermalSettingPanel0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

