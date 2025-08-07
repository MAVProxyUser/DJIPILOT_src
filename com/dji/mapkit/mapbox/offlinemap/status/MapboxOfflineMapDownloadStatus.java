package com.dji.mapkit.mapbox.offlinemap.status;

import android.content.Context;
import android.content.SharedPreferences;
import com.mapbox.mapboxsdk.offline.OfflineManager.ListOfflineRegionsCallback;
import com.mapbox.mapboxsdk.offline.OfflineRegion;

public class MapboxOfflineMapDownloadStatus {
    static class SingletonHolder {
        private static final MapboxOfflineMapDownloadStatus heH;

        static {
            SingletonHolder.heH = new MapboxOfflineMapDownloadStatus(null);
        }

        static MapboxOfflineMapDownloadStatus bYu() {
        }
    }

    private Context context;
    private static final String heD;
    private static final String heE;

    private MapboxOfflineMapDownloadStatus() {
    }

    MapboxOfflineMapDownloadStatus(com.dji.mapkit.mapbox.offlinemap.status.MapboxOfflineMapDownloadStatus.1 mapboxOfflineMapDownloadStatus$10) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, boolean z) {
        this.bg(context0).edit().putBoolean(s, z).commit();
    }

    private long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, long v) {
        this.bg(context0).edit().putLong(s, v).commit();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxOfflineEmptyCallback mapboxOfflineEmptyCallback0) {

        class com.dji.mapkit.mapbox.offlinemap.status.MapboxOfflineMapDownloadStatus.1 implements ListOfflineRegionsCallback {
            final MapboxOfflineEmptyCallback heF;
            final MapboxOfflineMapDownloadStatus heG;

            com.dji.mapkit.mapbox.offlinemap.status.MapboxOfflineMapDownloadStatus.1(MapboxOfflineEmptyCallback mapboxOfflineEmptyCallback0) {
                MapboxOfflineMapDownloadStatus.this = mapboxOfflineMapDownloadStatus0;
                this.heF = mapboxOfflineEmptyCallback0;
                super();
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$ListOfflineRegionsCallback
            public void onError(String s) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$ListOfflineRegionsCallback
            public void onList(OfflineRegion[] arr_offlineRegion) {
            }
        }

    }

    public void Xxxxx(long v) {
        long v1 = this.bYs() + v;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.context, "MAPBOX_DOWNLOADING_TILE", v1);
    }

    public boolean bYr() {
    }

    public long bYs() {
    }

    public void bYt() {
        if(!this.bYr()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.context, "IS_DOWNLOADED_MAPBOX_OFFLINE_MAP", true);
        }
    }

    private SharedPreferences bg(Context context0) {
        return context0.getSharedPreferences("com.dji.industry.pilot", 0);
    }

    public void destroy() {
        this.context = null;
    }

    public static final MapboxOfflineMapDownloadStatus getInstance() {
    }

    public void init(Context context0) {
    }
}

