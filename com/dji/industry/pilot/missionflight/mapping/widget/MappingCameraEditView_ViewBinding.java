package com.dji.industry.pilot.missionflight.mapping.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class MappingCameraEditView_ViewBinding implements Unbinder {
    private View fHT;
    private MappingCameraEditView fIo;
    private View fIp;
    private View fIq;

    public MappingCameraEditView_ViewBinding(MappingCameraEditView mappingCameraEditView0) {
        this(mappingCameraEditView0, mappingCameraEditView0);
    }

    public MappingCameraEditView_ViewBinding(MappingCameraEditView mappingCameraEditView0, View view0) {

        class com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditView_ViewBinding.1 extends DebouncingOnClickListener {
            final MappingCameraEditView fIr;
            final MappingCameraEditView_ViewBinding fIs;

            com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditView_ViewBinding.1(MappingCameraEditView_ViewBinding mappingCameraEditView_ViewBinding0, MappingCameraEditView mappingCameraEditView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditView_ViewBinding.2 extends DebouncingOnClickListener {
            final MappingCameraEditView fIr;
            final MappingCameraEditView_ViewBinding fIs;

            com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditView_ViewBinding.2(MappingCameraEditView mappingCameraEditView0) {
                MappingCameraEditView_ViewBinding.this = mappingCameraEditView_ViewBinding0;
                this.fIr = mappingCameraEditView0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.fIr.onClick(view0);
            }
        }


        class com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditView_ViewBinding.3 extends DebouncingOnClickListener {
            final MappingCameraEditView fIr;
            final MappingCameraEditView_ViewBinding fIs;

            com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditView_ViewBinding.3(MappingCameraEditView_ViewBinding mappingCameraEditView_ViewBinding0, MappingCameraEditView mappingCameraEditView0) {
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

