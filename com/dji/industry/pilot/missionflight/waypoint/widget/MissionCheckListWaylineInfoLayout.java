package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListModel;
import com.dji.industry.pilot.utils.UnitUtils;
import dji.common.flightcontroller.rtk.ReferenceStationSource;
import java.util.HashMap;

public final class MissionCheckListWaylineInfoLayout extends LinearLayout {
    private boolean dtA;
    private HashMap dwb;

    public MissionCheckListWaylineInfoLayout(Context context0) {
    }

    public MissionCheckListWaylineInfoLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        View.inflate(this.getContext(), 0x7F0D035C, this);  // layout:view_mission_execution_check_wayline_info_layout
        this.dtA = UnitUtils.bOR() == 0;
    }

    public MissionCheckListWaylineInfoLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        View.inflate(this.getContext(), 0x7F0D035C, this);  // layout:view_mission_execution_check_wayline_info_layout
        this.dtA = UnitUtils.bOR() == 0;
    }

    public MissionCheckListWaylineInfoLayout(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStationSource referenceStationSource0) {
    }

    public void asT() {
    }

    public View nc(int v) {
    }

    public final void setWaylineInfo(MappingCheckListModel mappingCheckListModel0) {
    }
}

