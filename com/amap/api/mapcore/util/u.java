package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import android.view.MotionEvent;
import com.amap.api.maps.model.LatLngBounds.Builder;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.Text;
import com.amap.api.maps.model.TextOptions;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.base.amap.api.mapcore.BaseOverlayImp;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate;
import com.autonavi.base.amap.mapcore.MapConfig;
import java.io.Serializable;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class u {
    static class a implements Serializable, Comparator {
        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    IAMapDelegate a;
    float[] b;
    public d c;
    int d;
    int e;
    private List f;
    private List g;
    private List h;
    private a i;
    private boolean j;
    private IPoint k;
    private BaseOverlayImp l;
    private IMarkerDelegate m;
    private ew n;
    private ee o;
    private FloatBuffer p;
    private HandlerThread q;
    private Handler r;
    private int[] s;
    private Runnable t;

    public u(Context context0, IAMapDelegate iAMapDelegate0) {
    }

    static List a(u u0) {
    }

    private void a(int v) {
    }

    private void a(int v, int v1, int v2, int v3) {
    }

    private void a(int v, int v1, int v2, FloatBuffer floatBuffer0, MapConfig mapConfig0) {
        if(v != 0 && floatBuffer0 != null && v2 != 0) {
            if(this.c == null || (this.c.c())) {
                this.k();
            }
            if(this.c != null && this.d != 0 && this.c.c >= 0 && this.e != 0) {
                this.c.a();
                GLES20.glUniform1f(this.c.h, mapConfig0.getSR());
                GLES20.glEnableVertexAttribArray(this.c.b);
                GLES20.glBindBuffer(0x8892, this.d);
                GLES20.glVertexAttribPointer(this.c.b, 4, 0x1406, false, 36, 0);
                GLES20.glEnable(3042);
                GLES20.glBlendFunc(1, 0x303);
                GLES20.glActiveTexture(0x84C0);
                GLES20.glBindTexture(0xDE1, v);
                GLES20.glEnableVertexAttribArray(this.c.c);
                GLES20.glBindBuffer(0x8892, this.d);
                GLES20.glVertexAttribPointer(this.c.c, 2, 0x1406, false, 36, 16);
                GLES20.glEnableVertexAttribArray(this.c.g);
                GLES20.glBindBuffer(0x8892, this.d);
                GLES20.glVertexAttribPointer(this.c.g, 3, 0x1406, false, 36, 24);
                GLES20.glUniformMatrix4fv(this.c.a, 1, false, this.b(), 0);
                GLES20.glBindBuffer(0x8893, this.e);
                GLES20.glDrawElements(4, v2 * 6, 0x1403, 0);
                GLES20.glBindBuffer(0x8892, 0);
                GLES20.glBindBuffer(0x8893, 0);
                GLES20.glBindTexture(0xDE1, 0);
                GLES20.glDisableVertexAttribArray(this.c.b);
                GLES20.glDisableVertexAttribArray(this.c.c);
                GLES20.glDisable(3042);
                GLES20.glUseProgram(0);
            }
        }
    }

    public Marker a(MarkerOptions markerOptions0) throws RemoteException {
        if(markerOptions0 == null) {
            return null;
        }
        cu cu0 = new cu(markerOptions0, this);
        List list0 = this.f;
        synchronized(list0) {
            this.d(cu0);
            ea.a(this.f.size());
            return new Marker(cu0);
        }
    }

    public Text a(TextOptions textOptions0) throws RemoteException {
    }

    public BaseOverlayImp a(MotionEvent motionEvent0) {
    }

    public IOverlayImageDelegate a(String s) throws RemoteException {
        List list0 = this.f;
        synchronized(list0) {
            int v = this.f.size();
            for(int v1 = 0; v1 < v; ++v1) {
                IOverlayImageDelegate iOverlayImageDelegate0 = (IOverlayImageDelegate)this.f.get(v1);
                if(iOverlayImageDelegate0 != null && (iOverlayImageDelegate0.getId().equals(s))) {
                    return iOverlayImageDelegate0;
                }
            }
            return null;
        }
    }

    public ArrayList a(ArrayList arrayList0, boolean z) throws RemoteException {

        class com.amap.api.mapcore.util.u.1 implements Runnable {
            final Builder a;
            final u b;

            com.amap.api.mapcore.util.u.1(u u0, Builder latLngBounds$Builder0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void a() {
    }

    public void a(x x0) {
    }

    public void a(BaseOverlayImp baseOverlayImp0) {
    }

    public void a(IMarkerDelegate iMarkerDelegate0) {
        try {
            if(this.m != null) {
                if(iMarkerDelegate0 != null && (iMarkerDelegate0.getId().equals(this.m.getId()))) {
                    return;
                }
                this.m.setOnTap(false);
            }
            if(!this.f.contains(iMarkerDelegate0)) {
                return;
            }
            if(iMarkerDelegate0 != null) {
                iMarkerDelegate0.setOnTap(true);
            }
            this.m = iMarkerDelegate0;
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "MapOverlayImageView", "set2Top");
        }
    }

    public void a(boolean z) {
    }

    public boolean a(Bitmap bitmap0, x x0) {
    }

    public boolean a(IOverlayImageDelegate iOverlayImageDelegate0) {
    }

    static void b(u u0) {
    }

    public void b(IOverlayImageDelegate iOverlayImageDelegate0) {
    }

    public void b(String s) {
    }

    public boolean b(MotionEvent motionEvent0) throws RemoteException {
    }

    public float[] b() {
    }

    public IAMapDelegate c() {
        return this.a;
    }

    public boolean c(IOverlayImageDelegate iOverlayImageDelegate0) {
    }

    private void d(IOverlayImageDelegate iOverlayImageDelegate0) {
        try {
            this.f.add(iOverlayImageDelegate0);
            this.f();
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "MapOverlayImageView", "addMarker");
        }
    }

    public BaseOverlayImp d() {
    }

    public List e() {
    }

    public void f() {
    }

    protected int g() {
    }

    public void h() {
    }

    public void i() {
    }

    private void j() {
        try {
            Collections.sort(this.f, this.i);
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "MapOverlayImageView", "changeOverlayIndex");
        }
    }

    private void k() {
    }

    class com.amap.api.mapcore.util.u.2 implements Runnable {
        final u a;

        com.amap.api.mapcore.util.u.2(u u0) {
        }

        @Override
        public void run() {
        }
    }

}

