package com.amap.api.offlineservice;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.amap.api.maps.offlinemap.OfflineMapActivity;

public abstract class a {
    protected OfflineMapActivity a;

    public int a(float f) {
        return this.a == null ? ((int)f) : ((int)(f * (((float)this.a.getResources().getDisplayMetrics().densityDpi) / 160.0f) + 0.5f));
    }

    public abstract void a();

    public void a(Bundle bundle0) {
        this.a.showScr();
    }

    public abstract void a(View arg1);

    public void a(OfflineMapActivity offlineMapActivity0) {
    }

    public boolean b() {
        return true;
    }

    public abstract RelativeLayout c();

    public abstract void d();

    public void e() {
    }

    public void f() {
    }

    public void g() {
    }

    public void h() {
    }
}

