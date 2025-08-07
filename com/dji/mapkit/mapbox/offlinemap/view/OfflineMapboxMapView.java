package com.dji.mapkit.mapbox.offlinemap.view;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.dji.mapkit.core.Mapkit;
import com.dji.mapkit.core.NetworkStateReceiver.OnNetworkStateChangeListener;
import com.dji.mapkit.core.NetworkStateReceiver;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.offlinemaps.OfflineMapEditableDialog;
import com.dji.mapkit.lbs.DJILocationManager;
import com.dji.mapkit.lbs.listener.DJILocationListener;
import com.dji.mapkit.mapbox.offlinemap.R.color;
import com.dji.mapkit.mapbox.offlinemap.R.id;
import com.dji.mapkit.mapbox.offlinemap.R.layout;
import com.dji.mapkit.mapbox.offlinemap.R.string;
import com.dji.mapkit.mapbox.offlinemap.common.DownloadTaskState;
import com.dji.mapkit.mapbox.offlinemap.core.IMapView;
import com.dji.mapkit.mapbox.offlinemap.core.IUIController;
import com.dji.mapkit.mapbox.offlinemap.core.OfflineDownloadService;
import com.dji.mapkit.mapbox.offlinemap.core.OfflineMapboxMapViewHandler;
import com.dji.mapkit.mapbox.offlinemap.utils.DeviceUtils;
import com.mapbox.mapboxsdk.annotations.Marker;
import com.mapbox.mapboxsdk.camera.CameraPosition.Builder;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.camera.CameraUpdateFactory;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.geometry.LatLngBounds;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap.OnCameraMoveStartedListener;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.OnMapReadyCallback;
import com.mapbox.mapboxsdk.offline.OfflineManager.ListOfflineRegionsCallback;
import com.mapbox.mapboxsdk.offline.OfflineManager;
import com.mapbox.mapboxsdk.offline.OfflineRegion;
import com.mapbox.mapboxsdk.offline.OfflineTilePyramidRegionDefinition;

public class OfflineMapboxMapView extends FrameLayout implements OnNetworkStateChangeListener, DJILocationListener, IMapView {
    private static final String TAG;
    private DJILocationManager dJO;
    public static final String heJ;
    public static final String heL;
    private MapView heX;
    private MapboxMap heY;
    private RegionSelectView heZ;
    private IUIController heg;
    private OfflineRegion her;
    private OfflineMapboxMapViewHandler hfd;
    private ProgressBar hfh;
    private static final LatLng hfi;
    private static final LatLng hfj;
    private static final int hfk;
    private long hfl;
    private Button hfm;
    private ProgressBar hfn;
    private OfflineManager hfo;
    private Marker hfp;
    private double hfq;
    private boolean hfr;
    private NetworkStateReceiver hfs;
    private boolean hft;
    private int hfu;
    private View.OnClickListener hfv;
    private boolean isConnected;
    private Context mContext;
    private Handler mHandler;
    private TextView mMessageTv;
    private ProgressBar mProgressBar;

    static {
    }

    public OfflineMapboxMapView(Context context0) {
    }

