package com.dji.industry.pilot.missionflight.waypoint.adapter;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionEditActionItemView.ValueChangeListener;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionEditActionItemView;
import java.util.Collections;
import java.util.List;

public class MissionAddedActionAdapter extends BaseQuickAdapter implements ItemDragHelperAdapter {
    public interface MissionAddedActionAdapterListener {
        void Wwwwwwwww(int arg1, float arg2);

        void Wwwwwwwwwwww(int arg1, String arg2);

        void oS(int arg1);
    }

    public interface OnDragItemListener {
        void Kkkkkkkkkkk(ViewHolder arg1);

        void btB();
    }

    private MissionAddedActionAdapterListener fQW;
    private OnDragItemListener fQX;

    public MissionAddedActionAdapter(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.adapter.ItemDragHelperAdapter
    public void Kkkkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.adapter.ItemDragHelperAdapter
    public void Kkkkkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
        recyclerView$ViewHolder0.itemView.setScaleX(1.1f);
        recyclerView$ViewHolder0.itemView.setScaleY(1.1f);
    }

    static MissionAddedActionAdapterListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionAddedActionAdapter missionAddedActionAdapter0) {
        return missionAddedActionAdapter0.fQW;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, MissionEditActionItemView missionEditActionItemView0, View view0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, View view0, MotionEvent motionEvent0) {
        if(motionEvent0.getAction() == 0) {
            OnDragItemListener missionAddedActionAdapter$OnDragItemListener0 = this.fQX;
            if(missionAddedActionAdapter$OnDragItemListener0 != null) {
                missionAddedActionAdapter$OnDragItemListener0.Kkkkkkkkkkk(baseViewHolder0);
            }
        }
        return false;
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.adapter.ItemDragHelperAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, ViewHolder recyclerView$ViewHolder1) {
        int v = recyclerView$ViewHolder0.getAdapterPosition();
        int v1 = recyclerView$ViewHolder1.getAdapterPosition();
        List list0 = this.getData();
        if(v < list0.size() && v1 < list0.size()) {
            Collections.swap(list0, v, v1);
            this.notifyItemMoved(v, v1);
        }
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, MissionEditActionItemModel missionEditActionItemModel0) {

        class com.dji.industry.pilot.missionflight.waypoint.adapter.MissionAddedActionAdapter.1 implements ValueChangeListener {
            final MissionAddedActionAdapter fQY;
            final BaseViewHolder val$helper;

            com.dji.industry.pilot.missionflight.waypoint.adapter.MissionAddedActionAdapter.1(MissionAddedActionAdapter missionAddedActionAdapter0, BaseViewHolder baseViewHolder0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionEditActionItemView$ValueChangeListener
            public void kp(String s) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionEditActionItemView$ValueChangeListener
            public void z(float f) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionAddedActionAdapterListener missionAddedActionAdapter$MissionAddedActionAdapterListener0) {
        this.fQW = missionAddedActionAdapter$MissionAddedActionAdapterListener0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDragItemListener missionAddedActionAdapter$OnDragItemListener0) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder0, Object object0) {
    }

    public static boolean lambda$pYy6yrON8ZUeMmXdssL0ggaG8mg(MissionAddedActionAdapter missionAddedActionAdapter0, BaseViewHolder baseViewHolder0, View view0, MotionEvent motionEvent0) {
    }

    public static void lambda$vp0q7IA9Bp2tTBTLvpzqXikN9sw(MissionAddedActionAdapter missionAddedActionAdapter0, BaseViewHolder baseViewHolder0, MissionEditActionItemView missionEditActionItemView0, View view0) {
    }
}

