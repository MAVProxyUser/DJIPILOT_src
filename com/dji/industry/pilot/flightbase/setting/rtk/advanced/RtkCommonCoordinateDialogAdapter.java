package com.dji.industry.pilot.flightbase.setting.rtk.advanced;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import dji.common.flightcontroller.LocationCoordinate3D;
import java.util.List;

public class RtkCommonCoordinateDialogAdapter extends Adapter {
    public interface OnItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCommonCoordinateDialogHolder arg1, int arg2);
    }

    class RtkCommonCoordinateDialogHolder extends ViewHolder {
        final RtkCommonCoordinateDialogAdapter erY;
        CheckBox mCheckBox;
        TextView mDistanceTv;

        RtkCommonCoordinateDialogHolder(RtkCommonCoordinateDialogAdapter rtkCommonCoordinateDialogAdapter0, View view0) {
        }
    }

    private List erJ;
    private LocationCoordinate3D erW;
    private OnItemClickListener erX;

    public RtkCommonCoordinateDialogAdapter(List list0, LocationCoordinate3D locationCoordinate3D0) {
    }

    public RtkCommonCoordinateDialogHolder Wwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCommonCoordinateDialogHolder rtkCommonCoordinateDialogAdapter$RtkCommonCoordinateDialogHolder0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCommonCoordinateDialogHolder rtkCommonCoordinateDialogAdapter$RtkCommonCoordinateDialogHolder0, View view0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnItemClickListener rtkCommonCoordinateDialogAdapter$OnItemClickListener0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemCount() {
    }

    public static void lambda$_-bpxK7NUQskIwWRAGmJzCM4PRI(RtkCommonCoordinateDialogAdapter rtkCommonCoordinateDialogAdapter0, RtkCommonCoordinateDialogHolder rtkCommonCoordinateDialogAdapter$RtkCommonCoordinateDialogHolder0, View view0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((RtkCommonCoordinateDialogHolder)recyclerView$ViewHolder0), v);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
    }
}

