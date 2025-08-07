package com.dji.industry.pilot.missionflight.mapping.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class MappingSettingPanel_ViewBinding implements Unbinder {
    private MappingSettingPanel fJh;
    private View fJi;

    public MappingSettingPanel_ViewBinding(MappingSettingPanel mappingSettingPanel0) {
    }

    public MappingSettingPanel_ViewBinding(MappingSettingPanel mappingSettingPanel0, View view0) {

        class com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel_ViewBinding.1 extends DebouncingOnClickListener {
            final MappingSettingPanel fJj;
            final MappingSettingPanel_ViewBinding fJk;

            com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel_ViewBinding.1(MappingSettingPanel_ViewBinding mappingSettingPanel_ViewBinding0, MappingSettingPanel mappingSettingPanel0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.fJj.editMissionName();
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        MappingSettingPanel mappingSettingPanel0 = this.fJh;
        if(mappingSettingPanel0 != null) {
            this.fJh = null;
            mappingSettingPanel0.mMissionNameEdit = null;
            mappingSettingPanel0.mEditNameBtn = null;
            mappingSettingPanel0.mMappingBasicSettingsView = null;
            mappingSettingPanel0.mMappingAdvancedSettingsView = null;
            mappingSettingPanel0.mMappingCameraListView = null;
            mappingSettingPanel0.mMappingCameraEditView = null;
            this.fJi.setOnClickListener(null);
            this.fJi = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

