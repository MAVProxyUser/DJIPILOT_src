package com.dji.industry.pilot.flightbase.setting.rtk.advanced;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import dji.common.flightcontroller.LocationCoordinate3D;
import java.text.DecimalFormat;
import java.util.List;

public class RtkCommonCoordinateAdapter extends Adapter {
    public interface OnItemClickListener {
        void Kkkkkkkkkk(View arg1, int arg2);

        void Kkkkkkkkkkk(View arg1, int arg2);

        void onItemClick(View arg1, int arg2);
    }

    class RtkCommonCoordinateHolder extends ViewHolder {
        TextView erP;
        TextView erQ;
        TextView erR;
        TextView erS;
        TextView erT;
        TextView erU;
        final RtkCommonCoordinateAdapter erV;

        RtkCommonCoordinateHolder(RtkCommonCoordinateAdapter rtkCommonCoordinateAdapter0, View view0) {
        }
    }

    private List erJ;
    private DecimalFormat erK;
    private DecimalFormat erL;
    private DecimalFormat erM;
    private int erN;
    private OnItemClickListener erO;
    private LocationCoordinate3D era;

    public RtkCommonCoordinateAdapter(List list0, LocationCoordinate3D locationCoordinate3D0) {
    }

    public RtkCommonCoordinateHolder Wwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCommonCoordinateHolder rtkCommonCoordinateAdapter$RtkCommonCoordinateHolder0, int v, View view0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnItemClickListener rtkCommonCoordinateAdapter$OnItemClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCommonCoordinateHolder rtkCommonCoordinateAdapter$RtkCommonCoordinateHolder0, int v) {
    }

    public void aMe() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemCount() {
    }

    public static void lambda$B8y7ZctwuvNyN4t8a39Lg0yk-yA(RtkCommonCoordinateAdapter rtkCommonCoordinateAdapter0, RtkCommonCoordinateHolder rtkCommonCoordinateAdapter$RtkCommonCoordinateHolder0, int v, View view0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
    }

    private String pA(int v) {
    }
}

