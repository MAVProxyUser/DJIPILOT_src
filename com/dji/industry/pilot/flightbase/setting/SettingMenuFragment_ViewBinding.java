package com.dji.industry.pilot.flightbase.setting;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class SettingMenuFragment_ViewBinding implements Unbinder {
    private SettingMenuFragment dLo;
    private View dLp;
    private View dLq;
    private View dLr;

    public SettingMenuFragment_ViewBinding(SettingMenuFragment settingMenuFragment0, View view0) {

        class com.dji.industry.pilot.flightbase.setting.SettingMenuFragment_ViewBinding.1 extends DebouncingOnClickListener {
            final SettingMenuFragment dLs;
            final SettingMenuFragment_ViewBinding dLt;

            com.dji.industry.pilot.flightbase.setting.SettingMenuFragment_ViewBinding.1(SettingMenuFragment_ViewBinding settingMenuFragment_ViewBinding0, SettingMenuFragment settingMenuFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.SettingMenuFragment_ViewBinding.2 extends DebouncingOnClickListener {
            final SettingMenuFragment dLs;
            final SettingMenuFragment_ViewBinding dLt;

            com.dji.industry.pilot.flightbase.setting.SettingMenuFragment_ViewBinding.2(SettingMenuFragment_ViewBinding settingMenuFragment_ViewBinding0, SettingMenuFragment settingMenuFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.dLs.onPerceptionStateClick();
            }
        }


        class com.dji.industry.pilot.flightbase.setting.SettingMenuFragment_ViewBinding.3 extends DebouncingOnClickListener {
            final SettingMenuFragment dLs;
            final SettingMenuFragment_ViewBinding dLt;

            com.dji.industry.pilot.flightbase.setting.SettingMenuFragment_ViewBinding.3(SettingMenuFragment_ViewBinding settingMenuFragment_ViewBinding0, SettingMenuFragment settingMenuFragment0) {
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

