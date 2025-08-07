package com.dji.industry.pilot.missionflight.mapping.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class MappingCameraListView_ViewBinding implements Unbinder {
    private View fHT;
    private MappingCameraListView fIB;
    private View fIC;

    public MappingCameraListView_ViewBinding(MappingCameraListView mappingCameraListView0) {
    }

    public MappingCameraListView_ViewBinding(MappingCameraListView mappingCameraListView0, View view0) {

        class com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraListView_ViewBinding.1 extends DebouncingOnClickListener {
            final MappingCameraListView fID;
            final MappingCameraListView_ViewBinding fIE;

            com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraListView_ViewBinding.1(MappingCameraListView_ViewBinding mappingCameraListView_ViewBinding0, MappingCameraListView mappingCameraListView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraListView_ViewBinding.2 extends DebouncingOnClickListener {
            final MappingCameraListView fID;
            final MappingCameraListView_ViewBinding fIE;

            com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraListView_ViewBinding.2(MappingCameraListView_ViewBinding mappingCameraListView_ViewBinding0, MappingCameraListView mappingCameraListView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.fID.onClick(view0);
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

