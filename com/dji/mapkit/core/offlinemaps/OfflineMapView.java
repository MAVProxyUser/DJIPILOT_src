package com.dji.mapkit.core.offlinemaps;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public abstract class OfflineMapView {
    public Context context;
    public View dtP;
    protected static final int gVA;
    protected static final int gVB;
    public static final int gVC;
    public static final int gVD;
    public static final int gVE;
    public static final int gVF;
    public static final int gVG;
    public static final int gVH;
    public static final int gVI;
    public static final int gVJ;
    public static final int gVK;
    public static final int gVL;
    public static final int gVM;
    public ImageView gVN;
    protected ImageView gVO;
    protected TextView gVP;
    protected static final int gVz;

    protected abstract boolean Kkkkkkkkkkk();

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Bundle bundle0, View view0) {
    }

    protected void bpw() {
        String s = OfflineUtils.bj(this.context);
        this.gVP.setText(this.context.getResources().getString(string.offline_map_storage_space) + s);
    }

    protected abstract void onDestroy();

    protected abstract void onLowMemory();

    protected abstract void onPause();

    protected abstract void onResume();

    protected abstract void onStart();

    protected abstract void onStop();
}

