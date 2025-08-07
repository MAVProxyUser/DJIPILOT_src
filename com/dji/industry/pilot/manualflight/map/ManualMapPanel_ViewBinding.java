package com.dji.industry.pilot.manualflight.map;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class ManualMapPanel_ViewBinding implements Unbinder {
    private ManualMapPanel fvr;
    private View fvs;

    public ManualMapPanel_ViewBinding(ManualMapPanel manualMapPanel0) {
    }

    public ManualMapPanel_ViewBinding(ManualMapPanel manualMapPanel0, View view0) {

        class com.dji.industry.pilot.manualflight.map.ManualMapPanel_ViewBinding.1 extends DebouncingOnClickListener {
            final ManualMapPanel fvt;
            final ManualMapPanel_ViewBinding fvu;

            com.dji.industry.pilot.manualflight.map.ManualMapPanel_ViewBinding.1(ManualMapPanel_ViewBinding manualMapPanel_ViewBinding0, ManualMapPanel manualMapPanel0) {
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

