package com.dji.industry.pilot.missionflight.mapping.checklist;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class MappingCheckListView_ViewBinding implements Unbinder {
    private MappingCheckListView fFq;
    private View fFr;
    private View fFs;
    private View fFt;

    public MappingCheckListView_ViewBinding(MappingCheckListView mappingCheckListView0) {
    }

    public MappingCheckListView_ViewBinding(MappingCheckListView mappingCheckListView0, View view0) {

        class com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView_ViewBinding.1 extends DebouncingOnClickListener {
            final MappingCheckListView fFu;
            final MappingCheckListView_ViewBinding fFv;

            com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView_ViewBinding.1(MappingCheckListView_ViewBinding mappingCheckListView_ViewBinding0, MappingCheckListView mappingCheckListView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView_ViewBinding.2 extends DebouncingOnClickListener {
            final MappingCheckListView fFu;
            final MappingCheckListView_ViewBinding fFv;

            com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView_ViewBinding.2(MappingCheckListView_ViewBinding mappingCheckListView_ViewBinding0, MappingCheckListView mappingCheckListView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView_ViewBinding.3 extends DebouncingOnClickListener {
            final MappingCheckListView fFu;
            final MappingCheckListView_ViewBinding fFv;

            com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView_ViewBinding.3(MappingCheckListView_ViewBinding mappingCheckListView_ViewBinding0, MappingCheckListView mappingCheckListView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.fFu.onCancelClick();
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

