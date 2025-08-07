package com.amap.api.mapcore.util;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.amap.api.maps.model.TileOverlayOptions;
import com.amap.api.maps.model.TileProvider;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.interfaces.ITileOverlay;
import com.autonavi.base.ae.gmap.GLMapState;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.ITileOverlayDelegate;
import java.lang.ref.WeakReference;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;

public class dc implements ITileOverlayDelegate {
    public static class a implements Cloneable {
        public int a;
        public int b;
        public int c;
        public int d;
        public IPoint e;
        public int f;
        public boolean g;
        public FloatBuffer h;
        public Bitmap i;
        public com.amap.api.mapcore.util.et.a j;
        public int k;
        private IAMapDelegate l;
        private ab m;
        private er n;

        public a(int v, int v1, int v2, int v3, IAMapDelegate iAMapDelegate0, ab ab0, er er0) {
        }

        public a(a dc$a0) {
        }

        public a a() {
        }

        public void a(Bitmap bitmap0) {
            __monitor_enter(this);
            if(bitmap0 == null) {
                goto label_17;
            }
            else {
                try {
                    boolean z = bitmap0.isRecycled();
                }
                catch(Throwable throwable0) {
                    __monitor_exit(this);
                    throw throwable0;
                }
                if(z) {
                    goto label_17;
                }
                try {
                    this.j = null;
                    this.i = bitmap0;
                    this.l.setRunLowFrame(false);
                    goto label_25;
                }
                catch(Throwable throwable1) {
                }
                try {
                    hd.c(throwable1, "TileOverlayDelegateImp", "setBitmap");
                    throwable1.printStackTrace();
                    if(this.k < 3) {
                        ++this.k;
                        if(this.n != null) {
                            this.n.a(true, this);
                            goto label_25;
                        label_17:
                            if(this.k < 3) {
                                ++this.k;
                                if(this.n != null) {
                                    this.n.a(true, this);
                                }
                            }
                        }
                    }
                }
                catch(Throwable throwable0) {
                    __monitor_exit(this);
                    throw throwable0;
                }
            }
        label_25:
            __monitor_exit(this);
        }

