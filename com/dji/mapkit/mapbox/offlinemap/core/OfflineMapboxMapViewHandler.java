package com.dji.mapkit.mapbox.offlinemap.core;

import android.content.Context;
import com.dji.mapkit.mapbox.offlinemap.callback.OnDownloadTaskCallback;
import com.dji.mapkit.mapbox.offlinemap.common.DownloadTaskState;
import com.dji.mapkit.mapbox.offlinemap.status.MapboxOfflineMapDownloadStatus;
import com.mapbox.mapboxsdk.offline.OfflineManager.CreateOfflineRegionCallback;
import com.mapbox.mapboxsdk.offline.OfflineRegion;
import com.mapbox.mapboxsdk.offline.OfflineTilePyramidRegionDefinition;

public class OfflineMapboxMapViewHandler implements IMapDownloadListener {
    private IMapView heq;
    private OfflineRegion her;
    private Context mContext;

    public OfflineMapboxMapViewHandler(Context context0, IMapView iMapView0, IUIController iUIController0) {
        this.mContext = context0;
        this.heq = iMapView0;
        OfflineDownloadService.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iUIController0);
        MapboxOfflineMapDownloadStatus.getInstance().init(this.mContext);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapDownloadListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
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

    static IMapView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapViewHandler offlineMapboxMapViewHandler0) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapDownloadListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
        this.heq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(offlineRegion0, DownloadTaskState.PAUSE);
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapDownloadListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, String s) {
        MapboxOfflineMapDownloadStatus.getInstance().bYt();
        OfflineDownloadService.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(offlineRegion0, s);
    }

    static OfflineRegion Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapViewHandler offlineMapboxMapViewHandler0) {
    }

    static OfflineRegion Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapViewHandler offlineMapboxMapViewHandler0, OfflineRegion offlineRegion0) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapDownloadListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, OfflineTilePyramidRegionDefinition offlineTilePyramidRegionDefinition0) {

        class com.dji.mapkit.mapbox.offlinemap.core.OfflineMapboxMapViewHandler.1 implements CreateOfflineRegionCallback {
            final String hes;
            final OfflineMapboxMapViewHandler het;

            com.dji.mapkit.mapbox.offlinemap.core.OfflineMapboxMapViewHandler.1(OfflineMapboxMapViewHandler offlineMapboxMapViewHandler0, String s) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$CreateOfflineRegionCallback
            public void onCreate(OfflineRegion offlineRegion0) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$CreateOfflineRegionCallback
            public void onError(String s) {
            }
        }

    }

    public void bYp() {

        class com.dji.mapkit.mapbox.offlinemap.core.OfflineMapboxMapViewHandler.2 implements OnDownloadTaskCallback {
            final OfflineMapboxMapViewHandler het;

            com.dji.mapkit.mapbox.offlinemap.core.OfflineMapboxMapViewHandler.2(OfflineMapboxMapViewHandler offlineMapboxMapViewHandler0) {
            }

            @Override  // com.dji.mapkit.mapbox.offlinemap.callback.OnDownloadTaskCallback
            public void bYd() {
            }
        }

    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapDownloadListener
    public void yT(int v) {
    }
}

