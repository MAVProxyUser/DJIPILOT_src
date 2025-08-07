package com.amap.api.mapcore.util;

import android.content.Context;
import android.os.RemoteException;
import com.amap.api.maps.model.TileOverlay;
import com.amap.api.maps.model.TileOverlayOptions;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.ITileOverlayDelegate;
import java.io.Serializable;
import java.util.Comparator;
import java.util.List;

public class ab {
    static class a implements Serializable, Comparator {
        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    List a;
    a b;
    List c;
    dc d;
    float[] e;
    private IAMapDelegate f;
    private Context g;

    public ab(Context context0, IAMapDelegate iAMapDelegate0) {
    }

    public TileOverlay a(TileOverlayOptions tileOverlayOptions0) throws RemoteException {
    }

    public IAMapDelegate a() {
        return this.f;
    }

    public void a(int v) {
    }

    public void a(ITileOverlayDelegate iTileOverlayDelegate0) {
    }

    public void a(String s) {
        dc dc0 = this.d;
        if(dc0 != null) {
            dc0.a(s);
        }
    }

    public void a(boolean z) {
    }

    public void b() {
    }

    public void b(boolean z) {
    }

    public boolean b(ITileOverlayDelegate iTileOverlayDelegate0) {
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }

    public Context f() {
    }

    public void g() {
        this.c();
        dc dc0 = this.d;
        if(dc0 != null) {
            dc0.onPause();
            this.d.destroy(false);
        }
        this.d = null;
    }

    public float[] h() {
    }

    public void i() {
    }

    private boolean j() {
    }
}

