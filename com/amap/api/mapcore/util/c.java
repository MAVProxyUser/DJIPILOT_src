package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import com.amap.api.maps.AMap.CancelableCallback;
import com.amap.api.maps.AMap.CommonInfoWindowAdapter;
import com.amap.api.maps.AMap.InfoWindowAdapter;
import com.amap.api.maps.AMap.OnCacheRemoveListener;
import com.amap.api.maps.AMap.OnCameraChangeListener;
import com.amap.api.maps.AMap.OnIndoorBuildingActiveListener;
import com.amap.api.maps.AMap.OnInfoWindowClickListener;
import com.amap.api.maps.AMap.OnMapClickListener;
import com.amap.api.maps.AMap.OnMapLoadedListener;
import com.amap.api.maps.AMap.OnMapLongClickListener;
import com.amap.api.maps.AMap.OnMapScreenShotListener;
import com.amap.api.maps.AMap.OnMapTouchListener;
import com.amap.api.maps.AMap.OnMarkerClickListener;
import com.amap.api.maps.AMap.OnMarkerDragListener;
import com.amap.api.maps.AMap.OnMultiPointClickListener;
import com.amap.api.maps.AMap.OnMyLocationChangeListener;
import com.amap.api.maps.AMap.OnPOIClickListener;
import com.amap.api.maps.AMap.OnPolylineClickListener;
import com.amap.api.maps.AMap.onMapPrintScreenListener;
import com.amap.api.maps.CameraUpdate;
import com.amap.api.maps.CustomRenderer;
import com.amap.api.maps.InfoWindowAnimationManager;
import com.amap.api.maps.LocationSource;
import com.amap.api.maps.Projection;
import com.amap.api.maps.UiSettings;
import com.amap.api.maps.model.AMapCameraInfo;
import com.amap.api.maps.model.AMapGestureListener;
import com.amap.api.maps.model.Arc;
import com.amap.api.maps.model.ArcOptions;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BuildingOverlay;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.Circle;
import com.amap.api.maps.model.CircleOptions;
import com.amap.api.maps.model.CrossOverlay;
import com.amap.api.maps.model.CrossOverlayOptions;
import com.amap.api.maps.model.CustomMapStyleOptions;
import com.amap.api.maps.model.GL3DModel;
import com.amap.api.maps.model.GL3DModelOptions;
import com.amap.api.maps.model.GroundOverlay;
import com.amap.api.maps.model.GroundOverlayOptions;
import com.amap.api.maps.model.HeatMapLayer;
import com.amap.api.maps.model.HeatMapLayerOptions;
import com.amap.api.maps.model.HeatmapTileProvider;
import com.amap.api.maps.model.IndoorBuildingInfo;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.MultiPointOverlay;
import com.amap.api.maps.model.MultiPointOverlayOptions;
import com.amap.api.maps.model.MyLocationStyle;
import com.amap.api.maps.model.MyTrafficStyle;
import com.amap.api.maps.model.NavigateArrow;
import com.amap.api.maps.model.NavigateArrowOptions;
import com.amap.api.maps.model.Poi;
import com.amap.api.maps.model.Polygon;
import com.amap.api.maps.model.PolygonOptions;
import com.amap.api.maps.model.Polyline;
import com.amap.api.maps.model.PolylineOptions;
import com.amap.api.maps.model.RouteOverlay;
import com.amap.api.maps.model.Text;
import com.amap.api.maps.model.TextOptions;
import com.amap.api.maps.model.TileOverlay;
import com.amap.api.maps.model.TileOverlayOptions;
import com.amap.api.maps.model.TileProvider;
import com.amap.api.maps.model.animation.Animation.AnimationListener;
import com.amap.api.maps.model.particle.ParticleOverlay;
import com.amap.api.maps.model.particle.ParticleOverlayOptions;
import com.autonavi.amap.api.mapcore.IGLMapState;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.VirtualEarthProjection;
import com.autonavi.amap.mapcore.interfaces.IMarkerAction;
import com.autonavi.base.ae.gmap.GLMapEngine;
import com.autonavi.base.ae.gmap.GLMapRender;
import com.autonavi.base.ae.gmap.GLMapState;
import com.autonavi.base.ae.gmap.gesture.EAMapPlatformGestureInfo;
import com.autonavi.base.ae.gmap.gloverlay.BaseMapOverlay;
import com.autonavi.base.ae.gmap.gloverlay.GLTextureProperty;
import com.autonavi.base.ae.gmap.listener.AMapWidgetListener;
import com.autonavi.base.ae.gmap.style.StyleItem;
import com.autonavi.base.amap.api.mapcore.BaseOverlayImp;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.IGLSurfaceView;
import com.autonavi.base.amap.api.mapcore.IProjectionDelegate;
import com.autonavi.base.amap.api.mapcore.IUiSettingsDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.IArcDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.INavigateArrowDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.IPolygonDelegate;
import com.autonavi.base.amap.mapcore.FPoint;
import com.autonavi.base.amap.mapcore.FileUtil;
import com.autonavi.base.amap.mapcore.MapConfig;
import com.autonavi.base.amap.mapcore.interfaces.IAMapListener;
import com.autonavi.base.amap.mapcore.message.AbstractGestureMapMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class c implements a, IAMapDelegate, IAMapListener {
    static abstract class com.amap.api.mapcore.util.c.a implements Runnable {
        boolean b;
        boolean c;
        int d;
        int e;
        int f;
        int g;
        int h;
        int i;

        private com.amap.api.mapcore.util.c.a() {
            this.b = false;
            this.c = false;
            this.h = 0;
            this.i = 0;
        }

        com.amap.api.mapcore.util.c.a(com.amap.api.mapcore.util.c.1 c$10) {
        }

        @Override
        public void run() {
        }
    }

    class b {
        final c a;

        b(c c0) {
        }

        public void a(aq aq0) {

            class com.amap.api.mapcore.util.c.b.1 implements Runnable {
                final fb a;
                final b b;

                com.amap.api.mapcore.util.c.b.1(b c$b0, fb fb0) {
                }

                @Override
                public void run() {
                }
            }


            class com.amap.api.mapcore.util.c.b.2 implements Runnable {
                final fb a;
                final b b;

                com.amap.api.mapcore.util.c.b.2(b c$b0, fb fb0) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    class com.amap.api.mapcore.util.c.c implements com.amap.api.mapcore.util.fb.a {
        final c a;

        private com.amap.api.mapcore.util.c.c(c c0) {
        }

        com.amap.api.mapcore.util.c.c(c c0, com.amap.api.mapcore.util.c.1 c$10) {
        }

        @Override  // com.amap.api.mapcore.util.fb$a
        public void a(int v) {
        }
    }

    class d implements Runnable {
        final c a;
        private Context b;
        private OnCacheRemoveListener c;

        public d(c c0, Context context0, OnCacheRemoveListener aMap$OnCacheRemoveListener0) {
        }

        @Override
        public boolean equals(Object object0) {
            return object0 instanceof d;
        }

        @Override
        public void run() {
            boolean z2;
            Context context0;
            boolean z = true;
            try {
                context0 = this.b.getApplicationContext();
                String s = eq.c(context0);
                String s1 = eq.a(context0);
                File file0 = new File(s);
                if(file0.exists()) {
                    boolean z1 = FileUtil.deleteFile(file0);
                    goto label_7;
                }
                else {
                    goto label_12;
                }
                goto label_13;
            }
            catch(Throwable throwable0) {
                goto label_33;
            }
        label_7:
            if(z1) {
                z2 = true;
                goto label_13;
            label_12:
                z2 = true;
            }
            else {
                z2 = false;
            }
        label_13:
            if(z2) {
                try {
                    if(FileUtil.deleteFile(new File(s1))) {
                        z2 = true;
                    }
                    else {
                    label_17:
                        z2 = false;
                    }
                label_18:
                    if(z2) {
                        boolean z3 = eq.e(context0);
                        goto label_24;
                    }
                    else {
                        goto label_27;
                    }
                    goto label_29;
                }
                catch(Throwable throwable0) {
                    z = z2;
                    goto label_33;
                }
            }
            else {
                goto label_17;
            }
            goto label_18;
        label_24:
            if(!z3) {
                z = false;
                goto label_29;
            label_27:
                z = false;
            }
            try {
            label_29:
                if(this.a.S != null) {
                    this.a.S.i();
                }
                goto label_47;
            }
            catch(Throwable throwable0) {
            }
            try {
            label_33:
                hd.c(throwable0, "AMapDelegateImp", "RemoveCacheRunnable");
                goto label_44;
            }
            catch(Throwable throwable1) {
            }
            try {
                if(this.a.g != null && this.c != null) {
                    this.c.onRemoveCacheFinish(z);
                }
            }
            catch(Throwable throwable2) {
                throwable2.printStackTrace();
            }
            throw throwable1;
            try {
            label_44:
                if(this.a.g != null && this.c != null) {
                    this.c.onRemoveCacheFinish(false);
                    return;
                label_47:
                    if(this.a.g != null && this.c != null) {
                        this.c.onRemoveCacheFinish(z);
                        return;
                    }
                }
            }
            catch(Throwable throwable3) {
                throwable3.printStackTrace();
                return;
            }
        }
    }

    private OnMapTouchListener A;
    private OnPOIClickListener B;
    private OnMapLongClickListener C;
    private OnInfoWindowClickListener D;
    private OnIndoorBuildingActiveListener E;
    private OnMyLocationChangeListener F;
    private h G;
    private onMapPrintScreenListener H;
    private OnMapScreenShotListener I;
    private AMapGestureListener J;
    private ar K;
    private da L;
    private UiSettings M;
    private IProjectionDelegate N;
    private final ac O;
    private boolean P;
    private final IGLSurfaceView Q;
    private fd R;
    private ab S;
    private final r T;
    private boolean U;
    private int V;
    private boolean W;
    private o X;
    private AMapWidgetListener Y;
    private boolean Z;
    protected boolean a;
    private List aA;
    private dg aB;
    private di aC;
    private g aD;
    private GLMapRender aE;
    private p aF;
    private boolean aG;
    private float aH;
    private float aI;
    private float aJ;
    private boolean aK;
    private boolean aL;
    private boolean aM;
    private int aN;
    private volatile boolean aO;
    private volatile boolean aP;
    private boolean aQ;
    private boolean aR;
    private Lock aS;
    private int aT;
    private int aU;
    private int aV;
    private b aW;
    private de aX;
    private s aY;
    private ax aZ;
    private boolean aa;
    private boolean ab;
    private cv ac;
    private LocationSource ad;
    private boolean ae;
    private Marker af;
    private BaseOverlayImp ag;
    private boolean ah;
    private boolean ai;
    private boolean aj;
    private boolean ak;
    private boolean al;
    private boolean am;
    private Rect an;
    private int ao;
    private MyTrafficStyle ap;
    private Thread aq;
    private Thread ar;
    private boolean as;
    private boolean at;
    private boolean au;
    private int av;
    private CustomRenderer aw;
    private final v ax;
    private int ay;
    private int az;
    protected final u b;
    private com.amap.api.mapcore.util.b ba;
    private long bb;
    private com.amap.api.mapcore.util.c.a bc;
    private com.amap.api.mapcore.util.c.a bd;
    private com.amap.api.mapcore.util.c.a be;
    private com.amap.api.mapcore.util.c.a bf;
    private com.amap.api.mapcore.util.c.a bg;
    private com.amap.api.mapcore.util.c.a bh;
    private com.amap.api.mapcore.util.c.a bi;
    private com.amap.api.mapcore.util.c.a bj;
    private com.amap.api.mapcore.util.c.a bk;
    private com.amap.api.mapcore.util.c.a bl;
    private Runnable bm;
    private com.amap.api.mapcore.util.c.a bn;
    private com.amap.api.mapcore.util.c.a bo;
    private EAMapPlatformGestureInfo bp;
    private long bq;
    private aq br;
    private IPoint[] bs;
    protected MapConfig c;
    protected aq d;
    eh e;
    protected Context f;
    protected GLMapEngine g;
    public int h;
    public int i;
    protected final Handler j;
    Point k;
    Rect l;
    protected String m;
    float[] n;
    float[] o;
    float[] p;
    float[] q;
    String r;
    String s;
    int t;
    private OnMarkerClickListener u;
    private OnPolylineClickListener v;
    private OnMarkerDragListener w;
    private OnMapLoadedListener x;
    private OnCameraChangeListener y;
    private OnMapClickListener z;

    public c(IGLSurfaceView iGLSurfaceView0, Context context0, AttributeSet attributeSet0) {
    }

    static OnIndoorBuildingActiveListener A(c c0) {
    }

    static ac B(c c0) {
    }

    static AMapWidgetListener C(c c0) {
    }

    static int a(c c0, int v) {
    }

    static de a(c c0, de de0) {
    }

    static OnMapScreenShotListener a(c c0, OnMapScreenShotListener aMap$OnMapScreenShotListener0) {
    }

    static Poi a(c c0, int v, int v1, int v2) {
    }

    private void a(int v, GL10 gL100) {
    }

    private void a(MotionEvent motionEvent0) throws RemoteException {
        if((this.ae) && this.af != null && this.ag != null) {
            int v = (int)motionEvent0.getX();
            int v1 = (int)(motionEvent0.getY() - 60.0f);
            LatLng latLng0 = this.ag.getRealPosition();
            if(latLng0 != null) {
                LatLng latLng1 = this.ag.getPosition();
                DPoint dPoint0 = DPoint.obtain();
                this.getPixel2LatLng(v, v1, dPoint0);
                LatLng latLng2 = new LatLng(latLng1.latitude + dPoint0.y - latLng0.latitude, latLng1.longitude + dPoint0.x - latLng0.longitude);
                dPoint0.recycle();
                this.af.setPosition(latLng2);
                OnMarkerDragListener aMap$OnMarkerDragListener0 = this.w;
                if(aMap$OnMarkerDragListener0 != null) {
                    aMap$OnMarkerDragListener0.onMarkerDrag(this.af);
                }
            }
        }
    }

    static void a(c c0, MotionEvent motionEvent0) {
    }

    static void a(c c0, CameraPosition cameraPosition0) {
    }

    private void a(CameraPosition cameraPosition0) {
    }

    private void a(AbstractCameraUpdateMessage abstractCameraUpdateMessage0) {
    }

    private void a(GL10 gL100) {
    }

    private boolean a(int v, int v1) {
    }

    static boolean a(c c0, boolean z) {
    }

    private boolean a(LatLngBounds latLngBounds0) {
    }

    public float a(int v) {
    }

    public int a(int v, Rect rect0, int v1, int v2) {
    }

    public ArrayList a(int v, int v1, int v2, int v3) {
    }

    public void a() {
    }

    public void a(int v, int v1, int v2, int v3, int v4, int v5, int v6) {
        GLMapEngine gLMapEngine0 = this.g;
        if(gLMapEngine0 != null) {
            gLMapEngine0.setServiceViewRect(v, v1, v2, v3, v4, v5, v6);
        }
    }

    public void a(int v, int v1, int v2, int v3, boolean z, boolean z1, StyleItem[] arr_styleItem) {

        class com.amap.api.mapcore.util.c.14 implements Runnable {
            final int a;
            final int b;
            final int c;
            final int d;
            final boolean e;
            final boolean f;
            final StyleItem[] g;
            final c h;

            com.amap.api.mapcore.util.c.14(c c0, int v, int v1, int v2, int v3, boolean z, boolean z1, StyleItem[] arr_styleItem) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void a(int v, int v1, FPoint fPoint0) {
    }

    public void a(int v, boolean z) {
        if((this.aO) && (this.aP)) {
            this.resetRenderTime();
            this.queueEvent(new Runnable(v, z) {
                final int a;
                final boolean b;
                final c c;

                @Override
                public void run() {
                }
            });
            return;
        }
        this.bg.c = z;
        this.bg.b = true;
        this.bg.g = v;
    }

    protected void a(GLMapState gLMapState0, int v, int v1, DPoint dPoint0) {
    }

    @Override  // com.amap.api.mapcore.util.di$a
    public void a(String s, do do0) {
        this.setCustomTextureResourcePath(s);
        if((this.c.isCustomStyleEnable()) && do0 != null) {
            this.a(do0.c(), false);
        }
    }

    void a(boolean z) {
    }

    protected void a(boolean z, CameraPosition cameraPosition0) {
    }

    public void a(boolean z, byte[] arr_b, boolean z1) {
    }

    protected void a(StyleItem[] arr_styleItem, boolean z) {
    }

    public boolean a(int v, int v1, int v2) {
        AbstractCameraUpdateMessage abstractCameraUpdateMessage0;
        if(!this.aO) {
            return false;
        }
        if((((float)(((int)this.a(v)))) < this.c.getMaxZoomLevel())) {
            try {
                if(this.aa) {
                    abstractCameraUpdateMessage0 = ah.a(1.0f, null);
                }
                else if(this.O.isZoomInByScreenCenter()) {
                    abstractCameraUpdateMessage0 = ah.a(1.0f, null);
                }
                else {
                    this.k.x = v1;
                    this.k.y = v2;
                    abstractCameraUpdateMessage0 = ah.a(1.0f, this.k);
                }
                this.animateCamera(abstractCameraUpdateMessage0);
            }
            catch(Throwable throwable0) {
                hd.c(throwable0, "AMapDelegateImp", "onDoubleTap");
                throwable0.printStackTrace();
            }
            this.resetRenderTime();
            return true;
        }
        return false;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public Arc addArc(ArcOptions arcOptions0) throws RemoteException {
        try {
            this.resetRenderTime();
            IArcDelegate iArcDelegate0 = this.T.a(arcOptions0);
            if(iArcDelegate0 != null) {
                return new Arc(iArcDelegate0);
            }
        }
        catch(Throwable throwable0) {
            eq.a(throwable0);
        }
        return null;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public BuildingOverlay addBuildingOverlay() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public Circle addCircle(CircleOptions circleOptions0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public CrossOverlay addCrossVector(CrossOverlayOptions crossOverlayOptions0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public GL3DModel addGLModel(GL3DModelOptions gL3DModelOptions0) {
        return this.X.a(gL3DModelOptions0);
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void addGestureMapMessage(int v, AbstractGestureMapMessage abstractGestureMapMessage0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public GroundOverlay addGroundOverlay(GroundOverlayOptions groundOverlayOptions0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public HeatMapLayer addHeatMapLayer(HeatMapLayerOptions heatMapLayerOptions0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public Marker addMarker(MarkerOptions markerOptions0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public ArrayList addMarkers(ArrayList arrayList0, boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public MultiPointOverlay addMultiPointOverlay(MultiPointOverlayOptions multiPointOverlayOptions0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public RouteOverlay addNaviRouteOverlay() {
        return null;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public NavigateArrow addNavigateArrow(NavigateArrowOptions navigateArrowOptions0) throws RemoteException {
        try {
            this.resetRenderTime();
            INavigateArrowDelegate iNavigateArrowDelegate0 = this.T.a(navigateArrowOptions0);
            if(iNavigateArrowDelegate0 != null) {
                return new NavigateArrow(iNavigateArrowDelegate0);
            }
        }
        catch(Throwable throwable0) {
            eq.a(throwable0);
        }
        return null;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void addOverlayTexture(int v, GLTextureProperty gLTextureProperty0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public ParticleOverlay addParticleOverlay(ParticleOverlayOptions particleOverlayOptions0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public Polygon addPolygon(PolygonOptions polygonOptions0) throws RemoteException {
        try {
            this.resetRenderTime();
            IPolygonDelegate iPolygonDelegate0 = this.T.a(polygonOptions0);
            if(iPolygonDelegate0 != null) {
                return new Polygon(iPolygonDelegate0);
            }
        }
        catch(Throwable throwable0) {
            eq.a(throwable0);
        }
        return null;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public Polyline addPolyline(PolylineOptions polylineOptions0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public Text addText(TextOptions textOptions0) throws RemoteException {
        try {
            this.resetRenderTime();
            return this.b.a(textOptions0);
        }
        catch(Throwable throwable0) {
            eq.a(throwable0);
            return null;
        }
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void addTextureItem(x x0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public TileOverlay addTileOverlay(TileOverlayOptions tileOverlayOptions0) throws RemoteException {
        try {
            if(this.S != null) {
                TileProvider tileProvider0 = tileOverlayOptions0.getTileProvider();
                if(tileProvider0 != null && ((tileProvider0 instanceof HeatmapTileProvider))) {
                    eo.a(this.f);
                }
                return this.S.a(tileOverlayOptions0);
            }
        }
        catch(Throwable throwable0) {
            eq.a(throwable0);
            return null;
        }
        return null;
    }

    @Override  // com.autonavi.base.amap.mapcore.interfaces.IAMapListener
    public void afterAnimation() {
    }

    @Override  // com.autonavi.base.amap.mapcore.interfaces.IAMapListener
    public void afterDrawFrame(int v, GLMapState gLMapState0) {
    }

    @Override  // com.autonavi.base.amap.mapcore.interfaces.IAMapListener
    public void afterDrawLabel(int v, GLMapState gLMapState0) {
        this.a();
        GLMapEngine gLMapEngine0 = this.g;
        if(gLMapEngine0 != null) {
            gLMapEngine0.pushRendererState();
        }
        ab ab0 = this.S;
        if(ab0 != null) {
            ab0.b();
        }
        this.T.a(false, this.av);
        ax ax0 = this.aZ;
        if(ax0 != null) {
            float[] arr_f = this.getViewMatrix();
            float[] arr_f1 = this.getProjectionMatrix();
            ax0.a(this.c, arr_f, arr_f1);
        }
        o o0 = this.X;
        if(o0 != null) {
            o0.a();
        }
        u u0 = this.b;
        if(u0 != null) {
            u0.a(false);
        }
        da da0 = this.L;
        if(da0 != null) {
            da0.b(this.getMapWidth(), this.getMapHeight());
        }
        GLMapEngine gLMapEngine1 = this.g;
        if(gLMapEngine1 != null) {
            gLMapEngine1.popRendererState();
        }
    }

    @Override  // com.autonavi.base.amap.mapcore.interfaces.IAMapListener
    public void afterRendererOver(int v, GLMapState gLMapState0) {
        GLMapEngine gLMapEngine0 = this.g;
        if(gLMapEngine0 != null) {
            gLMapEngine0.pushRendererState();
        }
        u u0 = this.b;
        if(u0 != null) {
            u0.a(true);
        }
        GLMapEngine gLMapEngine1 = this.g;
        if(gLMapEngine1 != null) {
            gLMapEngine1.popRendererState();
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void animateCamera(CameraUpdate cameraUpdate0) throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void animateCamera(AbstractCameraUpdateMessage abstractCameraUpdateMessage0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void animateCameraWithCallback(CameraUpdate cameraUpdate0, CancelableCallback aMap$CancelableCallback0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void animateCameraWithDurationAndCallback(CameraUpdate cameraUpdate0, long v, CancelableCallback aMap$CancelableCallback0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void animateCameraWithDurationAndCallback(AbstractCameraUpdateMessage abstractCameraUpdateMessage0, long v, CancelableCallback aMap$CancelableCallback0) {
    }

    static OnCameraChangeListener b(c c0) {
    }

    private Poi b(int v, int v1, int v2) {
    }

    private void b(MotionEvent motionEvent0) {

        class com.amap.api.mapcore.util.c.9 implements Runnable {
            final MotionEvent a;
            final c b;

            com.amap.api.mapcore.util.c.9(c c0, MotionEvent motionEvent0) {
            }

            @Override
            public void run() {
                try {
                    Message message0 = Message.obtain();
                    Poi poi0 = null;
                    if(this.b.c != null && (this.b.c.isTouchPoiEnable())) {
                        int v = (int)this.a.getX();
                        int v1 = (int)this.a.getY();
                        poi0 = c.a(this.b, v, v1, 25);
                    }
                    if(c.k(this.b) != null && poi0 != null) {
                        message0.what = 20;
                        message0.obj = poi0;
                        this.b.j.sendMessage(message0);
                        return;
                    }
                    c.a(this.b, this.a);
                }
                catch(Throwable throwable0) {
                    throwable0.printStackTrace();
                }
            }
        }

    }

    static boolean b(c c0, boolean z) {
    }

    private boolean b(CameraPosition cameraPosition0) {
        if((cameraPosition0.zoom < 7.0f)) {
            return false;
        }
        if(!cameraPosition0.isAbroad) {
            MapConfig mapConfig0 = this.c;
            if(mapConfig0 != null) {
                try {
                    return ej.a(mapConfig0.getGeoRectangle().getClipRect()) ^ 1;
                }
                catch(Throwable throwable0) {
                    throwable0.printStackTrace();
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public void b() {
    }

    public void b(int v) {

        class com.amap.api.mapcore.util.c.13 implements Runnable {
            final int a;
            final c b;

            com.amap.api.mapcore.util.c.13(c c0, int v) {
            }

            @Override
            public void run() {
                if((c.s(this.b)) && this.b.g != null) {
                    this.b.g.setHighlightSubwayEnable(this.a, false);
                }
            }
        }

    }

    public void b(int v, int v1, int v2, int v3) {
    }

    public void b(int v, boolean z) {

        class com.amap.api.mapcore.util.c.17 implements Runnable {
            final boolean a;
            final int b;
            final c c;

            com.amap.api.mapcore.util.c.17(c c0, boolean z, int v) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.autonavi.base.amap.mapcore.interfaces.IAMapListener
    public void beforeDrawLabel(int v, GLMapState gLMapState0) {
    }

    static OnMapLoadedListener c(c c0) {
    }

    private void c(MotionEvent motionEvent0) {
        com.amap.api.mapcore.util.c.10 c$100 = new Runnable(motionEvent0) {
            final MotionEvent a;
            final c b;

            @Override
            public void run() {
                Message message0 = Message.obtain();
                message0.what = 19;
                message0.arg1 = (int)this.a.getX();
                message0.arg2 = (int)this.a.getY();
                this.b.j.sendMessage(message0);
            }
        };
        this.j.post(c$100);
    }

    static boolean c(c c0, boolean z) {
    }

    public void c() {
    }

    public void c(int v) {
    }

    public void c(int v, boolean z) {

        class com.amap.api.mapcore.util.c.18 implements Runnable {
            final boolean a;
            final int b;
            final c c;

            com.amap.api.mapcore.util.c.18(c c0, boolean z, int v) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public Pair calculateZoomToSpanLevel(int v, int v1, int v2, int v3, LatLng latLng0, LatLng latLng1) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public boolean canShowIndoorSwitch() {
        if(((this.getZoomLevel() >= 17.0f)) && (this.d != null && this.d.g != null)) {
            FPoint fPoint0 = FPoint.obtain();
            this.a(this.d.g.x, this.d.g.y, fPoint0);
            return this.an.contains(((int)fPoint0.x), ((int)fPoint0.y));
        }
        return false;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public boolean canStopMapRender() {
        return true;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void changeGLOverlayIndex() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void changeLogoIconStyle(String s, boolean z, int v) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void changeMapLogo(int v, boolean z) {
        if(this.W) {
            return;
        }
        if(this.Y != null) {
            this.R.g(Boolean.valueOf(((boolean)(((int)z) ^ 1))));
        }
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void changeSize(int v, int v1) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void changeSurface(int v, GL10 gL100, int v1, int v2) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void changeSurface(GL10 gL100, int v, int v1) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void checkMapState(IGLMapState iGLMapState0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public int checkMarkerInRect(IMarkerAction iMarkerAction0, Rect rect0) {
        return 0;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public float checkZoomLevel(float f) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void clear() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void clear(boolean z) throws RemoteException {

        class com.amap.api.mapcore.util.c.19 implements Runnable {
            final c a;

            com.amap.api.mapcore.util.c.19(c c0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void clearTileCache() {
        ab ab0 = this.S;
        if(ab0 != null) {
            ab0.i();
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public long createGLOverlay(int v) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public String createId(String s) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void createSurface(int v, GL10 gL100, EGLConfig eGLConfig0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void createSurface(GL10 gL100, EGLConfig eGLConfig0) {
    }

    private boolean d(MotionEvent motionEvent0) {
    }

    protected void d() {
    }

    public void d(int v) {
        this.f(v);
        GLMapRender gLMapRender0 = this.aE;
        if(gLMapRender0 != null) {
            gLMapRender0.renderResume();
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void destroy() {

        class com.amap.api.mapcore.util.c.33 implements Runnable {
            final c a;

            com.amap.api.mapcore.util.c.33(c c0) {
            }

            @Override
            public void run() {
                try {
                    if(c.x(this.a) != null) {
                        c.x(this.a).d();
                    }
                    if(c.y(this.a) != null) {
                        c.y(this.a).b();
                        c.a(this.a, null);
                    }
                    if(this.a.g != null) {
                        if(this.a.g.getOverlayBundle(c.t(this.a)) != null) {
                            this.a.g.getOverlayBundle(c.t(this.a)).removeAll(true);
                        }
                        this.a.g.destroyAMapEngine();
                        this.a.g = null;
                    }
                    c.z(this.a).d();
                }
                catch(Throwable throwable0) {
                    throwable0.printStackTrace();
                }
            }
        }

    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void destroySurface(int v) {
        this.aS.lock();
        try {
            if(this.aO) {
                this.g.destroyAMapEngine();
            }
            this.aO = false;
            this.aP = false;
            this.aR = false;
        }
        catch(Throwable unused_ex) {
        }
        this.aS.unlock();
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void drawFrame(GL10 gL100) {
    }

    static OnMapTouchListener e(c c0) {
        return c0.A;
    }

    private void e() {
    }

    private boolean e(MotionEvent motionEvent0) throws RemoteException {
    }

    protected void e(int v) {
    }

    static onMapPrintScreenListener f(c c0) {
    }

    private LatLng f() {
    }

    private boolean f(MotionEvent motionEvent0) {
    }

    public void f(int v) {

        class com.amap.api.mapcore.util.c.15 implements Runnable {
            final int a;
            final c b;

            com.amap.api.mapcore.util.c.15(c c0, int v) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void g() {
        List list0;
        synchronized(this) {
            list0 = this.aA;
            __monitor_enter(list0);
        }
        try {
            int v = this.aA.size();
            for(int v1 = 0; v1 < v; ++v1) {
                ((x)this.aA.get(v1)).j().recycle();
            }
            this.aA.clear();
            __monitor_exit(list0);
            goto label_18;
        label_13:
            __monitor_exit(list0);
        }
        catch(Throwable throwable1) {
            goto label_13;
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(this);
        throw throwable0;
    label_18:
        __monitor_exit(this);
    }

    private boolean g(MotionEvent motionEvent0) throws RemoteException {
    }

    public void g(int v) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void geo2Latlng(int v, int v1, DPoint dPoint0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void geo2Map(int v, int v1, FPoint fPoint0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public Projection getAMapProjection() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public UiSettings getAMapUiSettings() throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public int getBaseOverlayTextureID() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public AMapCameraInfo getCamerInfo() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public float getCameraAngle() {
        return this.getCameraDegree(this.V);
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public float getCameraDegree(int v) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public CameraPosition getCameraPosition() throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public CameraPosition getCameraPositionPrj(boolean z) {
        LatLng latLng0;
        try {
            if(this.c == null) {
                return null;
            }
            if((this.aO) && !this.Z && this.g != null) {
                if(z) {
                    DPoint dPoint0 = DPoint.obtain();
                    this.getPixel2LatLng(this.c.getAnchorX(), this.c.getAnchorY(), dPoint0);
                    latLng0 = new LatLng(dPoint0.y, dPoint0.x, false);
                    dPoint0.recycle();
                }
                else {
                    latLng0 = this.f();
                }
                return CameraPosition.builder().target(latLng0).bearing(this.c.getSR()).tilt(this.c.getSC()).zoom(this.c.getSZ()).build();
            }
            DPoint dPoint1 = DPoint.obtain();
            this.geo2Latlng(((int)this.c.getSX()), ((int)this.c.getSY()), dPoint1);
            LatLng latLng1 = new LatLng(dPoint1.y, dPoint1.x);
            dPoint1.recycle();
            return CameraPosition.builder().target(latLng1).bearing(this.c.getSR()).tilt(this.c.getSC()).zoom(this.c.getSZ()).build();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return null;
        }
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public Context getContext() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public int getDottedLineTextureID(int v) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public int getEngineIDWithGestureInfo(EAMapPlatformGestureInfo eAMapPlatformGestureInfo0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public float[] getFinalMatrix() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public GLMapEngine getGLMapEngine() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public View getGLMapView() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public dd getGLShader(int v) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public de getGLShaderManager() {
        return this.aX;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void getGeoCenter(int v, IPoint iPoint0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public long getGlOverlayMgrPtr() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public InfoWindowAnimationManager getInfoWindowAnimationManager() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void getLatLng2Map(double f, double f1, FPoint fPoint0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void getLatLng2Pixel(double f, double f1, IPoint iPoint0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void getLatLngRect(DPoint[] arr_dPoint) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public int getLineTextureID() {
        return this.aY == null ? 0 : this.aY.a();
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public float getLineTextureRatio() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public float getLogoMarginRate(int v) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public int getLogoPosition() {
        return this.O.getLogoPosition();
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public Handler getMainHandler() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public float getMapAngle(int v) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public LatLngBounds getMapBounds(LatLng latLng0, float f, float f1, float f2) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public MapConfig getMapConfig() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public String getMapContentApprovalNumber() {
        if(this.c != null && !this.c.isCustomStyleEnable()) {
            eo.d(this.f);
            String s = eg.a(this.f, "approval_number", "mc", "");
            return TextUtils.isEmpty(s) ? "GS（2017）3426号 | GS（2017）2550号" : s;
        }
        return null;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public int getMapHeight() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void getMapPrintScreen(onMapPrintScreenListener aMap$onMapPrintScreenListener0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public GLMapState getMapProjection() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public FPoint[] getMapRect() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public List getMapScreenMarkers() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void getMapScreenShot(OnMapScreenShotListener aMap$OnMapScreenShotListener0) {
        try {
            this.I = aMap$OnMapScreenShotListener0;
            this.al = true;
            this.resetRenderTime();
        }
        catch(Throwable throwable0) {
            eq.a(throwable0);
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public int getMapTextZIndex() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public int getMapType() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public int getMapWidth() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public float getMapZoomScale() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public int getMaskLayerType() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public float getMaxZoomLevel() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public float getMinZoomLevel() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public Location getMyLocation() throws RemoteException {
        return this.ad == null ? null : this.G.a;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public MyLocationStyle getMyLocationStyle() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public long getNativeMapController() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public OnCameraChangeListener getOnCameraChangeListener() throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void getPixel2Geo(int v, int v1, IPoint iPoint0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void getPixel2LatLng(int v, int v1, DPoint dPoint0) {
        if(this.aO) {
            GLMapEngine gLMapEngine0 = this.g;
            if(gLMapEngine0 != null) {
                GLMapState gLMapState0 = gLMapEngine0.getMapState(1);
                if(gLMapState0 != null) {
                    IPoint iPoint0 = IPoint.obtain();
                    gLMapState0.screenToP20Point(v, v1, iPoint0);
                    DPoint dPoint1 = VirtualEarthProjection.pixelsToLatLong(iPoint0.x, iPoint0.y, 20);
                    dPoint0.x = dPoint1.x;
                    dPoint0.y = dPoint1.y;
                    iPoint0.recycle();
                    dPoint1.recycle();
                }
            }
        }
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public float getPreciseLevel(int v) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public IProjectionDelegate getProjection() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public float[] getProjectionMatrix() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public Rect getRect() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public int getRenderMode() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public int getSX() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public int getSY() {
        return this.c == null ? -1 : ((int)this.c.getSY());
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public String getSatelliteImageApprovalNumber() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public float getScalePerPixel() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public float getSkyHeight() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public x getTextureItem(BitmapDescriptor bitmapDescriptor0) {
        return this.getTextureItem(bitmapDescriptor0, false);
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public x getTextureItem(BitmapDescriptor bitmapDescriptor0, boolean z) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public IUiSettingsDelegate getUiSettings() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public float getUnitLengthByZoom(int v) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public View getView() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public float[] getViewMatrix() {
        return this.c == null ? this.o : this.c.getViewMatrix();
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public Point getWaterMarkerPositon() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public float getZoomLevel() {
        return this.a(this.V);
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public float getZoomToSpanLevel(LatLng latLng0, LatLng latLng1) {
    }

    private void h() {
    }

    private void h(int v) {

        class com.amap.api.mapcore.util.c.7 implements Runnable {
            final int a;
            final c b;

            com.amap.api.mapcore.util.c.7(c c0, int v) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void hideInfoWindow() {
    }

    private void i() {

        class com.amap.api.mapcore.util.c.12 implements Runnable {
            final ez a;
            final c b;

            com.amap.api.mapcore.util.c.12(c c0, ez ez0) {
            }

            @Override
            public void run() {
                if(c.r(this.b)) {
                    return;
                }
                try {
                    if(this.b.d != null) {
                        this.b.setIndoorBuildingInfo(this.b.d);
                    }
                }
                catch(Throwable throwable0) {
                    throwable0.printStackTrace();
                }
                this.a.a(false);
            }
        }

    }

    private void i(int v) {
        this.aG = true;
        this.aL = false;
        if(this.ai) {
            this.ai = false;
        }
        if(this.ah) {
            this.ah = false;
        }
        if(this.aj) {
            this.aj = false;
        }
        this.ae = false;
        OnMarkerDragListener aMap$OnMarkerDragListener0 = this.w;
        if(aMap$OnMarkerDragListener0 != null) {
            Marker marker0 = this.af;
            if(marker0 != null) {
                try {
                    aMap$OnMarkerDragListener0.onMarkerDragEnd(marker0);
                }
                catch(Throwable throwable0) {
                    hd.c(throwable0, "AMapDelegateImp", "OnMarkerDragListener.onMarkerDragEnd");
                    throwable0.printStackTrace();
                    this.af = null;
                    goto label_23;
                }
                this.af = null;
            }
        }
    label_23:
        com.amap.api.mapcore.util.c.8 c$80 = new Runnable() {
            final c a;

            @Override
            public void run() {
            }
        };
        this.Q.postDelayed(c$80, 300L);
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public boolean isIndoorEnabled() throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public boolean isInfoWindowShown(IMarkerDelegate iMarkerDelegate0) throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public boolean isLockMapAngle(int v) {
        return this.a(v, 7);
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public boolean isLockMapCameraDegree(int v) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public boolean isMaploaded() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public boolean isMyLocationEnabled() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public boolean isTouchPoiEnable() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public boolean isTrafficEnabled() throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public boolean isUseAnchor() {
    }

    private void j() {
    }

    private void j(int v) {
    }

    static OnPOIClickListener k(c c0) {
    }

    private void k() {
    }

    static OnMapClickListener l(c c0) {
    }

    private void l() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void latlon2Geo(double f, double f1, IPoint iPoint0) {
        Point point0 = VirtualEarthProjection.latLongToPixels(f, f1, 20);
        iPoint0.x = point0.x;
        iPoint0.y = point0.y;
    }

    static ar m(c c0) {
    }

    private void m() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void map2Geo(float f, float f1, IPoint iPoint0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void moveCamera(CameraUpdate cameraUpdate0) throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void moveCamera(AbstractCameraUpdateMessage abstractCameraUpdateMessage0) throws RemoteException {
    }

    static boolean n(c c0) {
        return c0.ab;
    }

    static int o(c c0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void onActivityPause() {
        this.Z = true;
        this.c(this.V);
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void onActivityResume() {
        this.Z = false;
        this.d((this.V == 0 ? 1 : this.V));
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void onChangeFinish() {
        Message message0 = this.j.obtainMessage();
        message0.what = 11;
        this.j.sendMessage(message0);
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public boolean onDoubleTap(int v, MotionEvent motionEvent0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void onFling() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void onIndoorBuildingActivity(int v, byte[] arr_b) {

        class com.amap.api.mapcore.util.c.31 implements Runnable {
            final c a;

            com.amap.api.mapcore.util.c.31(c c0) {
            }

            @Override
            public void run() {
                if(c.v(this.a) != null) {
                    aq aq0 = this.a.br;
                    c.v(this.a).a(aq0);
                }
            }
        }

    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void onLongPress(int v, MotionEvent motionEvent0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void onPause() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void onResume() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public boolean onSingleTapConfirmed(int v, MotionEvent motionEvent0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void pixel2Map(int v, int v1, PointF pointF0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void post(Runnable runnable0) {
    }

    static MyTrafficStyle q(c c0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void queueEvent(Runnable runnable0) {
        try {
            if(this.g != null) {
                this.Q.queueEvent(runnable0);
                return;
            }
        }
        catch(Throwable throwable0) {
            eq.a(throwable0);
            hd.c(throwable0, "AMapdelegateImp", "queueEvent");
            return;
        }
    }

    static boolean r(c c0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void redrawInfoWindow() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void refreshLogo() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void reloadMap() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void reloadMapCustomStyle() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void removeEngineGLOverlay(BaseMapOverlay baseMapOverlay0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public boolean removeGLModel(String s) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public boolean removeGLOverlay(String s) throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public boolean removeMarker(String s) {
        try {
            IOverlayImageDelegate iOverlayImageDelegate0 = this.b.a(s);
            if(iOverlayImageDelegate0 != null) {
                this.resetRenderTime();
                return this.b.a(iOverlayImageDelegate0);
            }
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "AMapDelegateImp", "removeMarker");
            throwable0.printStackTrace();
        }
        return false;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void removeTextureItem(String s) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void removecache() throws RemoteException {
        this.removecache(null);
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void removecache(OnCacheRemoveListener aMap$OnCacheRemoveListener0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void renderSurface(GL10 gL100) {
        this.drawFrame(gL100);
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void requestRender() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void resetMinMaxZoomPreference() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void resetRenderTime() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void resetRenderTimeLongLong() {
    }

    static boolean s(c c0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void set3DBuildingEnabled(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setAMapGestureListener(AMapGestureListener aMapGestureListener0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setCenterToPixel(int v, int v1) throws RemoteException {

        class com.amap.api.mapcore.util.c.28 implements Runnable {
            final c a;

            com.amap.api.mapcore.util.c.28(c c0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setCustomMapStyle(CustomMapStyleOptions customMapStyleOptions0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void setCustomMapStyle(boolean z, byte[] arr_b) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setCustomMapStyleID(String s) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setCustomMapStylePath(String s) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setCustomRenderer(CustomRenderer customRenderer0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setCustomTextureResourcePath(String s) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void setGestureStatus(int v, int v1) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void setHideLogoEnble(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setIndoorBuildingInfo(IndoorBuildingInfo indoorBuildingInfo0) throws RemoteException {
        if(this.W) {
            return;
        }
        if(indoorBuildingInfo0 != null && indoorBuildingInfo0.activeFloorName != null && indoorBuildingInfo0.poiid != null) {
            this.d = (aq)indoorBuildingInfo0;
            this.resetRenderTime();
            this.queueEvent(new Runnable() {
                final c a;

                @Override
                public void run() {
                }
            });
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setIndoorEnabled(boolean z) throws RemoteException {

        class com.amap.api.mapcore.util.c.22 implements Runnable {
            final boolean a;
            final c b;

            com.amap.api.mapcore.util.c.22(c c0, boolean z) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setInfoWindowAdapter(CommonInfoWindowAdapter aMap$CommonInfoWindowAdapter0) throws RemoteException {
        if(this.W) {
            return;
        }
        ar ar0 = this.K;
        if(ar0 != null) {
            ar0.a(aMap$CommonInfoWindowAdapter0);
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setInfoWindowAdapter(InfoWindowAdapter aMap$InfoWindowAdapter0) throws RemoteException {
        if(this.W) {
            return;
        }
        ar ar0 = this.K;
        if(ar0 != null) {
            ar0.a(aMap$InfoWindowAdapter0);
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setLoadOfflineData(boolean z) throws RemoteException {

        class com.amap.api.mapcore.util.c.23 implements Runnable {
            final boolean a;
            final c b;

            com.amap.api.mapcore.util.c.23(c c0, boolean z) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setLocationSource(LocationSource locationSource0) throws RemoteException {
        try {
            if(this.W) {
                return;
            }
            if(this.ad != null && ((this.ad instanceof as))) {
                this.ad.deactivate();
            }
            this.ad = locationSource0;
            if(locationSource0 != null) {
                this.R.h(Boolean.valueOf(true));
                return;
            }
            this.R.h(Boolean.valueOf(false));
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "AMapDelegateImp", "setLocationSource");
            throwable0.printStackTrace();
            eq.a(throwable0);
        }
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void setLogoBottomMargin(int v) {
        fd fd0 = this.R;
        if(fd0 != null) {
            fd0.c(Integer.valueOf(v));
        }
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void setLogoLeftMargin(int v) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void setLogoMarginRate(int v, float f) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void setLogoPosition(int v) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMapCustomEnable(boolean z) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void setMapCustomEnable(boolean z, boolean z1) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMapLanguage(String s) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMapStatusLimits(LatLngBounds latLngBounds0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMapTextEnable(boolean z) throws RemoteException {

        class com.amap.api.mapcore.util.c.24 implements Runnable {
            final boolean a;
            final c b;

            com.amap.api.mapcore.util.c.24(c c0, boolean z) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMapTextZIndex(int v) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMapType(int v) throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void setMapWidgetListener(AMapWidgetListener aMapWidgetListener0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMaskLayerParams(int v, int v1, int v2, int v3, int v4, long v5) {

        class com.amap.api.mapcore.util.c.30 implements AnimationListener {
            final int a;
            final c b;

            com.amap.api.mapcore.util.c.30(c c0, int v) {
            }

            @Override  // com.amap.api.maps.model.animation.Animation$AnimationListener
            public void onAnimationEnd() {

                class com.amap.api.mapcore.util.c.30.1 implements Runnable {
                    final com.amap.api.mapcore.util.c.30 a;

                    com.amap.api.mapcore.util.c.30.1(com.amap.api.mapcore.util.c.30 c$300) {
                    }

                    @Override
                    public void run() {
                        this.a.b.ay = this.a.a;
                        if(this.a.b.R != null) {
                            this.a.b.R.j(Boolean.valueOf(true));
                        }
                    }
                }

            }

            @Override  // com.amap.api.maps.model.animation.Animation$AnimationListener
            public void onAnimationStart() {
            }
        }

    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMaxZoomLevel(float f) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMinZoomLevel(float f) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMyLocationEnabled(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMyLocationRotateAngle(float f) throws RemoteException {
        try {
            if(this.ac != null) {
                this.ac.a(f);
                return;
            }
        }
        catch(Throwable throwable0) {
            eq.a(throwable0);
            return;
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMyLocationStyle(MyLocationStyle myLocationStyle0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMyLocationType(int v) throws RemoteException {
        try {
            if(this.ac != null && this.ac.a() != null) {
                this.ac.a().myLocationType(v);
                this.setMyLocationStyle(this.ac.a());
                return;
            }
        }
        catch(Throwable throwable0) {
            eq.a(throwable0);
            return;
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setMyTrafficStyle(MyTrafficStyle myTrafficStyle0) throws RemoteException {
        if(this.W) {
            return;
        }
        try {
            this.ap = myTrafficStyle0;
            if((this.aO) && (this.aP) && myTrafficStyle0 != null) {
                this.resetRenderTime();
                this.queueEvent(new Runnable() {
                    final c a;

                    {
                        c.this = c0;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                });
                return;
            }
            this.bo.c = false;
            this.bo.b = true;
            this.bo.g = 1;
        }
        catch(Throwable throwable0) {
            eq.a(throwable0);
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setNaviLabelEnable(boolean z, int v, int v1) throws RemoteException {

        class com.amap.api.mapcore.util.c.26 implements Runnable {
            final boolean a;
            final int b;
            final int c;
            final c d;

            com.amap.api.mapcore.util.c.26(c c0, boolean z, int v, int v1) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnCameraChangeListener(OnCameraChangeListener aMap$OnCameraChangeListener0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnIndoorBuildingActiveListener(OnIndoorBuildingActiveListener aMap$OnIndoorBuildingActiveListener0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnInfoWindowClickListener(OnInfoWindowClickListener aMap$OnInfoWindowClickListener0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMapClickListener(OnMapClickListener aMap$OnMapClickListener0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMapLongClickListener(OnMapLongClickListener aMap$OnMapLongClickListener0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMapTouchListener(OnMapTouchListener aMap$OnMapTouchListener0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMaploadedListener(OnMapLoadedListener aMap$OnMapLoadedListener0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMarkerClickListener(OnMarkerClickListener aMap$OnMarkerClickListener0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMarkerDragListener(OnMarkerDragListener aMap$OnMarkerDragListener0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMultiPointClickListener(OnMultiPointClickListener aMap$OnMultiPointClickListener0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnMyLocationChangeListener(OnMyLocationChangeListener aMap$OnMyLocationChangeListener0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnPOIClickListener(OnPOIClickListener aMap$OnPOIClickListener0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setOnPolylineClickListener(OnPolylineClickListener aMap$OnPolylineClickListener0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setRenderFps(int v) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setRenderMode(int v) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setRoadArrowEnable(boolean z) throws RemoteException {

        class com.amap.api.mapcore.util.c.25 implements Runnable {
            final boolean a;
            final c b;

            com.amap.api.mapcore.util.c.25(c c0, boolean z) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setRunLowFrame(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setTouchPoiEnable(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setTrafficEnabled(boolean z) throws RemoteException {

        class com.amap.api.mapcore.util.c.20 implements Runnable {
            final boolean a;
            final boolean b;
            final c c;

            com.amap.api.mapcore.util.c.20(boolean z, boolean z1) {
                c.this = c0;
                this.a = z;
                this.b = z1;
                super();
            }

            @Override
            public void run() {
                try {
                    if(c.this.c.isTrafficEnabled() != this.a) {
                        c.this.c.setTrafficEnabled(this.b);
                        c.this.aE.setTrafficMode(this.a);
                        c.this.g.setTrafficEnable(1, this.a);
                        c.this.resetRenderTime();
                        return;
                    }
                }
                catch(Throwable throwable0) {
                    throwable0.printStackTrace();
                    eq.a(throwable0);
                    return;
                }
            }
        }

    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setVisibilityEx(int v) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setZOrderOnTop(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void setZoomPosition(int v) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void setZoomScaleParam(float f) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void showCompassEnabled(boolean z) {
        if(!this.W) {
            fd fd0 = this.R;
            if(fd0 != null) {
                fd0.d(Boolean.valueOf(z));
            }
        }
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void showIndoorSwitchControlsEnabled(boolean z) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void showInfoWindow(BaseOverlayImp baseOverlayImp0) throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void showLogoEnabled(boolean z) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void showMyLocationButtonEnabled(boolean z) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void showMyLocationOverlay(Location location0) throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void showScaleEnabled(boolean z) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void showZoomControlsEnabled(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IAMap
    public void stopAnimation() throws RemoteException {
    }

    static int t(c c0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public float toMapLenWithWin(int v) {
    }

    static b v(c c0) {
    }

    static s x(c c0) {
    }

    static de y(c c0) {
    }

    static o z(c c0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IAMapDelegate
    public void zoomOut(int v) {
    }

    class com.amap.api.mapcore.util.c.11 extends com.amap.api.mapcore.util.c.a {
        final c a;

        com.amap.api.mapcore.util.c.11(c c0) {
        }

        @Override  // com.amap.api.mapcore.util.c$a
        public void run() {
        }
    }


    class com.amap.api.mapcore.util.c.1 extends Handler {
        final c a;

        com.amap.api.mapcore.util.c.1(c c0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
            DPoint dPoint0;
            CameraPosition cameraPosition0;
            boolean z;
            if(message0 != null && !this.a.W) {
                try {
                    int v = message0.what;
                    if(v == 2) {
                        goto label_106;
                    }
                    z = true;
                    switch(v) {
                        case 10: {
                            cameraPosition0 = (CameraPosition)message0.obj;
                            break;
                        }
                        case 11: {
                            goto label_12;
                        }
                        case 12: {
                            goto label_30;
                        }
                        case 13: {
                            goto label_33;
                        }
                        case 14: {
                            goto label_36;
                        }
                        case 15: {
                            goto label_44;
                        }
                        case 16: {
                            goto label_66;
                        }
                        case 17: {
                            goto label_77;
                        }
                        case 18: {
                            goto label_85;
                        }
                        case 19: {
                            goto label_88;
                        }
                        case 20: {
                            goto label_99;
                        }
                        default: {
                            return;
                        }
                    }
                }
                catch(Throwable throwable0) {
                    hd.c(throwable0, "AMapDelegateImp", "handleMessage");
                    throwable0.printStackTrace();
                    return;
                }
                if(cameraPosition0 != null) {
                    try {
                        if(c.b(this.a) != null) {
                            c.b(this.a).onCameraChange(cameraPosition0);
                        }
                    }
                    catch(Throwable unused_ex) {
                    }
                }
                try {
                    this.a.c.addChangedCounter();
                }
                catch(Throwable throwable0) {
                    hd.c(throwable0, "AMapDelegateImp", "handleMessage");
                    throwable0.printStackTrace();
                }
                return;
                try {
                label_12:
                    CameraPosition cameraPosition1 = this.a.getCameraPosition();
                    if(cameraPosition1 != null && this.a.R != null) {
                        this.a.R.a(cameraPosition1);
                    }
                    c.a(this.a, cameraPosition1);
                    if(this.a.aM) {
                        c.a(this.a, false);
                        if(this.a.S != null) {
                            this.a.S.b(false);
                        }
                        this.a.a(true);
                    }
                    if(this.a.ak) {
                        this.a.redrawInfoWindow();
                        c.b(this.a, false);
                    }
                    this.a.a(true, cameraPosition1);
                    return;
                }
                catch(Throwable throwable1) {
                }
                try {
                    hd.c(throwable1, "AMapDelegateImp", "CameraUpdateFinish");
                    return;
                label_30:
                    if(this.a.R != null) {
                        this.a.R.a(Float.valueOf(this.a.getZoomLevel()));
                        return;
                    label_33:
                        if(this.a.R != null) {
                            this.a.R.k();
                            return;
                        }
                    }
                }
                catch(Throwable throwable0) {
                    hd.c(throwable0, "AMapDelegateImp", "handleMessage");
                    throwable0.printStackTrace();
                }
                return;
                try {
                label_36:
                    if(c.e(this.a) != null) {
                        c.e(this.a).onTouch(((MotionEvent)message0.obj));
                        return;
                    }
                    return;
                }
                catch(Throwable throwable2) {
                }
                try {
                    hd.c(throwable2, "AMapDelegateImp", "onTouchHandler");
                    throwable2.printStackTrace();
                    return;
                label_44:
                    Bitmap bitmap0 = (Bitmap)message0.obj;
                    int v1 = message0.arg1;
                    if(bitmap0 != null && this.a.R != null) {
                        Canvas canvas0 = new Canvas(bitmap0);
                        fg fg0 = this.a.R.g();
                        if(fg0 != null) {
                            fg0.onDraw(canvas0);
                        }
                        this.a.R.a(canvas0);
                        if(c.f(this.a) != null) {
                            c.f(this.a).onMapPrint(new BitmapDrawable(this.a.f.getResources(), bitmap0));
                        }
                        if(this.a.I != null) {
                            this.a.I.onMapScreenShot(bitmap0);
                            this.a.I.onMapScreenShot(bitmap0, v1);
                        }
                    }
                    else {
                        if(c.f(this.a) != null) {
                            c.f(this.a).onMapPrint(null);
                        }
                        if(this.a.I != null) {
                            this.a.I.onMapScreenShot(null);
                            this.a.I.onMapScreenShot(null, v1);
                        }
                    }
                    this.a.H = null;
                    c.a(this.a, null);
                }
                catch(Throwable throwable0) {
                    hd.c(throwable0, "AMapDelegateImp", "handleMessage");
                    throwable0.printStackTrace();
                    return;
                }
                return;
            label_66:
                if(c.c(this.a) != null) {
                    try {
                        c.c(this.a).onMapLoaded();
                        goto label_74;
                    }
                    catch(Throwable throwable3) {
                    }
                    try {
                        hd.c(throwable3, "AMapDelegateImp", "onMapLoaded");
                        throwable3.printStackTrace();
                    label_74:
                        if(this.a.R != null) {
                            this.a.R.l();
                            return;
                        label_77:
                            if((this.a.g.isInMapAnimation(1)) && this.a.S != null) {
                                this.a.S.b(false);
                            }
                            if(this.a.S != null) {
                                ab ab0 = this.a.S;
                                if(message0.arg1 == 0) {
                                    z = false;
                                }
                                ab0.a(z);
                                return;
                            label_85:
                                if(c.m(this.a) != null && (c.n(this.a))) {
                                    c.m(this.a).c();
                                    return;
                                label_88:
                                    if(c.l(this.a) != null) {
                                        dPoint0 = DPoint.obtain();
                                        this.a.getPixel2LatLng(message0.arg1, message0.arg2, dPoint0);
                                        goto label_91;
                                    }
                                }
                            }
                        }
                    }
                    catch(Throwable throwable0) {
                        hd.c(throwable0, "AMapDelegateImp", "handleMessage");
                        throwable0.printStackTrace();
                    }
                    return;
                }
                goto label_74;
                try {
                label_91:
                    c.l(this.a).onMapClick(new LatLng(dPoint0.y, dPoint0.x));
                    dPoint0.recycle();
                    return;
                }
                catch(Throwable throwable4) {
                }
                try {
                    hd.c(throwable4, "AMapDelegateImp", "OnMapClickListener.onMapClick");
                    throwable4.printStackTrace();
                }
                catch(Throwable throwable0) {
                    hd.c(throwable0, "AMapDelegateImp", "handleMessage");
                    throwable0.printStackTrace();
                }
                return;
                try {
                label_99:
                    c.k(this.a).onPOIClick(((Poi)message0.obj));
                    return;
                }
                catch(Throwable throwable5) {
                }
                try {
                    hd.c(throwable5, "AMapDelegateImp", "OnPOIClickListener.onPOIClick");
                    throwable5.printStackTrace();
                    return;
                label_106:
                    StringBuilder stringBuilder0 = new StringBuilder();
                    stringBuilder0.append("Key验证失败：[");
                    if(message0.obj == null) {
                        stringBuilder0.append("");
                    }
                    else {
                        stringBuilder0.append(message0.obj);
                    }
                    stringBuilder0.append("]");
                    Log.w("amapsdk", stringBuilder0.toString());
                }
                catch(Throwable throwable0) {
                    hd.c(throwable0, "AMapDelegateImp", "handleMessage");
                    throwable0.printStackTrace();
                }
                return;
            }
        }
    }


    class com.amap.api.mapcore.util.c.21 extends com.amap.api.mapcore.util.c.a {
        final c a;

        com.amap.api.mapcore.util.c.21(c c0) {
        }

        @Override  // com.amap.api.mapcore.util.c$a
        public void run() {
            super.run();
            try {
                this.a.setCenterToPixel(c.o(this.a), this.a.aV);
            }
            catch(Throwable throwable0) {
                throwable0.printStackTrace();
            }
        }
    }


    class com.amap.api.mapcore.util.c.2 extends com.amap.api.mapcore.util.c.a {
        final c a;

        com.amap.api.mapcore.util.c.2(c c0) {
        }

        @Override  // com.amap.api.mapcore.util.c$a
        public void run() {
        }
    }


    class com.amap.api.mapcore.util.c.32 extends com.amap.api.mapcore.util.c.a {
        final c a;

        com.amap.api.mapcore.util.c.32() {
            c.this = c0;
            super(null);
        }

        @Override  // com.amap.api.mapcore.util.c$a
        public void run() {
        }
    }


    class com.amap.api.mapcore.util.c.34 extends com.amap.api.mapcore.util.c.a {
        final c a;

        com.amap.api.mapcore.util.c.34(c c0) {
        }

        @Override  // com.amap.api.mapcore.util.c$a
        public void run() {
        }
    }


    class com.amap.api.mapcore.util.c.35 extends com.amap.api.mapcore.util.c.a {
        final c a;

        com.amap.api.mapcore.util.c.35(c c0) {
        }

        @Override  // com.amap.api.mapcore.util.c$a
        public void run() {
        }
    }


    class com.amap.api.mapcore.util.c.36 extends com.amap.api.mapcore.util.c.a {
        final c a;

        com.amap.api.mapcore.util.c.36(c c0) {
        }

        @Override  // com.amap.api.mapcore.util.c$a
        public void run() {
        }
    }


    class com.amap.api.mapcore.util.c.37 extends com.amap.api.mapcore.util.c.a {
        final c a;

        com.amap.api.mapcore.util.c.37(c c0) {
        }

        @Override  // com.amap.api.mapcore.util.c$a
        public void run() {
        }
    }


    class com.amap.api.mapcore.util.c.38 extends com.amap.api.mapcore.util.c.a {
        final c a;

        com.amap.api.mapcore.util.c.38(c c0) {
        }

        @Override  // com.amap.api.mapcore.util.c$a
        public void run() {
        }
    }


    class com.amap.api.mapcore.util.c.3 extends com.amap.api.mapcore.util.c.a {
        final c a;

        com.amap.api.mapcore.util.c.3(c c0) {
        }

        @Override  // com.amap.api.mapcore.util.c$a
        public void run() {
        }
    }


    class com.amap.api.mapcore.util.c.4 implements Runnable {
        final c a;

        com.amap.api.mapcore.util.c.4(c c0) {
        }

        @Override
        public void run() {
        }
    }


    class com.amap.api.mapcore.util.c.5 extends com.amap.api.mapcore.util.c.a {
        final c a;

        com.amap.api.mapcore.util.c.5(c c0) {
        }

        @Override  // com.amap.api.mapcore.util.c$a
        public void run() {
            super.run();
            this.a.c(this.g, this.c);
        }
    }


    class com.amap.api.mapcore.util.c.6 extends com.amap.api.mapcore.util.c.a {
        final c a;

        com.amap.api.mapcore.util.c.6(c c0) {
        }

        @Override  // com.amap.api.mapcore.util.c$a
        public void run() {
        }
    }

}

