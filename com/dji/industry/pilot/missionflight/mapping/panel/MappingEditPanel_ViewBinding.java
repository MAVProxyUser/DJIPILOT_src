package com.dji.industry.pilot.missionflight.mapping.panel;

import android.view.View;
import android.widget.Button;
import android.widget.ToggleButton;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel;
import com.dji.industry.pilot.missionflight.mapping.widget.MappingWaylineSelectView;

public class MappingEditPanel_ViewBinding implements Unbinder {
    private MappingEditPanel fGg;
    private View fGh;
    private View fzW;

    public MappingEditPanel_ViewBinding(MappingEditPanel mappingEditPanel0) {
    }

    public MappingEditPanel_ViewBinding(MappingEditPanel mappingEditPanel0, View view0) {
        this.fGg = mappingEditPanel0;
        mappingEditPanel0.mMappingMissionBar = Utils.findRequiredView(view0, 0x7F0A07FD, "field \'mMappingMissionBar\'");  // id:mapping_toolbar
        View view1 = Utils.findRequiredView(view0, 0x7F0A0313, "field \'mDeleteBtn\' and method \'onDeleteBtnClick\'");  // id:delete_btn
        mappingEditPanel0.mDeleteBtn = (Button)Utils.castView(view1, 0x7F0A0313, "field \'mDeleteBtn\'", Button.class);  // id:delete_btn
        this.fzW = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(mappingEditPanel0) {
            final MappingEditPanel fGi;
            final MappingEditPanel_ViewBinding fGj;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A0279, "field \'mClearBtn\' and method \'onClearBtnClick\'");  // id:clear_btn
        mappingEditPanel0.mClearBtn = (Button)Utils.castView(view2, 0x7F0A0279, "field \'mClearBtn\'", Button.class);  // id:clear_btn
        this.fGh = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(mappingEditPanel0) {
            final MappingEditPanel fGi;
            final MappingEditPanel_ViewBinding fGj;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        mappingEditPanel0.mPanelExpandBtn = (ToggleButton)Utils.findRequiredViewAsType(view0, 0x7F0A07F6, "field \'mPanelExpandBtn\'", ToggleButton.class);  // id:mapping_panel_expand_btn
        mappingEditPanel0.mMappingPanelContainer = Utils.findRequiredView(view0, 0x7F0A07F5, "field \'mMappingPanelContainer\'");  // id:mapping_panel_container
        mappingEditPanel0.mMappingSettingPanel = (MappingSettingPanel)Utils.findRequiredViewAsType(view0, 0x7F0A07FA, "field \'mMappingSettingPanel\'", MappingSettingPanel.class);  // id:mapping_setting_panel
        mappingEditPanel0.mShowPanelGestureView = Utils.findRequiredView(view0, 0x7F0A0E16, "field \'mShowPanelGestureView\'");  // id:show_panel_gesture_view
        mappingEditPanel0.mHintView = Utils.findRequiredView(view0, 0x7F0A07EC, "field \'mHintView\'");  // id:mapping_hint
        mappingEditPanel0.mMappingInfoView = Utils.findRequiredView(view0, 0x7F0A07F0, "field \'mMappingInfoView\'");  // id:mapping_info_panel
        mappingEditPanel0.mWaylineSelectView = (MappingWaylineSelectView)Utils.findRequiredViewAsType(view0, 0x7F0A07FF, "field \'mWaylineSelectView\'", MappingWaylineSelectView.class);  // id:mapping_wayline_select_view
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

