package com.dji.industry.pilot.missionflight.common.checklist;

public class MissionCheckListItemModel {
    public final String content;
    public final int drawable;
    public final boolean fvU;
    public final int textColor;
    public final String title;

    public MissionCheckListItemModel(String s, int v) {
    }

    public MissionCheckListItemModel(String s, int v, boolean z, int v1) {
    }

    public MissionCheckListItemModel(String s, String s1, int v) {
    }

    public MissionCheckListItemModel(String s, String s1, int v, boolean z, int v1) {
        this.title = s;
        this.content = s1;
        this.textColor = v;
        this.fvU = z;
        this.drawable = v1;
    }
}

