package com.amap.api.maps.offlinemap;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View.OnClickListener;
import android.view.View;
import com.amap.api.mapcore.util.fp;
import com.amap.api.mapcore.util.fq;
import com.amap.api.offlineservice.AMapPermissionActivity;
import com.amap.api.offlineservice.a;

public class OfflineMapActivity extends AMapPermissionActivity implements View.OnClickListener {
    private static int a;
    private a b;
    private fp c;
    private fp[] d;
    private int e;
    private fq f;

    static {
    }

    public OfflineMapActivity() {
        this.d = new fp[0x20];
        this.e = -1;
    }

    private void a(fp fp0) {
    }

    private boolean a(Bundle bundle0) {
    }

    private void b(fp fp0) {
    }

    private a c(fp fp0) {
    }

    public void closeScr() {
    }

    public void closeScr(Bundle bundle0) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.app.Activity
    public void onConfigurationChanged(Configuration configuration0) {
        try {
            super.onConfigurationChanged(configuration0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    protected void onDestroy() {
    }

    @Override  // android.app.Activity
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
    }

    @Override  // android.app.Activity
    protected void onPause() {
    }

    @Override  // com.amap.api.offlineservice.AMapPermissionActivity
    public void onResume() {
    }

    @Override  // android.app.Activity
    protected void onStart() {
        try {
            super.onStart();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    @Override  // android.app.Activity
    protected void onStop() {
    }

    public void showScr() {
        try {
            this.setContentView(this.b.c());
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }
}

