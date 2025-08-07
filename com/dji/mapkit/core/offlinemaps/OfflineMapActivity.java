package com.dji.mapkit.core.offlinemaps;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;

public class OfflineMapActivity extends Activity {
    private boolean cgg;
    private OfflineMapView gVh;
    private boolean gVi;
    private boolean gVj;
    private View gVk;
    private boolean gVl;
    private ViewTreeObserver.OnGlobalLayoutListener mOnGlobalLayoutListener;

    public OfflineMapActivity() {
        this.mOnGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() {
            final OfflineMapActivity gVm;

            @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
            public void onGlobalLayout() {
                this.gVm.bSJ();
            }
        };
    }

    private void Wwww(Bundle bundle0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwww(View view0, MotionEvent motionEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IBinder iBinder0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z, boolean z1, boolean z2, boolean z3) {
    }

    private void bSJ() {
        this.getWindow().getDecorView().setSystemUiVisibility(0x1706);
    }

    @Override  // android.app.Activity
    public void onBackPressed() {
    }

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    protected void onDestroy() {
    }

    @Override  // android.app.Activity
    public void onLowMemory() {
        super.onLowMemory();
        this.gVh.onLowMemory();
    }

    @Override  // android.app.Activity
    protected void onPause() {
    }

    @Override  // android.app.Activity
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
    }

    @Override  // android.app.Activity
    protected void onResume() {
    }

    @Override  // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle0) {
        super.onSaveInstanceState(bundle0);
        bundle0.putBoolean("offline_amap", this.gVi);
        bundle0.putBoolean("offline_mapbox", this.gVj);
        bundle0.putBoolean("offline_activity_full_screen", this.cgg);
        bundle0.putBoolean("offline_activity_orientation_landscape", this.gVl);
    }

    @Override  // android.app.Activity
    protected void onStart() {
        super.onStart();
        this.gVh.onStart();
    }

    @Override  // android.app.Activity
    protected void onStop() {
    }

    @Override  // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }
}

