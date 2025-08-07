package com.dji.mapkit.amap.offlinemap;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.amap.api.maps.offlinemap.OfflineMapCity;

public abstract class OfflineItem {
    private String TAG;
    protected AmapOfflineMapManager gSH;
    protected TextView gSP;
    protected TextView gSQ;
    protected ImageView gSR;
    protected TextView gSS;
    protected View gST;
    protected View gSU;
    protected ProgressBar gSV;
    protected TextView gSW;
    protected View.OnClickListener gSX;
    protected boolean gSY;
    private Handler handler;
    protected Context mContext;

    public OfflineItem(Context context0, AmapOfflineMapManager amapOfflineMapManager0) {
        this.TAG = "OfflineItem";
        this.gSY = false;
        this.handler = new Handler() {
            final OfflineItem gSZ;

            {
                OfflineItem.this = offlineItem0;
                super();
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        };
        this.mContext = context0;
        this.initView();
        this.gSH = amapOfflineMapManager0;
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapCity offlineMapCity0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapCity offlineMapCity0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapCity offlineMapCity0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapCity offlineMapCity0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapCity offlineMapCity0) {
        Log.d(this.TAG, offlineMapCity0.getCity() + " displayExceptionStatus: ");
        this.gSS.setVisibility(8);
        this.gSW.setVisibility(4);
        this.gSV.setVisibility(8);
        this.gSR.setImageResource(drawable.offline_map_not_download);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapCity offlineMapCity0) {
        Log.d(this.TAG, offlineMapCity0.getCity() + " displayWaitingStatus: ");
        this.gSS.setVisibility(8);
        this.gSW.setTextColor(this.mContext.getResources().getColor(color.offline_map_mapbox_download_btn_enable_bg));
        this.gSW.setVisibility(0);
        this.gSV.setVisibility(8);
        this.gSW.setText(string.offline_map_waitting_text);
        this.gSR.setImageResource(drawable.offline_map_amap_downloading);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapCity offlineMapCity0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapCity offlineMapCity0) {
        Log.d(this.TAG, offlineMapCity0.getCity() + " displayDefault: ");
        this.gSS.setVisibility(8);
        this.gSR.setVisibility(0);
        this.gSV.setVisibility(8);
        this.gSW.setVisibility(8);
        this.gSR.setImageResource(drawable.offline_map_not_download);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapCity offlineMapCity0) {
    }

    public View bRN() {
        return this.gSU;
    }

    protected boolean bRO() {
    }

    protected void initListener() {
    }

    protected void initView() {
    }

    protected void pauseDownload() {
    }

    protected void setOnClickListener(View.OnClickListener view$OnClickListener0) {
    }
}