    public OfflineMapboxMapView(Context context0, Bundle bundle0, IUIController iUIController0) {
        super(context0);
        this.hfu = 80;
        this.hfv = new View.OnClickListener() {
            final OfflineMapboxMapView hfw;

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        };
        this.heg = iUIController0;
        this.hfd = new OfflineMapboxMapViewHandler(context0, this, this.heg);
        OfflineDownloadService.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hfd);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, bundle0);
    }

    public OfflineMapboxMapView(Context context0, AttributeSet attributeSet0) {
    }

    public OfflineMapboxMapView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.hfu = 80;
        this.hfv = new View.OnClickListener() {
            final OfflineMapboxMapView hfw;

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        };
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, null);
    }

    public OfflineMapboxMapView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    static String Jk() {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(Bundle bundle0) {

        class com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapView.1 implements OnMapReadyCallback {
            final OfflineMapboxMapView hfw;

            com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapView.1() {
                OfflineMapboxMapView.this = offlineMapboxMapView0;
                super();
            }

            @Override  // com.mapbox.mapboxsdk.maps.OnMapReadyCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0) {

                class com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapView.1.1 implements OnCameraMoveStartedListener {
                    final com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapView.1 hfx;

                    com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapView.1.1(com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapView.1 offlineMapboxMapView$10) {
                    }

                    @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnCameraMoveStartedListener
                    public void yW(int v) {
                    }
                }

            }
        }

    }

    public void Wwwwwwwwwwww(OfflineRegion offlineRegion0) {
        this.her = offlineRegion0;
        this.hfr = true;
        this.mProgressBar.setVisibility(0);
        this.hfm.setText(string.offline_map_cancel_text);
        this.heY.cuw().setAllGesturesEnabled(false);
    }

    private void Wwwwwwwwwwwww(OfflineRegion offlineRegion0) {
        OfflineTilePyramidRegionDefinition offlineTilePyramidRegionDefinition0 = (OfflineTilePyramidRegionDefinition)offlineRegion0.cwU();
        LatLngBounds latLngBounds0 = offlineTilePyramidRegionDefinition0.getBounds();
        double f = offlineTilePyramidRegionDefinition0.getMinZoom();
        CameraPosition cameraPosition0 = new Builder().Wwwwwwwwwwwwwwwwwwwwww(latLngBounds0.cpZ()).Kkkkkkkkkkkkkkkk(f).cpO();
        this.heY.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUpdateFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraPosition0));
    }

    static OfflineRegion Wwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
        return offlineMapboxMapView0.her;
    }

    static boolean Wwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
    }

    static OfflineMapboxMapViewHandler Wwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
    }

    static OfflineTilePyramidRegionDefinition Wwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
        return offlineMapboxMapView0.hft;
    }

    static Button Wwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
    }

    static RegionSelectView Wwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
    }

    static MapboxMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
        return offlineMapboxMapView0.heY;
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0, double f) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0, long v) {
    }

    static ProgressBar Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0) {
        return offlineMapboxMapView0.hfn;
    }

    static MapboxMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0, MapboxMap mapboxMap0) {
    }

    static OfflineManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0, OfflineManager offlineManager0) {
        offlineMapboxMapView0.hfo = offlineManager0;
        return offlineManager0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Bundle bundle0) {
        this.mContext = context0;
        OfflineMapboxMapView.inflate(context0, layout.offline_map_maxbox_region_select_view, this);
        this.heX = (MapView)this.findViewById(id.mapbox_map_view);
        this.heZ = (RegionSelectView)this.findViewById(id.offline_map_region_select_view);
        this.hfm = (Button)this.findViewById(id.offline_map_download);
        this.mProgressBar = (ProgressBar)this.findViewById(id.offline_map_progress_bar);
        this.mMessageTv = (TextView)this.findViewById(id.offline_map_message_tv);
        this.hfm.setOnClickListener(this.hfv);
        this.mA(false);
        this.hfn = (ProgressBar)this.findViewById(id.offline_map_mapbox_loading_progress_bar);
        this.mHandler = new Handler();
        this.hfh = new ProgressBar(context0);
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = new FrameLayout.LayoutParams(-1, -2);
        frameLayout$LayoutParams0.gravity = 17;
        this.hfh.setLayoutParams(frameLayout$LayoutParams0);
        this.hfh.setVisibility(4);
        this.addView(this.hfh);
        this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(bundle0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapboxMapView offlineMapboxMapView0, boolean z) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, DownloadTaskState downloadTaskState0) {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, String s, int v) {
    }

    private boolean azb() {
    }

    public void bYA() {
    }

    public void bYB() {
    }

    public void bYC() {
    }

    static LatLng bYD() {
    }

    static LatLng bYE() {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapView
    public void bYe() {
        this.hfo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ListOfflineRegionsCallback() {
            final OfflineMapboxMapView hfw;

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$ListOfflineRegionsCallback
            public void onError(String s) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$ListOfflineRegionsCallback
            public void onList(OfflineRegion[] arr_offlineRegion) {
                OfflineMapEditableDialog offlineMapEditableDialog0 = new OfflineMapEditableDialog(this.hfw.getContext());
                offlineMapEditableDialog0.lT(true);
                offlineMapEditableDialog0.lU(true);
                offlineMapEditableDialog0.setTitle(string.offline_map_name_new_region_title);
                offlineMapEditableDialog0.mW(this.hfw.getResources().getString(string.offline_map_region_default_name, new Object[]{((int)(arr_offlineRegion.length + 1))}));
                offlineMapEditableDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(new View.OnClickListener(offlineMapEditableDialog0) {
                    final OfflineMapEditableDialog hfy;
                    final com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapView.5 hfz;

                    @Override  // android.view.View$OnClickListener
                    public void onClick(View view0) {
                    }
                });
                offlineMapEditableDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new View.OnClickListener(offlineMapEditableDialog0) {
                    final OfflineMapEditableDialog hfy;
                    final com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapView.5 hfz;

                    @Override  // android.view.View$OnClickListener
                    public void onClick(View view0) {
                        EditText editText0 = this.hfy.bSK();
                        DeviceUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Activity)OfflineMapboxMapView.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.hfz.hfw)), editText0);
                        this.hfy.cancel();
                        OfflineMapboxMapView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hfz.hfw, true);
                    }
                });
                offlineMapEditableDialog0.show();
            }
        });
    }

    private void bYx() {
        this.mHandler.removeCallbacksAndMessages(null);
        this.mHandler.postDelayed(new Runnable() {
            final OfflineMapboxMapView hfw;

            @Override
            public void run() {
            }
        }, 16L);
    }

    private void bYy() {

        class com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapView.3 implements DialogInterface.OnClickListener {
            final OfflineMapboxMapView hfw;

            com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapView.3(OfflineMapboxMapView offlineMapboxMapView0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }


        class com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapView.4 implements DialogInterface.OnClickListener {
            final OfflineMapboxMapView hfw;

            com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapView.4(OfflineMapboxMapView offlineMapboxMapView0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    private void bYz() {
    }

    private OfflineTilePyramidRegionDefinition getRegionDefinition() {
        RectF rectF0 = this.heZ.getSelectedRect();
        LatLng latLng0 = this.heY.bUS().Wwwwwwwwwwwww(new PointF(rectF0.left, rectF0.top));
        LatLng latLng1 = this.heY.bUS().Wwwwwwwwwwwww(new PointF(rectF0.right, rectF0.bottom));
        return new OfflineTilePyramidRegionDefinition("https://api.maptiler.com/maps/outdoor/style.json?key=" + Mapkit.bSc(), new com.mapbox.mapboxsdk.geometry.LatLngBounds.Builder().Wwwwwwwwwwwwwwwww(latLng0).Wwwwwwwwwwwwwwwww(latLng1).cqn(), this.heY.cuy().zoom, this.heY.cut(), this.getContext().getResources().getDisplayMetrics().density);
    }

    @Override  // com.dji.mapkit.core.NetworkStateReceiver$OnNetworkStateChangeListener
    public void lJ(boolean z) {
    }

    private void mA(boolean z) {
        this.hft = z;
        this.hfm.setEnabled(z);
        int v = z ? this.getResources().getColor(color.offline_map_mapbox_download_btn_enable_bg) : this.getResources().getColor(color.offline_map_mapbox_download_btn_disable_bg);
        this.hfm.setBackgroundColor(v);
    }

    public void onDestroy() {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onLocationChanged(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onLocationFailed(int v) {
    }

    public void onLowMemory() {
    }

    public void onPause() {
        MapView mapView0 = this.heX;
        if(mapView0 != null) {
            mapView0.onPause();
        }
        DJILocationManager dJILocationManager0 = this.dJO;
        if(dJILocationManager0 != null) {
            dJILocationManager0.onPause();
        }
        this.mContext.unregisterReceiver(this.hfs);
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onProcessTypeChanged(int v) {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onProviderDisabled(String s) {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onProviderEnabled(String s) {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onStatusChanged(String s, int v, Bundle bundle0) {
    }

    public void onStop() {
    }

    @Override  // com.dji.mapkit.mapbox.offlinemap.core.IMapView
    public void yT(int v) {
        this.mA(false);
        this.mMessageTv.setText(v);
        this.mProgressBar.setVisibility(8);
    }

    class com.dji.mapkit.mapbox.offlinemap.view.OfflineMapboxMapView.7 {
        static final int[] hfg;

        static {
        }
    }

}

