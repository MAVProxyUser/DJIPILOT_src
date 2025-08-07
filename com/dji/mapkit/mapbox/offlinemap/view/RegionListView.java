package com.dji.mapkit.mapbox.offlinemap.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.AbsListView.LayoutParams;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.dji.mapkit.core.offlinemaps.OfflineMapEditableDialog;
import com.dji.mapkit.mapbox.offlinemap.R.color;
import com.dji.mapkit.mapbox.offlinemap.R.id;
import com.dji.mapkit.mapbox.offlinemap.R.layout;
import com.dji.mapkit.mapbox.offlinemap.common.DownloadTaskState;
import com.dji.mapkit.mapbox.offlinemap.core.IRegionListView;
import com.dji.mapkit.mapbox.offlinemap.core.IUIController;
import com.dji.mapkit.mapbox.offlinemap.core.RegionListHandler;
import com.dji.mapkit.mapbox.offlinemap.view.adapter.OfflineMapboxRegionListAdapter;
import com.mapbox.mapboxsdk.offline.OfflineRegion;

public class RegionListView extends FrameLayout implements IRegionListView {
    private static final int gSD;
    private ProgressBar giW;
    private IUIController heg;
    private OfflineRegion her;
    private static final int heu;
    private static final int hev;
    private static final int hew;
    private static final int hex;
    private FrameLayout hfA;
    private ListView hfB;
    private OfflineMapboxRegionListAdapter hfC;
    private RegionListHandler hfD;

    public RegionListView(Context context0, IUIController iUIController0) {
    }

    private void Llllllllllll(Context context0) {
        this.hfA = (FrameLayout)LayoutInflater.from(context0).inflate(layout.offline_map_mapbox_region_list_wrapper, null);
        this.hfA.setBackgroundColor(context0.getResources().getColor(color.offline_map_mapbox_region_list_bg_grey));
        this.hfB = (ListView)LayoutInflater.from(context0).inflate(layout.offline_downloaded_list, null);
        LinearLayout linearLayout0 = (LinearLayout)LayoutInflater.from(context0).inflate(layout.offline_downloaded_list_footer, null, false);
        this.hfB.addFooterView(linearLayout0);
        AbsListView.LayoutParams absListView$LayoutParams0 = new AbsListView.LayoutParams(-1, -1);
        this.hfB.setLayoutParams(absListView$LayoutParams0);
        this.hfC = new OfflineMapboxRegionListAdapter(context0);
        this.hfD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hfC);
        this.hfB.setAdapter(this.hfC);
        TextView textView0 = (TextView)this.hfA.findViewById(id.offline_map_region_list_empty_text_view);
        this.hfB.setEmptyView(textView0);
        this.giW = this.by(context0);
        this.hfA.addView(this.hfB);
        this.hfA.addView(this.giW);
        this.addView(this.hfA);
    }

    static RegionListHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RegionListView regionListView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, View view0, boolean z, boolean z1, boolean z2) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IRegionListView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z, boolean z1, boolean z2) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IRegionListView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, int v) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IRegionListView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, DownloadTaskState downloadTaskState0) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IRegionListView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, String s) {

        class com.dji.mapkit.mapbox.offlinemap.view.RegionListView.1 implements View.OnClickListener {
            final OfflineRegion hfE;
            final RegionListView hfF;
            final OfflineMapEditableDialog hfy;

            com.dji.mapkit.mapbox.offlinemap.view.RegionListView.1(RegionListView regionListView0, OfflineMapEditableDialog offlineMapEditableDialog0, OfflineRegion offlineRegion0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.dji.mapkit.mapbox.offlinemap.view.RegionListView.2 implements View.OnClickListener {
            final RegionListView hfF;
            final OfflineMapEditableDialog hfy;

            com.dji.mapkit.mapbox.offlinemap.view.RegionListView.2(OfflineMapEditableDialog offlineMapEditableDialog0) {
                RegionListView.this = regionListView0;
                this.hfy = offlineMapEditableDialog0;
                super();
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IRegionListView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, String s, double f) {
    }

    public void bYB() {
    }

    public void bYC() {
    }

    private void bYF() {
    }

    private void bYG() {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IRegionListView
    public void bYf() {
    }

    private void bx(Context context0) {
    }

    private ProgressBar by(Context context0) {
    }

    public void onDestroy() {
        RegionListHandler regionListHandler0 = this.hfD;
        if(regionListHandler0 != null) {
            regionListHandler0.onDestroy();
        }
    }

    public void onPause() {
    }

    class com.dji.mapkit.mapbox.offlinemap.view.RegionListView.3 {
        static final int[] hfg;

        static {
        }
    }

}

