package com.dji.mapkit.amap.offlinemap;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.EditText;
import android.widget.ExpandableListView.OnGroupClickListener;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager.widget.ViewPager;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import com.dji.mapkit.core.offlinemaps.OfflineMapDialog;
import com.dji.mapkit.core.offlinemaps.OfflineMapView;
import java.util.List;

public class OfflineMapAmapViewWrap extends OfflineMapView implements OnPageChangeListener, AmapOfflineMapInitListener {
    private String TAG;
    private AmapOfflineMapManager gSH;
    private OnUpgradeFoundListener gSx;
    private TextView gTa;
    private ViewPager gTb;
    private ExpandableListView gTc;
    private ListView gTd;
    private EditText gTe;
    private ImageView gTf;
    private View gTg;
    private TextView gTh;
    private ImageView gTi;
    private OfflineAmapListAdapter gTj;
    private OfflineAmapDownloadedAdapter gTk;
    private PagerAdapter gTl;
    private ProgressDialog gTm;
    OfflineMapDialog gTn;
    private boolean gTo;
    private ExpandableListView.OnGroupClickListener gTp;
    private final Handler mHandler;

    public OfflineMapAmapViewWrap() {
        this.TAG = "OfflineAmapMapManager";
        this.gTe = null;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.gTp = new ExpandableListView.OnGroupClickListener() {
            final OfflineMapAmapViewWrap gTq;

            @Override  // android.widget.ExpandableListView$OnGroupClickListener
            public boolean onGroupClick(ExpandableListView expandableListView0, View view0, int v, long v1) {
            }
        };
        this.gSx = new OnUpgradeFoundListener() {
            final OfflineMapAmapViewWrap gTq;

            @Override  // com.dji.mapkit.amap.offlinemap.OfflineAmapDownloadedAdapter$OnUpgradeFoundListener
            public void bRL() {
            }
        };
    }

    public void ED() {
    }

    private void Hz() {
        this.gTm = new ProgressDialog(this.context);
        this.gTm.setMessage(this.context.getResources().getString(string.offline_map_get_offlinecity_list));
        this.gTm.setProgressStyle(0);
        this.gTm.setCancelable(false);
        this.gTm.getWindow().setGravity(17);
        this.gTm.show();
    }

    @Override  // com.dji.mapkit.core.offlinemaps.OfflineMapView
    public boolean Kkkkkkkkkkk() {
    }

