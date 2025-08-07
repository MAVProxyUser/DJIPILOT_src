package com.dji.industry.pilot.homepage.setting;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class HomeSettingActivity_ViewBinding implements Unbinder {
    private HomeSettingActivity eKw;
    private View eKx;

    public HomeSettingActivity_ViewBinding(HomeSettingActivity homeSettingActivity0) {
        this(homeSettingActivity0, homeSettingActivity0.getWindow().getDecorView());
    }

    public HomeSettingActivity_ViewBinding(HomeSettingActivity homeSettingActivity0, View view0) {

        class com.dji.industry.pilot.homepage.setting.HomeSettingActivity_ViewBinding.1 extends DebouncingOnClickListener {
            final HomeSettingActivity eKy;
            final HomeSettingActivity_ViewBinding eKz;

            com.dji.industry.pilot.homepage.setting.HomeSettingActivity_ViewBinding.1(HomeSettingActivity homeSettingActivity0) {
                HomeSettingActivity_ViewBinding.this = homeSettingActivity_ViewBinding0;
                this.eKy = homeSettingActivity0;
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