        public void b() {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    static class b extends dq {
        private int d;
        private boolean e;
        private int f;
        private int g;
        private int h;
        private WeakReference i;
        private List j;
        private boolean k;
        private WeakReference l;
        private WeakReference m;

        public b(boolean z, IAMapDelegate iAMapDelegate0, int v, int v1, int v2, List list0, boolean z1, ab ab0, er er0) {
            this.f = 0x100;
            this.g = 0x100;
            this.h = 0;
            this.e = z;
            this.i = new WeakReference(iAMapDelegate0);
            this.f = v;
            this.g = v1;
            this.h = v2;
            this.j = list0;
            this.k = z1;
            this.l = new WeakReference(ab0);
            this.m = new WeakReference(er0);
        }

        @Override  // com.amap.api.mapcore.util.dq
        protected Object a(Object[] arr_object) {
        }

        protected List a(Void[] arr_void) {
        }

        @Override  // com.amap.api.mapcore.util.dq
        protected void a(Object object0) {
            this.a(((List)object0));
        }

        protected void a(List list0) {
            if(list0 == null) {
                return;
            }
            try {
                if(list0.size() <= 0) {
                    return;
                }
                dc.b(((IAMapDelegate)this.i.get()), list0, this.d, this.e, this.j, this.k, ((ab)this.l.get()), ((er)this.m.get()));
                list0.clear();
            }
            catch(Throwable throwable0) {
                throwable0.printStackTrace();
            }
        }
    }

    f a;
    private ab b;
    private TileProvider c;
    private Float d;
    private boolean e;
    private boolean f;
    private IAMapDelegate g;
    private static int h;
    private int i;
    private int j;
    private int k;
    private er l;
    private List m;
    private boolean n;
    private b o;
    private String p;
    private FloatBuffer q;

    static {
    }

    public dc(TileOverlayOptions tileOverlayOptions0, ab ab0, boolean z) {

        class com.amap.api.mapcore.util.dc.1 implements c {
            final dc a;

            com.amap.api.mapcore.util.dc.1() {
                dc.this = dc0;
                super();
            }

            @Override  // com.amap.api.mapcore.util.et$c
            public void a() {
            }
        }

    }

    static IAMapDelegate a(dc dc0) {
    }

    static ArrayList a(IAMapDelegate iAMapDelegate0, int v, int v1, int v2, int v3, ab ab0, er er0) {
    }

    private void a(int v, FloatBuffer floatBuffer0, FloatBuffer floatBuffer1) {
    }

    private void a(boolean z) {
    }

    private boolean a(a dc$a0) {
    }

    public void a() {
    }

    public void a(String s) {
    }

    private static String b(String s) {
    }

    private static ArrayList b(IAMapDelegate iAMapDelegate0, int v, int v1, int v2, int v3, ab ab0, er er0) {
        int v48;
        int v47;
        int v46;
        int v45;
        int v44;
        int v41;
        int v40;
        int v38;
        int v37;
        int v36;
        int v35;
        int v34;
        int v33;
        int v32;
        int v29;
        GLMapState gLMapState0 = iAMapDelegate0.getMapProjection();
        Rect rect0 = iAMapDelegate0.getMapConfig().getGeoRectangle().getRect();
        IPoint iPoint0 = IPoint.obtain();
        IPoint iPoint1 = IPoint.obtain();
        iPoint0.x = rect0.left;
        iPoint0.y = rect0.top;
        int v4 = Math.min(0x7FFFFFFF, iPoint0.x);
        int v5 = Math.max(0, iPoint0.x);
        int v6 = Math.min(0x7FFFFFFF, iPoint0.y);
        int v7 = Math.max(0, iPoint0.y);
        iPoint0.x = rect0.right;
        iPoint0.y = rect0.top;
        int v8 = Math.min(v4, iPoint0.x);
        int v9 = Math.max(v5, iPoint0.x);
        int v10 = Math.min(v6, iPoint0.y);
        int v11 = Math.max(v7, iPoint0.y);
        iPoint0.x = rect0.left;
        iPoint0.y = rect0.bottom;
        int v12 = Math.min(v8, iPoint0.x);
        int v13 = Math.max(v9, iPoint0.x);
        int v14 = Math.min(v10, iPoint0.y);
        int v15 = Math.max(v11, iPoint0.y);
        iPoint0.x = rect0.right;
        iPoint0.y = rect0.bottom;
        int v16 = Math.max(v13, iPoint0.x);
        int v17 = Math.max(v15, iPoint0.y);
        int v18 = 1 << 20 - v;
        int v19 = Math.min(v12, iPoint0.x) - v18 * v1;
        int v20 = Math.min(v14, iPoint0.y) - v18 * v2;
        gLMapState0.getMapGeoCenter(iPoint1);
        int v21 = (iPoint1.x >> 20 - v) / v1;
        int v22 = (iPoint1.y >> 20 - v) / v2;
        int v23 = v20;
        int v24 = v17;
        a dc$a0 = new a(v21, v22, v, v3, iAMapDelegate0, ab0, er0);
        dc$a0.e = IPoint.obtain((v21 << 20 - v) * v1, (v22 << 20 - v) * v2);
        iPoint0.recycle();
        iPoint1.recycle();
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(dc$a0);
        int v25 = 1;
        while(true) {
            int v26 = v21 - v25;
            int v27 = v26;
            int v28 = 0;
            while(true) {
                v29 = v21 + v25;
                if(v27 > v29) {
                    break;
                }
                int v30 = v22 + v25;
                int v31 = (v27 << 20 - v) * v1;
                IPoint iPoint2 = new IPoint(v31, (v30 << 20 - v) * v2);
                if(iPoint2.x < v16 && iPoint2.x > v19) {
                    if(iPoint2.y >= v24) {
                        goto label_73;
                    }
                    if(iPoint2.y > v23) {
                        if(v28 == 0) {
                            v28 = 1;
                        }
                        v32 = v21;
                        v33 = v26;
                        v34 = v24;
                        v35 = v27;
                        v36 = v31;
                        v37 = v23;
                        a dc$a1 = new a(v27, v30, v, v3, iAMapDelegate0, ab0, er0);
                        dc$a1.e = iPoint2;
                        arrayList0.add(dc$a1);
                        v38 = v28;
                    }
                    else {
                        v32 = v21;
                        v33 = v26;
                        v35 = v27;
                        v38 = v28;
                        v37 = v23;
                        v34 = v24;
                        v36 = v31;
                        goto label_86;
                    label_73:
                        v33 = v26;
                        v35 = v27;
                        v34 = v24;
                        v36 = v31;
                        v37 = v23;
                        goto label_84;
                    }
                }
                else {
                    v33 = v26;
                    v35 = v27;
                    v36 = v31;
                    v37 = v23;
                    v34 = v24;
                label_84:
                    v32 = v21;
                    v38 = v28;
                }
            label_86:
                int v39 = v22 - v25;
                IPoint iPoint3 = new IPoint(v36, (v39 << 20 - v) * v2);
                if(iPoint3.x >= v16 || iPoint3.x <= v19 || iPoint3.y >= v34) {
                    v40 = v38;
                    v41 = v37;
                }
                else if(iPoint3.y > v37) {
                    if(v38 == 0) {
                        v38 = 1;
                    }
                    v40 = v38;
                    v41 = v37;
                    a dc$a2 = new a(v35, v39, v, v3, iAMapDelegate0, ab0, er0);
                    dc$a2.e = iPoint3;
                    arrayList0.add(dc$a2);
                }
                else {
                    v40 = v38;
                    v41 = v37;
                }
                v28 = v40;
                v27 = v35 + 1;
                v24 = v34;
                v26 = v33;
                v23 = v41;
                v21 = v32;
            }
            int v42 = v22 + v25 - 1;
            while(v42 > v22 - v25) {
                int v43 = (v42 << 20 - v) * v2;
                IPoint iPoint4 = new IPoint((v29 << 20 - v) * v1, v43);
                if(iPoint4.x < v16 && iPoint4.x > v19 && iPoint4.y < v24 && iPoint4.y > v23) {
                    if(v28 == 0) {
                        v28 = 1;
                    }
                    v44 = v28;
                    v45 = v25;
                    v46 = v43;
                    v47 = v42;
                    v48 = v29;
                    a dc$a3 = new a(v29, v42, v, v3, iAMapDelegate0, ab0, er0);
                    dc$a3.e = iPoint4;
                    arrayList0.add(dc$a3);
                }
                else {
                    v45 = v25;
                    v47 = v42;
                    v46 = v43;
                    v48 = v29;
                    v44 = v28;
                }
                IPoint iPoint5 = new IPoint((v26 << 20 - v) * v1, v46);
                if(iPoint5.x < v16 && iPoint5.x > v19 && iPoint5.y < v24 && iPoint5.y > v23) {
                    if(v44 == 0) {
                        v44 = 1;
                    }
                    a dc$a4 = new a(v26, v47, v, v3, iAMapDelegate0, ab0, er0);
                    dc$a4.e = iPoint5;
                    arrayList0.add(dc$a4);
                }
                v28 = v44;
                v42 = v47 - 1;
                v25 = v45;
                v29 = v48;
            }
            if(v28 == 0) {
                return arrayList0;
            }
            ++v25;
            v24 = v24;
            v23 = v23;
            v21 = v21;
        }
        return arrayList0;
    }

    private void b() {
    }

    private static boolean b(IAMapDelegate iAMapDelegate0, List list0, int v, boolean z, List list1, boolean z1, ab ab0, er er0) {
    }

    private void c() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public void clearTileCache() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public void destroy(boolean z) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.ITileOverlayDelegate
    public void drawTiles() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public boolean equalsRemote(ITileOverlay iTileOverlay0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public String getId() {
        if(this.p == null) {
            this.p = dc.b("TileOverlay");
        }
        return this.p;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public float getZIndex() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public int hashCodeRemote() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public boolean isVisible() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.ITileOverlayDelegate
    public void onFling(boolean z) {
        if(this.n != z) {
            this.n = z;
            er er0 = this.l;
            if(er0 != null) {
                er0.b(z);
            }
        }
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.ITileOverlayDelegate
    public void onPause() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.ITileOverlayDelegate
    public void onResume() {
        er er0 = this.l;
        if(er0 != null) {
            er0.a(false);
        }
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.ITileOverlayDelegate
    public void reLoadTexture() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.ITileOverlayDelegate
    public void refresh(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public void remove() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public void setVisible(boolean z) {
        this.e = z;
        this.g.setRunLowFrame(false);
        if(z) {
            this.refresh(true);
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public void setZIndex(float f) {
    }
}

