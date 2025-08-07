package com.dji.industry.pilot.missionflight.library.adapter;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.industry.pilot.data.model.DroneInfoModel;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.missionflight.library.MissionDroneInfo;
import java.text.DateFormat;
import java.util.List;

public class MissionGridAdapter extends BaseQuickAdapter {
    private final DateFormat fyX;
    private List fyY;
    private View.OnClickListener fyZ;
    private View mHeaderView;

    public MissionGridAdapter(List list0) {
    }

    public void O(List list0) {
    }

    private Drawable Wwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneInfoModel droneInfoModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutInflater layoutInflater0, ViewGroup viewGroup0, View.OnClickListener view$OnClickListener0) {
        this.setHeaderViewAsFlow(true);
        this.mHeaderView = layoutInflater0.inflate(0x7F0D01FD, viewGroup0, false);  // layout:mission_recycle_create_item
        this.fyZ = view$OnClickListener0;
        this.iD(true);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, MissionDroneInfo missionDroneInfo0) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder0, Object object0) {
    }

    public void iD(boolean z) {
    }

    private boolean rO(int v) {
        return this.fyY.contains(Integer.valueOf(v));
    }

    class com.dji.industry.pilot.missionflight.library.adapter.MissionGridAdapter.1 {
        static final int[] fyL;

        static {
        }
    }

}

