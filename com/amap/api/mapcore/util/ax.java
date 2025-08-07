package com.amap.api.mapcore.util;

import android.os.RemoteException;
import com.amap.api.maps.AMap.OnMultiPointClickListener;
import com.amap.api.maps.model.MultiPointOverlayOptions;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.MapConfig;
import java.util.List;

public class ax {
    de a;
    private List b;
    private OnMultiPointClickListener c;
    private IAMapDelegate d;

    public ax(IAMapDelegate iAMapDelegate0) {
    }

    private void a(av av0) throws RemoteException {
    }

    public de a() {
    }

    public IMultiPointOverlay a(MultiPointOverlayOptions multiPointOverlayOptions0) throws RemoteException {
    }

    public void a(aw aw0) {
    }

    public void a(OnMultiPointClickListener aMap$OnMultiPointClickListener0) {
        this.c = aMap$OnMultiPointClickListener0;
    }

    public void a(MapConfig mapConfig0, float[] arr_f, float[] arr_f1) {
    }

    public boolean a(IPoint iPoint0) {
    }

    public void b() {
    }

    public void c() {
        List list0;
        __monitor_enter(this);
        try {
            list0 = this.b;
            __monitor_enter(list0);
        }
        catch(Throwable throwable0) {
            goto label_10;
        }
        try {
            this.b.clear();
            __monitor_exit(list0);
            goto label_16;
        label_7:
            __monitor_exit(list0);
        }
        catch(Throwable throwable1) {
            goto label_7;
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable0) {
        }
        try {
        label_10:
            hd.c(throwable0, "MultiPointOverlayManagerLayer", "clear");
            throwable0.printStackTrace();
        }
        catch(Throwable throwable2) {
            __monitor_exit(this);
            throw throwable2;
        }
    label_16:
        __monitor_exit(this);
    }

    public void d() {
        IAMapDelegate iAMapDelegate0 = this.d;
        if(iAMapDelegate0 != null) {
            iAMapDelegate0.setRunLowFrame(false);
        }
    }
}

