package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.amap.api.maps.AMap.CommonInfoWindowAdapter;
import com.amap.api.maps.AMap.ImageInfoWindowAdapter;
import com.amap.api.maps.AMap.InfoWindowAdapter;
import com.amap.api.maps.AMap.MultiPositionInfoWindowAdapter;
import com.amap.api.maps.InfoWindowParams;
import com.amap.api.maps.model.BasePointOverlay;
import com.amap.api.maps.model.Marker;
import com.autonavi.base.amap.api.mapcore.BaseOverlayImp;
import com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction;

public class ar {
    InfoWindowAdapter a;
    CommonInfoWindowAdapter b;
    Context c;
    private boolean d;
    private View e;
    private TextView f;
    private TextView g;
    private Drawable h;
    private IInfoWindowAction i;
    private IInfoWindowAction j;
    private InfoWindowAdapter k;
    private CommonInfoWindowAdapter l;

    public ar(Context context0) {
    }

    static Drawable a(ar ar0) {
        return ar0.h;
    }

    static Drawable a(ar ar0, Drawable drawable0) {
    }

    static View a(ar ar0, View view0) {
    }

    static TextView a(ar ar0, TextView textView0) {
    }

    public View a(BasePointOverlay basePointOverlay0) {
    }

    public View a(Marker marker0) {
    }

    public void a(CommonInfoWindowAdapter aMap$CommonInfoWindowAdapter0) {
    }

    public void a(InfoWindowAdapter aMap$InfoWindowAdapter0) {
    }

    public void a(BaseOverlayImp baseOverlayImp0) throws RemoteException {
    }

    public void a(IInfoWindowAction iInfoWindowAction0) {
    }

    public void a(String s, String s1) {
        TextView textView0 = this.f;
        if(textView0 != null) {
            textView0.requestLayout();
            this.f.setText(s);
        }
        TextView textView1 = this.g;
        if(textView1 != null) {
            textView1.requestLayout();
            this.g.setText(s1);
        }
        View view0 = this.e;
        if(view0 != null) {
            view0.requestLayout();
        }
    }

    public boolean a() {
    }

    public boolean a(MotionEvent motionEvent0) {
    }

    static View b(ar ar0) {
    }

    static TextView b(ar ar0, TextView textView0) {
    }

    public View b(BasePointOverlay basePointOverlay0) {
        InfoWindowAdapter aMap$InfoWindowAdapter0 = this.a;
        if(aMap$InfoWindowAdapter0 != null) {
            return aMap$InfoWindowAdapter0.getInfoContents(((Marker)basePointOverlay0));
        }
        CommonInfoWindowAdapter aMap$CommonInfoWindowAdapter0 = this.b;
        if(aMap$CommonInfoWindowAdapter0 != null) {
            InfoWindowParams infoWindowParams0 = aMap$CommonInfoWindowAdapter0.getInfoWindowParams(basePointOverlay0);
            if(infoWindowParams0 != null) {
                return infoWindowParams0.getInfoContents();
            }
        }
        InfoWindowParams infoWindowParams1 = this.l.getInfoWindowParams(basePointOverlay0);
        return infoWindowParams1 == null ? null : infoWindowParams1.getInfoContents();
    }

    public View b(Marker marker0) {
        return this.a == null || !(this.a instanceof MultiPositionInfoWindowAdapter) ? null : ((MultiPositionInfoWindowAdapter)this.a).getOverturnInfoWindow(marker0);
    }

    public void b() {
    }

    public void b(IInfoWindowAction iInfoWindowAction0) {
    }

    static TextView c(ar ar0) {
    }

    public long c(BasePointOverlay basePointOverlay0) {
    }

    public View c(Marker marker0) {
        return this.a == null || !(this.a instanceof MultiPositionInfoWindowAdapter) ? null : ((MultiPositionInfoWindowAdapter)this.a).getOverturnInfoWindowClick(marker0);
    }

    public void c() {
    }

    static TextView d(ar ar0) {
        return ar0.g;
    }

    public IInfoWindowAction d() {
        IInfoWindowAction iInfoWindowAction3;
        IInfoWindowAction iInfoWindowAction2;
        IInfoWindowAction iInfoWindowAction1;
        IInfoWindowAction iInfoWindowAction0;
        synchronized(this) {
            if(this.a != null) {
                if((this.a instanceof ImageInfoWindowAdapter)) {
                    iInfoWindowAction0 = this.j;
                    return iInfoWindowAction0;
                }
                goto label_6;
            }
            goto label_10;
        }
        return iInfoWindowAction0;
        try {
        label_6:
            if((this.a instanceof MultiPositionInfoWindowAdapter)) {
                iInfoWindowAction1 = this.j;
                return iInfoWindowAction1;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return iInfoWindowAction1;
        try {
        label_10:
            if(this.b != null && this.b.getInfoWindowParams(null).getInfoWindowType() == 1) {
                iInfoWindowAction2 = this.j;
                return iInfoWindowAction2;
            }
            iInfoWindowAction3 = this.i;
            return iInfoWindowAction3;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return iInfoWindowAction2;
    }

    public void e() {
    }

    public boolean f() {
    }

    public Drawable g() {
    }

    class com.amap.api.mapcore.util.ar.1 implements InfoWindowAdapter {
        final ar a;

        com.amap.api.mapcore.util.ar.1() {
            ar.this = ar0;
            super();
        }

        @Override  // com.amap.api.maps.AMap$InfoWindowAdapter
        public View getInfoContents(Marker marker0) {
            return null;
        }

        @Override  // com.amap.api.maps.AMap$InfoWindowAdapter
        public View getInfoWindow(Marker marker0) {
        }
    }


    class com.amap.api.mapcore.util.ar.2 implements CommonInfoWindowAdapter {
        final ar a;
        private InfoWindowParams b;

        com.amap.api.mapcore.util.ar.2(ar ar0) {
        }

        @Override  // com.amap.api.maps.AMap$CommonInfoWindowAdapter
        public InfoWindowParams getInfoWindowParams(BasePointOverlay basePointOverlay0) {
        }
    }

}

