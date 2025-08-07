package com.dji.mapkit.mapbox.offlinemap.view;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager.widget.ViewPager;
import com.dji.mapkit.core.offlinemaps.OfflineMapView;
import com.dji.mapkit.mapbox.offlinemap.core.IUIController;
import com.dji.mapkit.mapbox.offlinemap.core.OfflineDownloadService;
import com.dji.mapkit.mapbox.offlinemap.utils.OfflineMapboxUtils;
import com.dji.mapkit.mapbox.offlinemap.view.adapter.MapboxOfflinePageAdapter;
import com.mapbox.mapboxsdk.offline.OfflineRegion;

public class OfflineMapMapboxViewWrap extends OfflineMapView implements OnPageChangeListener, IUIController {
    private static final String TAG;
    private ViewPager gTb;
    private ImageView gTi;
    private static final int heM;
    private TextView heN;
    private View heO;
    private MapboxOfflinePageAdapter heP;
    private OfflineMapboxMapView heQ;
    private OfflineMapboxMapDisplayView heR;
    private boolean heS;
    private RegionListView heT;
    int heU;
    OfflineRegion heV;
    OfflineRegion hej;
    private TextView mMessageTv;

    static {
    }

    @Override  // com.dji.mapkit.core.offlinemaps.OfflineMapView
    public boolean Kkkkkkkkkkk() {
        if(this.heS) {
            return true;
        }
        if(this.gTb.getCurrentItem() > 0) {
            this.gTb.setCurrentItem(this.gTb.getCurrentItem() - 1);
            if(this.gTb.getCurrentItem() == 0 && (OfflineDownloadService.bYl())) {
                this.hej = OfflineDownloadService.bYn();
                this.heQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hej, OfflineMapboxUtils.Wwwwwwwwwwwwwww(this.hej), OfflineDownloadService.bYm());
            }
            this.bYw();
            return true;
        }
        return false;
    }

    private void Www(Bundle bundle0) {

        class com.dji.mapkit.mapbox.offlinemap.view.OfflineMapMapboxViewWrap.1 implements View.OnClickListener {
            final OfflineMapMapboxViewWrap heW;

            com.dji.mapkit.mapbox.offlinemap.view.OfflineMapMapboxViewWrap.1() {
                OfflineMapMapboxViewWrap.this = offlineMapMapboxViewWrap0;
                super();
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.dji.mapkit.mapbox.offlinemap.view.OfflineMapMapboxViewWrap.2 implements View.OnClickListener {
            final OfflineMapMapboxViewWrap heW;

            com.dji.mapkit.mapbox.offlinemap.view.OfflineMapMapboxViewWrap.2(OfflineMapMapboxViewWrap offlineMapMapboxViewWrap0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
                if(OfflineMapMapboxViewWrap.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.heW).getCurrentItem() > 0) {
                    OfflineMapMapboxViewWrap.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.heW).setCurrentItem(OfflineMapMapboxViewWrap.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.heW).getCurrentItem() - 1);
                    if(OfflineMapMapboxViewWrap.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.heW).getCurrentItem() == 0 && (OfflineDownloadService.bYl())) {
                        this.heW.hej = OfflineDownloadService.bYn();
                        OfflineMapMapboxViewWrap.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.heW).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.heW.hej, OfflineMapboxUtils.Wwwwwwwwwwwwwww(this.heW.hej), OfflineDownloadService.bYm());
                    }
                }
                else {
                    ((Activity)OfflineMapMapboxViewWrap.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.heW)).finish();
                }
                OfflineMapMapboxViewWrap.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.heW);
            }
        }

    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapMapboxViewWrap offlineMapMapboxViewWrap0) {
    }

    static OfflineMapboxMapView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapMapboxViewWrap offlineMapMapboxViewWrap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapMapboxViewWrap offlineMapMapboxViewWrap0) {
    }

    static ViewPager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapMapboxViewWrap offlineMapMapboxViewWrap0) {
    }

    @Override  // com.dji.mapkit.core.offlinemaps.OfflineMapView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Bundle bundle0, View view0) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IUIController
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, int v) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IUIController
    public void bYg() {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IUIController
    public void bYh() {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IUIController
    public void bYi() {

        class com.dji.mapkit.mapbox.offlinemap.view.OfflineMapMapboxViewWrap.3 implements DialogInterface.OnClickListener {
            final OfflineMapMapboxViewWrap heW;

            com.dji.mapkit.mapbox.offlinemap.view.OfflineMapMapboxViewWrap.3() {
                OfflineMapMapboxViewWrap.this = offlineMapMapboxViewWrap0;
                super();
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    private void bYv() {
    }

    private void bYw() {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IUIController
    public View getCurrentView() {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IUIController
    public void iT(int v) {
    }

    @Override  // com.dji.mapkit.core.offlinemaps.OfflineMapView
    public void onDestroy() {
        OfflineMapboxMapView offlineMapboxMapView0 = this.heQ;
        if(offlineMapboxMapView0 != null) {
            offlineMapboxMapView0.onDestroy();
        }
        OfflineMapboxMapDisplayView offlineMapboxMapDisplayView0 = this.heR;
        if(offlineMapboxMapDisplayView0 != null) {
            offlineMapboxMapDisplayView0.onDestroy();
        }
        RegionListView regionListView0 = this.heT;
        if(regionListView0 != null) {
            regionListView0.onDestroy();
        }
        this.context = null;
    }

    @Override  // com.dji.mapkit.core.offlinemaps.OfflineMapView
    public void onLowMemory() {
        OfflineMapboxMapView offlineMapboxMapView0 = this.heQ;
        if(offlineMapboxMapView0 != null) {
            offlineMapboxMapView0.onLowMemory();
        }
        OfflineMapboxMapDisplayView offlineMapboxMapDisplayView0 = this.heR;
        if(offlineMapboxMapDisplayView0 != null) {
            offlineMapboxMapDisplayView0.onLowMemory();
        }
    }

    @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
    public void onPageScrollStateChanged(int v) {
    }

    @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
    public void onPageScrolled(int v, float f, int v1) {
    }

    @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
    public void onPageSelected(int v) {
        if(v == 0) {
            this.heQ.bYA();
        }
    }

    @Override  // com.dji.mapkit.core.offlinemaps.OfflineMapView
    public void onPause() {
        OfflineMapboxMapView offlineMapboxMapView0 = this.heQ;
        if(offlineMapboxMapView0 != null) {
            offlineMapboxMapView0.onPause();
        }
        OfflineMapboxMapDisplayView offlineMapboxMapDisplayView0 = this.heR;
        if(offlineMapboxMapDisplayView0 != null) {
            offlineMapboxMapDisplayView0.onPause();
        }
        RegionListView regionListView0 = this.heT;
        if(regionListView0 != null) {
            regionListView0.onPause();
        }
    }

    @Override  // com.dji.mapkit.core.offlinemaps.OfflineMapView
    public void onResume() {
    }

    @Override  // com.dji.mapkit.core.offlinemaps.OfflineMapView
    public void onStart() {
    }

    @Override  // com.dji.mapkit.core.offlinemaps.OfflineMapView
    public void onStop() {
    }
}

