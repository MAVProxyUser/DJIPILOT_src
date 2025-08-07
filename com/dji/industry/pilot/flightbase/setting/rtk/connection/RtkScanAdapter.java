package com.dji.industry.pilot.flightbase.setting.rtk.connection;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import dji.common.flightcontroller.rtk.RTKBaseStationInformation;
import java.util.List;

public class RtkScanAdapter extends Adapter {
    public interface OnItemClickListener {
        void onItemClick(View arg1, int arg2);
    }

    class RtkViewHolder extends ViewHolder {
        TextView etL;
        ImageView etM;
        final RtkScanAdapter etN;
        ImageView mConnectStatusIv;

        RtkViewHolder(RtkScanAdapter rtkScanAdapter0, View view0) {
        }
    }

    public static final int etE;
    public static final int etF;
    public static final int etG;
    public static final int etH;
    public static final int etI;
    private List etJ;
    private OnItemClickListener etK;

    public RtkScanAdapter(List list0) {
    }

    public RtkViewHolder Wwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
        return new RtkViewHolder(this, LayoutInflater.from(viewGroup0.getContext()).inflate(0x7F0D02E0, viewGroup0, false));  // layout:setting_ui_rtk_connect_status_item
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkViewHolder rtkScanAdapter$RtkViewHolder0, View view0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnItemClickListener rtkScanAdapter$OnItemClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkViewHolder rtkScanAdapter$RtkViewHolder0, int v) {
        RTKBaseStationInformation rTKBaseStationInformation0 = (RTKBaseStationInformation)this.etJ.get(v);
        String s = rTKBaseStationInformation0.getBaseStationName();
        rtkScanAdapter$RtkViewHolder0.etL.setText(s);
        int v1 = this.pB(rTKBaseStationInformation0.getSignalLevel());
        rtkScanAdapter$RtkViewHolder0.etM.setBackgroundResource(v1);
        if(this.etK != null) {
            rtkScanAdapter$RtkViewHolder0.itemView.setOnClickListener(new -..Lambda.RtkScanAdapter.bRmz7Oob5vIag_JSgXN4cgCSl-k(this, rtkScanAdapter$RtkViewHolder0));
        }
    }

    public List aMN() {
        return this.etJ;
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemCount() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public long getItemId(int v) {
    }

    public static void lambda$bRmz7Oob5vIag_JSgXN4cgCSl-k(RtkScanAdapter rtkScanAdapter0, RtkViewHolder rtkScanAdapter$RtkViewHolder0, View view0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
    }

    public int pB(int v) {
    }
}

