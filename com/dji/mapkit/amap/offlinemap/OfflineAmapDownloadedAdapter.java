package com.dji.mapkit.amap.offlinemap;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.dji.mapkit.core.offlinemaps.FilterResults;
import java.util.ArrayList;
import java.util.List;

public class OfflineAmapDownloadedAdapter extends BaseAdapter implements TextWatcher {
    interface OnUpgradeFoundListener {
        void bRL();
    }

    public final class ViewHolder {
        public OfflineAmapDownloadedCity gSC;
        final OfflineAmapDownloadedAdapter gSz;

        public ViewHolder(OfflineAmapDownloadedAdapter offlineAmapDownloadedAdapter0) {
        }
    }

    private String TAG;
    private AmapOfflineMapManager gSt;
    private List gSu;
    private List gSv;
    private List gSw;
    private OnUpgradeFoundListener gSx;
    private Context mContext;

    public OfflineAmapDownloadedAdapter(Context context0, AmapOfflineMapManager amapOfflineMapManager0) {
        this.TAG = "OfflineDownAdaper";
        this.gSu = new ArrayList();
        this.gSv = new ArrayList();
        this.gSw = new ArrayList();
        this.mContext = context0;
        this.gSt = amapOfflineMapManager0;
        this.bRJ();
    }

    protected FilterResults Illlllllllllllllllllll(CharSequence charSequence0) {
        FilterResults filterResults0 = new FilterResults();
        ArrayList arrayList0 = new ArrayList();
        String s = charSequence0.toString().trim();
        Log.d(this.TAG, "performFiltering: fiterString = " + s);
        if(TextUtils.isEmpty(s)) {
            arrayList0.clear();
            arrayList0.addAll(this.gSv);
        }
        else {
            for(Object object0: this.gSv) {
                OfflineMapCity offlineMapCity0 = (OfflineMapCity)object0;
                if(!offlineMapCity0.getCity().contains(s) && !offlineMapCity0.getPinyin().contains(s) && !offlineMapCity0.getJianpin().contains(s)) {
                    continue;
                }
                arrayList0.add(offlineMapCity0);
            }
        }
        filterResults0.values = arrayList0;
        filterResults0.count = arrayList0.size();
        return filterResults0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnUpgradeFoundListener offlineAmapDownloadedAdapter$OnUpgradeFoundListener0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineAmapDownloadedAdapter offlineAmapDownloadedAdapter0, FilterResults filterResults0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterResults filterResults0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnUpgradeFoundListener offlineAmapDownloadedAdapter$OnUpgradeFoundListener0) {
        this.gSx = offlineAmapDownloadedAdapter$OnUpgradeFoundListener0;
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
    }

    public void bRI() {
        if(this.gSu.size() != this.gSt.bRy().size() + this.gSt.bRz().size()) {
            Log.d(this.TAG, "notifyDataChange: ");
            this.gSu.clear();
            this.gSv.clear();
            for(Object object0: this.gSt.bRy()) {
                OfflineMapCity offlineMapCity0 = (OfflineMapCity)object0;
                if(this.gSu.contains(offlineMapCity0)) {
                    continue;
                }
                this.gSu.add(offlineMapCity0);
            }
            for(Object object1: this.gSt.bRz()) {
                OfflineMapCity offlineMapCity1 = (OfflineMapCity)object1;
                if(this.gSu.contains(offlineMapCity1)) {
                    continue;
                }
                this.gSu.add(offlineMapCity1);
            }
            this.gSv.addAll(this.gSu);
        }
        this.notifyDataSetChanged();
    }

    private void bRJ() {
        synchronized(this) {
            if(this.gSu != null) {
                this.gSu.clear();
                this.gSu.addAll(this.gSt.bRz());
                this.gSu.addAll(this.gSt.bRy());
            }
            if(this.gSv != null) {
                this.gSv.clear();
                this.gSv.addAll(this.gSu);
            }
            for(Object object0: this.gSu) {
                OfflineMapCity offlineMapCity0 = (OfflineMapCity)object0;
                if(offlineMapCity0.getState() != 7) {
                    continue;
                }
                this.gSw.add(offlineMapCity0);
            }
            this.notifyDataSetChanged();
        }
    }

    public List bRK() {
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.widget.Adapter
    public int getCount() {
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
    }

    @Override  // android.widget.BaseAdapter
    public int getItemViewType(int v) {
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {

        class com.dji.mapkit.amap.offlinemap.OfflineAmapDownloadedAdapter.1 implements Runnable {
            final String gSy;
            final OfflineAmapDownloadedAdapter gSz;

            com.dji.mapkit.amap.offlinemap.OfflineAmapDownloadedAdapter.1(OfflineAmapDownloadedAdapter offlineAmapDownloadedAdapter0, String s) {
            }

            @Override
            public void run() {

                class com.dji.mapkit.amap.offlinemap.OfflineAmapDownloadedAdapter.1.1 implements Runnable {
                    final FilterResults gSA;
                    final com.dji.mapkit.amap.offlinemap.OfflineAmapDownloadedAdapter.1 gSB;

                    com.dji.mapkit.amap.offlinemap.OfflineAmapDownloadedAdapter.1.1(com.dji.mapkit.amap.offlinemap.OfflineAmapDownloadedAdapter.1 offlineAmapDownloadedAdapter$10, FilterResults filterResults0) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }
}

