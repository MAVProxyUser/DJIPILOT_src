package com.dji.mapkit.mapbox.offlinemap.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.dji.mapkit.mapbox.offlinemap.R.layout;
import com.dji.mapkit.mapbox.offlinemap.callback.RegionListItemClickListener;
import com.dji.mapkit.mapbox.offlinemap.callback.RegionListItemLongClickListener;
import com.mapbox.mapboxsdk.offline.OfflineManager.ListOfflineRegionsCallback;
import com.mapbox.mapboxsdk.offline.OfflineManager;
import com.mapbox.mapboxsdk.offline.OfflineRegion;
import java.util.List;

public class OfflineMapboxRegionListAdapter extends BaseAdapter {
    final class ViewHolder {
        ProgressBar bDz;
        final OfflineMapboxRegionListAdapter hfP;
        TextView hfQ;
        View hfR;
        TextView hfS;
        TextView hfT;
        ImageView hfU;
        OfflineRegion hfV;
        View itemView;
        int status;

        public ViewHolder(OfflineMapboxRegionListAdapter offlineMapboxRegionListAdapter0, View view0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, OfflineRegion offlineRegion0) {

            class com.dji.mapkit.mapbox.offlinemap.view.adapter.OfflineMapboxRegionListAdapter.ViewHolder.1 implements View.OnClickListener {
                final OfflineRegion hfE;
                final ViewHolder hfW;

                com.dji.mapkit.mapbox.offlinemap.view.adapter.OfflineMapboxRegionListAdapter.ViewHolder.1(ViewHolder offlineMapboxRegionListAdapter$ViewHolder0, OfflineRegion offlineRegion0) {
                }

                @Override  // android.view.View$OnClickListener
                public void onClick(View view0) {
                }
            }


            class com.dji.mapkit.mapbox.offlinemap.view.adapter.OfflineMapboxRegionListAdapter.ViewHolder.2 implements View.OnLongClickListener {
                final OfflineRegion hfE;
                final ViewHolder hfW;
                final boolean hfX;
                final boolean hfY;
                final boolean hfZ;

                com.dji.mapkit.mapbox.offlinemap.view.adapter.OfflineMapboxRegionListAdapter.ViewHolder.2(ViewHolder offlineMapboxRegionListAdapter$ViewHolder0, boolean z, boolean z1, boolean z2, OfflineRegion offlineRegion0) {
                }

                @Override  // android.view.View$OnLongClickListener
                public boolean onLongClick(View view0) {
                }
            }

        }
    }

    private static final String TAG;
    private List hfI;
    private List hfJ;
    private List hfK;
    private List hfL;
    private RegionListItemLongClickListener hfM;
    private RegionListItemClickListener hfN;
    private double hfO;
    private OfflineManager hfo;
    private Context mContext;

    static {
    }

    public OfflineMapboxRegionListAdapter(Context context0) {
    }

    public void Wwww(double f) {
    }

    public void Wwwwwwww(OfflineRegion offlineRegion0) {
        this.hfI.add(offlineRegion0);
        this.hfJ.add(offlineRegion0);
        this.notifyDataSetChanged();
    }

    public void Wwwwwwwww(OfflineRegion offlineRegion0) {
    }

    public void Wwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    public void Wwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    static RegionListItemLongClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxRegionListAdapter offlineMapboxRegionListAdapter0) {
    }

    static RegionListItemClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxRegionListAdapter offlineMapboxRegionListAdapter0) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxRegionListAdapter offlineMapboxRegionListAdapter0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxRegionListAdapter offlineMapboxRegionListAdapter0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxRegionListAdapter offlineMapboxRegionListAdapter0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxRegionListAdapter offlineMapboxRegionListAdapter0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxRegionListAdapter offlineMapboxRegionListAdapter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RegionListItemClickListener regionListItemClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RegionListItemLongClickListener regionListItemLongClickListener0) {
    }

    void bYH() {

        class com.dji.mapkit.mapbox.offlinemap.view.adapter.OfflineMapboxRegionListAdapter.1 implements ListOfflineRegionsCallback {
            final OfflineMapboxRegionListAdapter hfP;

            com.dji.mapkit.mapbox.offlinemap.view.adapter.OfflineMapboxRegionListAdapter.1(OfflineMapboxRegionListAdapter offlineMapboxRegionListAdapter0) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$ListOfflineRegionsCallback
            public void onError(String s) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$ListOfflineRegionsCallback
            public void onList(OfflineRegion[] arr_offlineRegion) {
            }
        }

    }

    @Override  // android.widget.Adapter
    public int getCount() {
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        ViewHolder offlineMapboxRegionListAdapter$ViewHolder0;
        if(view0 == null) {
            view0 = LayoutInflater.from(this.mContext).inflate(layout.offline_map_download_item, viewGroup0, false);
            offlineMapboxRegionListAdapter$ViewHolder0 = new ViewHolder(this, view0);
            view0.setTag(offlineMapboxRegionListAdapter$ViewHolder0);
        }
        else {
            offlineMapboxRegionListAdapter$ViewHolder0 = (ViewHolder)view0.getTag();
        }
        offlineMapboxRegionListAdapter$ViewHolder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ((OfflineRegion)this.hfI.get(v)));
        return view0;
    }
}

