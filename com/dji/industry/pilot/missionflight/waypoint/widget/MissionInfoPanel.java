package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.widget.CustomizedLayout;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Overview;
import com.dji.industry.pilot.utils.UnitUtils;

public class MissionInfoPanel extends CustomizedLayout {
    private boolean dtA;
    TextView mDistanceContent;
    TextView mEstimatedTimeContent;
    TextView mPhotosContent;
    TextView mWaypointsContent;

    public MissionInfoPanel(Context context0) {
    }

    public MissionInfoPanel(Context context0, AttributeSet attributeSet0) {
    }

    public MissionInfoPanel(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.dtA = UnitUtils.bOR() == 0;
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CustomizedLayout
    public int getLayoutId() {
        return 0x7F0D01F3;  // layout:mission_info_panel
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CustomizedLayout
    public void initialize() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onOverviewChange(Overview overview0) {
    }

    private void us(int v) {
        if(this.dtA) {
            this.mDistanceContent.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111310, new Object[]{((float)(((float)v) * 3.2808f))}));  // string:mission_info_distance_content_ft "%.0f ft"
            return;
        }
        this.mDistanceContent.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F11130F, new Object[]{v}));  // string:mission_info_distance_content "%d m"
    }

    private void ut(int v) {
    }

    private void uu(int v) {
    }

    private void uv(int v) {
    }
}

