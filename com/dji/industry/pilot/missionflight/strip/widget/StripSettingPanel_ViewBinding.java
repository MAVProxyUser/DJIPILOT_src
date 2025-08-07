package com.dji.industry.pilot.missionflight.strip.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class StripSettingPanel_ViewBinding implements Unbinder {
    private View fJi;
    private StripSettingPanel fLC;

    public StripSettingPanel_ViewBinding(StripSettingPanel stripSettingPanel0) {
    }

    public StripSettingPanel_ViewBinding(StripSettingPanel stripSettingPanel0, View view0) {

        class com.dji.industry.pilot.missionflight.strip.widget.StripSettingPanel_ViewBinding.1 extends DebouncingOnClickListener {
            final StripSettingPanel fLD;
            final StripSettingPanel_ViewBinding fLE;

            com.dji.industry.pilot.missionflight.strip.widget.StripSettingPanel_ViewBinding.1(StripSettingPanel stripSettingPanel0) {
                StripSettingPanel_ViewBinding.this = stripSettingPanel_ViewBinding0;
                this.fLD = stripSettingPanel0;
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

