package com.dji.mapkit.mapbox.offlinemap.view;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.dji.mapkit.mapbox.offlinemap.common.DownloadTaskState;
import com.dji.mapkit.mapbox.offlinemap.core.IMapView;
import com.dji.mapkit.mapbox.offlinemap.core.IUIController;
import com.dji.mapkit.mapbox.offlinemap.core.OfflineMapboxMapViewHandler;
import com.mapbox.mapboxsdk.geometry.LatLngBounds;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.OnMapReadyCallback;
import com.mapbox.mapboxsdk.offline.OfflineRegion;

public class OfflineMapboxMapDisplayView extends FrameLayout implements IMapView {
    private MapView heX;
    private MapboxMap heY;
    private RegionSelectView heZ;
    private IUIController heg;
    private OfflineRegion her;
    private OfflineRegion hfa;
    private String hfb;
    private int hfc;
    private OfflineMapboxMapViewHandler hfd;
    private TextView mMessageTv;
    private ProgressBar mProgressBar;

    public OfflineMapboxMapDisplayView(Context context0) {
    }

    public OfflineMapboxMapDisplayView(Context context0, Bundle bundle0, IUIController iUIController0) {
    }

    public OfflineMapboxMapDisplayView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, null);
    }

    public OfflineMapboxMapDisplayView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public OfflineMapboxMapDisplayView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(Bundle bundle0) {

        class com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapDisplayView.1 implements OnMapReadyCallback {
            final OfflineMapboxMapDisplayView hfe;

            com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapDisplayView.1(OfflineMapboxMapDisplayView offlineMapboxMapDisplayView0) {
            }

            @Override  // com.mapbox.mapboxsdk.maps.OnMapReadyCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0) {
            }
        }

    }

    private void Wwwwwwwwwwwww(OfflineRegion offlineRegion0) {

        class com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapDisplayView.2 implements Runnable {
            final OfflineMapboxMapDisplayView hfe;
            final LatLngBounds hff;

            com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapDisplayView.2(OfflineMapboxMapDisplayView offlineMapboxMapDisplayView0, LatLngBounds latLngBounds0) {
            }

            @Override
            public void run() {
            }
        }

    }

    static RegionSelectView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapDisplayView offlineMapboxMapDisplayView0) {
    }

    static MapboxMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapDisplayView offlineMapboxMapDisplayView0) {
        return offlineMapboxMapDisplayView0.heY;
    }

    static MapboxMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapDisplayView offlineMapboxMapDisplayView0, MapboxMap mapboxMap0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Bundle bundle0) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, DownloadTaskState downloadTaskState0) {
        switch(com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapDisplayView.3.hfg[downloadTaskState0.ordinal()]) {
            case 1: 
            case 2: {
                this.hfa = offlineRegion0;
                return;
            }
            case 3: 
            case 4: {
                this.mMessageTv.setText("");
                this.mProgressBar.setVisibility(8);
                this.hfa = null;
                this.hfc = 0;
                this.hfb = "";
                return;
            }
            case 5: 
            case 6: {
                return;
            }
            default: {
                this.mMessageTv.setText("");
                this.mProgressBar.setVisibility(8);
                this.hfc = 0;
                this.hfb = "";
                return;
            }
        }
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, String s, int v) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapView
    public void bYe() {
    }

    public void onDestroy() {
    }

    public void onLowMemory() {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public void setDisplayOfflineRegion(OfflineRegion offlineRegion0) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapView
    public void yT(int v) {
    }

    class com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapDisplayView.3 {
        static final int[] hfg;

        static {
        }
    }

}

