package com.dji.industry.pilot.missionflight.waypoint.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import java.util.List;

public class MissionEditListActionAdapter extends BaseQuickAdapter {
    public MissionEditListActionAdapter(List list0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, String s) {
        baseViewHolder0.setText(0x7F0A087E, s);  // id:mission_edit_list_action_title
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder0, Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseViewHolder0, ((String)object0));
    }
}

