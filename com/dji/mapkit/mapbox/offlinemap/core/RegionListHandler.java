package com.dji.mapkit.mapbox.offlinemap.core;

import android.content.Context;
import android.view.View;
import com.dji.mapkit.core.offlinemaps.ExtendPopupWindow.MenuItemClickListener;
import com.dji.mapkit.core.offlinemaps.PopupItem;
import com.dji.mapkit.mapbox.offlinemap.callback.OnDownloadTaskCallback;
import com.dji.mapkit.mapbox.offlinemap.callback.RegionListItemClickListener;
import com.dji.mapkit.mapbox.offlinemap.callback.RegionListItemLongClickListener;
import com.dji.mapkit.mapbox.offlinemap.common.DownloadTaskState;
import com.dji.mapkit.mapbox.offlinemap.utils.OfflineMapboxUtils;
import com.dji.mapkit.mapbox.offlinemap.view.adapter.OfflineMapboxRegionListAdapter;
import com.mapbox.mapboxsdk.offline.OfflineRegion.OfflineRegionUpdateMetadataCallback;
import com.mapbox.mapboxsdk.offline.OfflineRegion;

public class RegionListHandler implements MenuItemClickListener, RegionListItemClickListener, RegionListItemLongClickListener, IMapDownloadListener {
    private static final int gSD;
    private static final int heu;
    private static final int hev;
    private static final int hew;
    private static final int hex;
    private IRegionListView hey;
    private OfflineRegion hez;
    private Context mContext;

    public RegionListHandler(Context context0, IRegionListView iRegionListView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapDownloadListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
        this.hey.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(offlineRegion0, DownloadTaskState.FINISH_DELETE);
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapDownloadListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapDownloadListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapDownloadListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapDownloadListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, String s) {
        OfflineMapboxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(offlineRegion0, s, new OfflineRegionUpdateMetadataCallback() {
            final RegionListHandler heA;

            @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionUpdateMetadataCallback
            public void onError(String s) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionUpdateMetadataCallback
            public void onUpdate(byte[] arr_b) {
                this.heA.hey.bYf();
            }
        });
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapDownloadListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapDownloadListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, int v) {
    }

    static OfflineRegion Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RegionListHandler regionListHandler0) {
        return regionListHandler0.hez;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RegionListHandler regionListHandler0, OfflineRegion offlineRegion0) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.callback.RegionListItemLongClickListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z, boolean z1, boolean z2, OfflineRegion offlineRegion0) {
    }

    @Override  // com.dji.mapkit.core.offlinemaps.ExtendPopupWindow$MenuItemClickListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PopupItem popupItem0) {

        class com.dji.mapkit.mapbox.offlinemap.core.RegionListHandler.1 implements OnDownloadTaskCallback {
            final RegionListHandler heA;

            com.dji.mapkit.mapbox.offlinemap.core.RegionListHandler.1(RegionListHandler regionListHandler0) {
            }

            @Override  // com.dji.mapkit.mapbox.offlinemap.callback.OnDownloadTaskCallback
            public void bYd() {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxRegionListAdapter offlineMapboxRegionListAdapter0) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapDownloadListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
        this.hey.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(offlineRegion0, DownloadTaskState.START);
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.callback.RegionListItemClickListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, int v) {
    }

    public void onDestroy() {
        OfflineDownloadService.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapDownloadListener
    public void yT(int v) {
    }
}

