package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MissionActionBlockView extends LinearLayout {
    public static class BlockData {
        boolean disable;
        String name;

        public BlockData(String s) {
        }

        public BlockData(String s, boolean z) {
        }
    }

    class DataAdapter extends Adapter {
        final MissionActionBlockView fVS;
        List mData;

        private DataAdapter(MissionActionBlockView missionActionBlockView0) {
        }

        DataAdapter(MissionActionBlockView missionActionBlockView0, com.dji.industry.pilot.missionflight.waypoint.widget.MissionActionBlockView.1 missionActionBlockView$10) {
        }

        public Vh Wwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Vh missionActionBlockView$Vh0, int v) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
        public int getItemCount() {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
        public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Vh)recyclerView$ViewHolder0), v);
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
        }

        public void setData(List list0) {
            this.mData.clear();
            if(list0 != null) {
                this.mData.addAll(list0);
            }
            MissionActionBlockView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fVS, -1);
            this.notifyDataSetChanged();
        }
    }

    public interface SelectListener {
        void onSelect(int arg1);
    }

    class Vh extends ViewHolder {
        final MissionActionBlockView fVS;
        private int position;

        public Vh(MissionActionBlockView missionActionBlockView0, View view0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BlockData missionActionBlockView$BlockData0, int v) {
        }

        private void am(View view0) {
        }

        public static void lambda$JYMG8jTLbMySOwkR0LfWU5xdQNI(Vh missionActionBlockView$Vh0, View view0) {
        }
    }

    private int fSj;
    private RecyclerView fVP;
    private DataAdapter fVQ;
    private SelectListener fVR;
    private TextView mTitle;

    public MissionActionBlockView(Context context0) {
    }

    public MissionActionBlockView(Context context0, AttributeSet attributeSet0) {
    }

    public MissionActionBlockView(Context context0, AttributeSet attributeSet0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionActionBlockView missionActionBlockView0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionActionBlockView missionActionBlockView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionActionBlockView missionActionBlockView0, int v) {
    }

    public int getSelectPosition() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    private void onSelect(int v) {
    }

    public void setData(List list0) {
    }

    public void setSelect(int v) {
    }

    public void setSelectListener(SelectListener missionActionBlockView$SelectListener0) {
    }

    public void setTitle(int v) {
    }

    class com.dji.industry.pilot.missionflight.waypoint.widget.MissionActionBlockView.1 {
    }

}

