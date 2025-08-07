package com.dji.mapkit.amap.offlinemap;

import android.content.Context;
import android.util.Log;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.widget.LinearLayout.LayoutParams;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.dji.mapkit.core.offlinemaps.ExtendPopupWindow.MenuItemClickListener;
import com.dji.mapkit.core.offlinemaps.OfflineMapDialog;
import com.dji.mapkit.core.offlinemaps.OfflineUtils;
import com.dji.mapkit.core.offlinemaps.PopupItem;

public class OfflineAmapDownloadedCity extends OfflineItem implements View.OnClickListener, View.OnLongClickListener {
    private static final String TAG;
    private static final int gSD;
    private MenuItemClickListener gSE;
    private OfflineMapCity gSq;

    static {
    }

    public OfflineAmapDownloadedCity(Context context0, AmapOfflineMapManager amapOfflineMapManager0) {
        super(context0, amapOfflineMapManager0);
        this.bRM();
        this.setOnClickListener(this);
        this.initListener();
    }

    static OfflineMapCity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineAmapDownloadedCity offlineAmapDownloadedCity0) {
        return offlineAmapDownloadedCity0.gSq;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, View view0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapCity offlineMapCity0) {
    }

    private boolean bRH() {
    }

    protected void bRM() {
        LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(-1, -1);
        this.gST.setLayoutParams(linearLayout$LayoutParams0);
    }

    public String getCityName() {
        return this.gSq == null ? null : this.gSq.getCity();
    }

    @Override  // com.dji.mapkit.amap.offlinemap.OfflineItem
    protected void initListener() {

        class com.dji.mapkit.amap.offlinemap.OfflineAmapDownloadedCity.1 implements MenuItemClickListener {
            final OfflineAmapDownloadedCity gSF;

            com.dji.mapkit.amap.offlinemap.OfflineAmapDownloadedCity.1(OfflineAmapDownloadedCity offlineAmapDownloadedCity0) {
            }

            @Override  // com.dji.mapkit.core.offlinemaps.ExtendPopupWindow$MenuItemClickListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PopupItem popupItem0) {
            }
        }

    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        int v = view0.getId();
        if(v == id.offline_map_download_item_iv) {
            Log.d("OfflineAmapDownloadedCity", "onClick: offline_map_download_item_iv");
            OfflineMapCity offlineMapCity0 = this.gSq;
            if(offlineMapCity0 != null) {
                switch(offlineMapCity0.getState()) {
                    case 0: {
                        this.pauseDownload();
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gSq);
                        break;
                    }
                    case 1: 
                    case 4: {
                        break;
                    }
                    case 7: {
                        try {
                            this.gSH.updateOfflineCityByCode(this.gSq.getCode());
                        }
                        catch(AMapException aMapException0) {
                            Log.d("OfflineAmapDownloadedCity", "onClick: updateOfflineCityByCode 未知的错误");
                        }
                        break;
                    }
                    default: {
                        if(this.bRH()) {
                            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gSq);
                        }
                        else {
                            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gSq);
                        }
                    }
                }
                Log.e("OfflineAmapDownloadedCity", this.gSq.getCity() + " " + this.gSq.getState());
                return;
            }
        }
        else if(v == id.offline_map_download_item_left) {
            Log.d("OfflineAmapDownloadedCity", "onClick: offline_map_download_item_left");
            OfflineMapCity offlineMapCity1 = this.gSq;
            if(offlineMapCity1 != null) {
                switch(offlineMapCity1.getState()) {
                    case 0: {
                        this.pauseDownload();
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gSq);
                        break;
                    }
                    case 3: {
                        if(!OfflineUtils.Illllllllllllllllllllll(this.mContext)) {
                            OfflineMapDialog offlineMapDialog0 = new OfflineMapDialog(this.mContext);
                            offlineMapDialog0.setTitle(string.offline_map_network_disconnected);
                            offlineMapDialog0.setContent(string.offline_map_network_disconnected_hint);
                            offlineMapDialog0.show();
                            break;
                        }
                    label_37:
                        if(this.bRH()) {
                            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gSq);
                        }
                        else {
                            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gSq);
                        }
                        break;
                    }
                    case 1: 
                    case 4: {
                        break;
                    }
                    case 7: {
                        try {
                            this.gSH.updateOfflineCityByCode(this.gSq.getCode());
                        }
                        catch(AMapException aMapException1) {
                            Log.d("OfflineAmapDownloadedCity", "onClick: updateOfflineCityByCode 未知的错误");
                        }
                        break;
                    }
                    default: {
                        goto label_37;
                    }
                }
                Log.e("OfflineAmapDownloadedCity", this.gSq.getCity() + " " + this.gSq.getState());
                return;
            }
        }
        else {
            Log.d("OfflineAmapDownloadedCity", "onClick: default " + v);
        }
    }

    @Override  // android.view.View$OnLongClickListener
    public boolean onLongClick(View view0) {
    }
}

