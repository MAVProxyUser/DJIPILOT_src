package com.dji.industry.pilot.missionflight.strip.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class StripCameraListView_ViewBinding implements Unbinder {
    private View fHT;
    private StripCameraListView fLp;
    private View fLq;

    public StripCameraListView_ViewBinding(StripCameraListView stripCameraListView0) {
    }

    public StripCameraListView_ViewBinding(StripCameraListView stripCameraListView0, View view0) {

        class com.dji.industry.pilot.missionflight.strip.widget.StripCameraListView_ViewBinding.1 extends DebouncingOnClickListener {
            final StripCameraListView fLr;
            final StripCameraListView_ViewBinding fLs;

            com.dji.industry.pilot.missionflight.strip.widget.StripCameraListView_ViewBinding.1(StripCameraListView_ViewBinding stripCameraListView_ViewBinding0, StripCameraListView stripCameraListView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.missionflight.strip.widget.StripCameraListView_ViewBinding.2 extends DebouncingOnClickListener {
            final StripCameraListView fLr;
            final StripCameraListView_ViewBinding fLs;

            com.dji.industry.pilot.missionflight.strip.widget.StripCameraListView_ViewBinding.2(StripCameraListView stripCameraListView0) {
                StripCameraListView_ViewBinding.this = stripCameraListView_ViewBinding0;
                this.fLr = stripCameraListView0;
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

