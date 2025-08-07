package com.dji.mapkit.mapbox.offlinemap.view.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.mapbox.mapboxsdk.offline.OfflineManager.ListOfflineRegionsCallback;
import com.mapbox.mapboxsdk.offline.OfflineManager;
import com.mapbox.mapboxsdk.offline.OfflineRegion;
import java.util.List;

public class RegionManagerAdapter extends Adapter {
    class RegionItemViewHolder extends ViewHolder {
        final RegionManagerAdapter hgd;
        TextView hge;
        TextView hgf;
        ImageView hgg;

        public RegionItemViewHolder(RegionManagerAdapter regionManagerAdapter0, View view0) {
        }
    }

    private Context context;
    private List hga;
    private OfflineManager hgb;
    private ListOfflineRegionsCallback hgc;

    public RegionManagerAdapter(Context context0) {
    }

    public RegionItemViewHolder Wwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RegionManagerAdapter regionManagerAdapter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RegionItemViewHolder regionManagerAdapter$RegionItemViewHolder0, int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemCount() {
        return this.hga.size();
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
    }

    class com.dji.mapkit.mapbox.offlinemap.view.adapter.RegionManagerAdapter.1 implements ListOfflineRegionsCallback {
        final RegionManagerAdapter hgd;

        com.dji.mapkit.mapbox.offlinemap.view.adapter.RegionManagerAdapter.1(RegionManagerAdapter regionManagerAdapter0) {
        }

        @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$ListOfflineRegionsCallback
        public void onError(String s) {
        }

        @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$ListOfflineRegionsCallback
        public void onList(OfflineRegion[] arr_offlineRegion) {
        }
    }

}

