package com.amap.api.mapcore.util;

import android.content.Context;
import android.os.Bundle;
import com.amap.api.maps.AMap;
import java.io.IOException;

public class bf extends jk implements a {
    private bu a;
    private bw b;
    private bz c;
    private Context d;
    private Bundle f;
    private boolean g;

    public bf(bz bz0, Context context0) {
    }

    public bf(bz bz0, Context context0, AMap aMap0) {
    }

    public void a() {
        this.g = true;
        bu bu0 = this.a;
        if(bu0 == null) {
            this.cancelTask();
        }
        else {
            bu0.b();
        }
        bw bw0 = this.b;
        if(bw0 != null) {
            bw0.a();
        }
    }

    public void b() {
        Bundle bundle0 = this.f;
        if(bundle0 != null) {
            bundle0.clear();
            this.f = null;
        }
    }

    @Override  // com.amap.api.mapcore.util.bu$a
    public void c() {
    }

    private String d() {
        return eq.c(this.d);
    }

    private void e() throws IOException {
    }

    @Override  // com.amap.api.mapcore.util.jk
    public void runTask() {
    }
}