    static String Wwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
    }

    static Context Wwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
    }

    static AmapOfflineMapManager Wwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
        offlineMapAmapViewWrap0.bRR();
    }

    static EditText Wwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
        return offlineMapAmapViewWrap0.dtP;
    }

    static OfflineAmapListAdapter Wwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
    }

    static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
    }

    static OfflineAmapDownloadedAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapProvince offlineMapProvince0) {
    }

    static ViewPager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
        return offlineMapAmapViewWrap0.gTb;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapProvince offlineMapProvince0) {

        class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.12 implements View.OnClickListener {
            final OfflineMapAmapViewWrap gTq;
            final String gTr;

            com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.12(OfflineMapAmapViewWrap offlineMapAmapViewWrap0, String s) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0, List list0) {
        offlineMapAmapViewWrap0.dl(list0);
    }

    static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0, List list0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0, OfflineMapProvince offlineMapProvince0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0, List list0) {
    }

    @Override  // com.dji.mapkit.core.offlinemaps.OfflineMapView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Bundle bundle0, View view0) {
    }

    @Override  // com.dji.mapkit.amap.offlinemap.AmapOfflineMapManager$AmapOfflineMapInitListener
    public void bRE() {
    }

    private void bRP() {
    }

    private void bRQ() {
    }

    private void bRR() {
        List list0 = this.gSH.bRy();
        if(list0 != null && list0.size() > 0) {
            int v = this.bRT();
            if(v == 2) {
                this.showDialog(101);
                return;
            }
            switch(v) {
                case -1: {
                    this.showDialog(102);
                    return;
                }
                case 1: {
                    break;
                }
                default: {
                    return;
                }
            }
            this.dk(list0);
            return;
        }
    }

    private void bRS() {
    }

    private int bRT() {
    }

    private void bRU() {

        class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.14 implements View.OnClickListener {
            final OfflineMapAmapViewWrap gTq;

            com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.14() {
                OfflineMapAmapViewWrap.this = offlineMapAmapViewWrap0;
                super();
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {

                class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.14.1 implements Runnable {
                    final com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.14 gTs;

                    com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.14.1(com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.14 offlineMapAmapViewWrap$140) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }


        class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.15 implements Runnable {
            final OfflineMapAmapViewWrap gTq;

            com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.15(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void bRV() {
    }

    private void bjc() {

        class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.16 implements Runnable {
            final OfflineMapAmapViewWrap gTq;

            com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.16() {
                OfflineMapAmapViewWrap.this = offlineMapAmapViewWrap0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    private void dk(List list0) {
    }

    private void dl(List list0) {
    }

    private void dm(List list0) {

        class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.9 implements StopCallback {
            final OfflineMapAmapViewWrap gTq;
            ProgressDialog gTt;

            com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.9(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
            }

            @Override  // com.dji.mapkit.amap.offlinemap.AmapOfflineMapManager$StopCallback
            public void bRF() {
                this.gTt = new ProgressDialog(this.gTq.context);
                this.gTt.setMessage(OfflineMapAmapViewWrap.Wwwwwwwwwwwwwwwwwww(this.gTq).getResources().getString(string.offline_map_pausing_text));
                this.gTt.setProgressStyle(0);
                this.gTt.setCancelable(false);
                this.gTt.getWindow().setGravity(17);
                this.gTt.show();
            }

            @Override  // com.dji.mapkit.amap.offlinemap.AmapOfflineMapManager$StopCallback
            public void onStopped() {
            }
        }

    }

    private void init() {
    }

    private void initView() {

        class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.1 implements View.OnClickListener {
            final OfflineMapAmapViewWrap gTq;

            com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.1(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.2 implements View.OnClickListener {
            final OfflineMapAmapViewWrap gTq;

            com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.2() {
                OfflineMapAmapViewWrap.this = offlineMapAmapViewWrap0;
                super();
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.3 implements View.OnClickListener {
            final OfflineMapAmapViewWrap gTq;

            com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.3(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.4 implements View.OnClickListener {
            final OfflineMapAmapViewWrap gTq;

            com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.4(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.5 implements View.OnClickListener {
            final OfflineMapAmapViewWrap gTq;

            com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.5(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.6 implements View.OnClickListener {
            final OfflineMapAmapViewWrap gTq;

            com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.6(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
                OfflineMapAmapViewWrap.Wwwwwwwwwwwwwwwwwwwwwww(this.gTq);
            }
        }


        class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.7 implements View.OnClickListener {
            final OfflineMapAmapViewWrap gTq;

            com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.7(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.8 implements View.OnClickListener {
            final OfflineMapAmapViewWrap gTq;

            com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.8(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
                OfflineMapAmapViewWrap.Wwwwwwwwwwwwwwwwwwwww(this.gTq);
            }
        }

    }

    private void mN(String s) {
        com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.13 offlineMapAmapViewWrap$130 = new Runnable(s) {
            final OfflineMapAmapViewWrap gTq;
            final String gTr;

            {
                OfflineMapAmapViewWrap.this = offlineMapAmapViewWrap0;
                this.gTr = s;
                super();
            }

            @Override
            public void run() {
                if(OfflineMapAmapViewWrap.Wwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap.this) != null && OfflineMapAmapViewWrap.Wwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap.this) != null) {
                    try {
                        OfflineMapAmapViewWrap.Wwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap.this).downloadByProvinceName(this.gTr);
                        OfflineMapAmapViewWrap.Wwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap.this).notifyDataSetChanged();
                    }
                    catch(AMapException unused_ex) {
                    }
                }
            }
        };
        this.mHandler.post(offlineMapAmapViewWrap$130);
    }

    @Override  // com.dji.mapkit.core.offlinemaps.OfflineMapView
    public void onDestroy() {
    }

    @Override  // com.dji.mapkit.core.offlinemaps.OfflineMapView
    public void onLowMemory() {
    }

    @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
    public void onPageScrollStateChanged(int v) {
    }

    @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
    public void onPageScrolled(int v, float f, int v1) {
    }

    @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
    public void onPageSelected(int v) {
        switch(v) {
            case 0: {
                this.gTj.notifyDataSetChanged();
                this.dtP.findViewById(id.offline_map_search).setVisibility(0);
                this.gTg.setVisibility(8);
                return;
            }
            case 1: {
                this.gTk.bRI();
                this.dtP.findViewById(id.offline_map_search).setVisibility(8);
                this.gTg.setVisibility(0);
                return;
            }
            case 2: {
                this.dtP.findViewById(id.offline_map_search).setVisibility(0);
                this.gTg.setVisibility(8);
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // com.dji.mapkit.core.offlinemaps.OfflineMapView
    public void onPause() {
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

    private void showDialog(int v) {

        class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.10 implements View.OnClickListener {
            final OfflineMapAmapViewWrap gTq;

            com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.10(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.11 implements View.OnClickListener {
            final OfflineMapAmapViewWrap gTq;

            com.dji.mapkit.amap.offlinemap.OfflineMapAmapViewWrap.11(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }
}

