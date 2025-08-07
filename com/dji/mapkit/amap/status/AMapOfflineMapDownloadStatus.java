package com.dji.mapkit.amap.status;

import android.content.Context;
import android.content.SharedPreferences;
import com.amap.api.maps.offlinemap.OfflineMapManager.OfflineLoadedListener;
import com.amap.api.maps.offlinemap.OfflineMapManager.OfflineMapDownloadListener;
import com.amap.api.maps.offlinemap.OfflineMapManager;

public class AMapOfflineMapDownloadStatus implements OfflineLoadedListener, OfflineMapDownloadListener {
    static class SingletonHolder {
        private static final AMapOfflineMapDownloadStatus gTE;

        static {
            SingletonHolder.gTE = new AMapOfflineMapDownloadStatus();
        }

        static AMapOfflineMapDownloadStatus bSa() {
        }
    }

    private Context context;
    private static final String gTA;
    private static final String gTB;
    private AMapOfflineEmptyCalback gTC;
    private OfflineMapManager gTD;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, boolean z) {
        return this.bg(context0).getBoolean(s, z);
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AMapOfflineEmptyCalback aMapOfflineEmptyCalback0) {
    }

    public Boolean bRW() {
    }

    public void bRX() {
    }

    public void bRY() {
    }

    public int bRZ() {
    }

    private SharedPreferences bg(Context context0) {
        return context0.getSharedPreferences("com.dji.industry.pilot", 0);
    }

    public void destroy() {
    }

    public static final AMapOfflineMapDownloadStatus getInstance() {
        return SingletonHolder.bSa();
    }

    public void init(Context context0) {
    }

    @Override  // com.amap.api.maps.offlinemap.OfflineMapManager$OfflineMapDownloadListener
    public void onCheckUpdate(boolean z, String s) {
    }

    @Override  // com.amap.api.maps.offlinemap.OfflineMapManager$OfflineMapDownloadListener
    public void onDownload(int v, int v1, String s) {
    }

    @Override  // com.amap.api.maps.offlinemap.OfflineMapManager$OfflineMapDownloadListener
    public void onRemove(boolean z, String s, String s1) {
    }

    @Override  // com.amap.api.maps.offlinemap.OfflineMapManager$OfflineLoadedListener
    public void onVerifyComplete() {
    }
}

