package com.amap.api.mapcore.util;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.os.RemoteException;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.animation.Animation.AnimationListener;
import com.amap.api.maps.model.animation.Animation;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.animation.GLAnimation;
import com.autonavi.amap.mapcore.animation.GLTransformation;
import com.autonavi.amap.mapcore.interfaces.IMarkerAction;
import com.autonavi.amap.mapcore.interfaces.IOverlayImage;
import com.autonavi.base.amap.api.mapcore.BaseOverlayImp;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate;
import com.autonavi.base.amap.mapcore.FPoint;
import com.autonavi.base.amap.mapcore.interfaces.IAnimation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class cu extends BaseOverlayImp implements IMarkerAction, IMarkerDelegate, IAnimation {
    private float A;
    private float B;
    private float C;
    private MarkerOptions D;
    private boolean E;
    private boolean F;
    private int G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private FPoint N;
    private Point O;
    private float P;
    private float Q;
    private int R;
    private int S;
    private x T;
    private x[] U;
    private boolean V;
    private String W;
    private LatLng X;
    private LatLng Y;
    private String Z;
    float[] a;
    private String aa;
    private float ab;
    private float ac;
    private boolean ad;
    private boolean ae;
    private u af;
    private Object ag;
    private boolean ah;
    private List ai;
    private boolean aj;
    private boolean ak;
    private boolean al;
    private boolean am;
    private int an;
    private int ao;
    private boolean ap;
    private int aq;
    private int ar;
    private long as;
    private float at;
    private float au;
    private float av;
    private float aw;
    float[] b;
    Rect c;
    GLTransformation d;
    GLTransformation e;
    GLAnimation f;
    GLAnimation g;
    Object h;
    private static int i;
    private boolean j;
    private float k;
    private boolean l;
    private boolean m;
    private boolean n;
    private float o;
    private float p;
    private boolean q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private FPoint x;
    private float[] y;
    private float z;

    static {
    }

    public cu(MarkerOptions markerOptions0, u u0) {
    }

    private Bitmap a(Bitmap bitmap0) {
    }

    private static String a(String s) {
    }

    private void a(double f, double f1) {
        if(this.ap) {
            IPoint iPoint0 = IPoint.obtain();
            this.af.c().getPixel2Geo(((int)f), ((int)f1), iPoint0);
            this.a(iPoint0.x, iPoint0.y);
            iPoint0.recycle();
            this.ap = true;
            return;
        }
        this.a(((int)f), ((int)f1));
    }

    private void a(int v, int v1) {
    }

    private void a(GLAnimation gLAnimation0) {
    }

    private void a(IAMapDelegate iAMapDelegate0, float f, int v, int v1) throws RemoteException {
    }

    private void a(float[] arr_f, int v) {
    }

    void a() {
        synchronized(this) {
            if(this.ai != null) {
                this.ai.clear();
            }
        }
    }

    public void a(ArrayList arrayList0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate
    public FPoint anchorUVoff() {
        FPoint fPoint0 = FPoint.obtain();
        if(this.ai != null && this.ai.size() != 0) {
            fPoint0.x = ((float)this.getWidth()) * this.ab;
            fPoint0.y = ((float)this.getHeight()) * this.ac;
        }
        return fPoint0;
    }

    public IPoint b() {
    }

    private void c() {
        if(this.af.c() != null) {
            this.af.c().setRunLowFrame(false);
        }
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public boolean calFPoint() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate, com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public boolean checkInBounds() {
    }

    private void d() {
        try {
            if(this.T.a()) {
                this.y[4] = this.T.d();
                this.y[5] = this.T.c();
                this.y[13] = this.T.b();
                this.y[14] = this.T.c();
                this.y[22] = this.T.b();
                this.y[23] = this.T.e();
                this.y[0x1F] = this.T.d();
                this.y[0x20] = this.T.e();
                return;
            }
            this.y[4] = this.T.g();
            this.y[5] = this.T.i();
            this.y[13] = this.T.h();
            this.y[14] = this.T.i();
            this.y[22] = this.T.h();
            this.y[23] = this.T.f();
            this.y[0x1F] = this.T.g();
            this.y[0x20] = this.T.f();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp
    public void destroy() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void destroy(boolean z) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public void drawMarker(IAMapDelegate iAMapDelegate0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public void drawMarker(IAMapDelegate iAMapDelegate0, float[] arr_f, int v, float f) {
        if((this.V) || this.X == null && !this.ap || this.ai == null) {
            return;
        }
        try {
            if(!this.l) {
                this.as = System.currentTimeMillis();
                this.l = true;
            }
            if((this.ap) && (this.I)) {
                IPoint iPoint0 = IPoint.obtain();
                iAMapDelegate0.getPixel2Geo(this.aq, this.ar, iPoint0);
                this.v = iPoint0.x;
                this.w = iPoint0.y;
                iPoint0.recycle();
            }
            FPoint fPoint0 = this.x;
            fPoint0.x = (float)(this.v - ((int)iAMapDelegate0.getMapConfig().getSX()));
            if((this.x.x > 134217728.0f)) {
                this.x.x -= 268435456.0f;
            }
            else if((this.x.x < -134217728.0f)) {
                this.x.x += 268435456.0f;
            }
            FPoint fPoint1 = this.x;
            fPoint1.y = (float)(this.w - ((int)iAMapDelegate0.getMapConfig().getSY()));
            this.e();
            this.a(iAMapDelegate0, f, this.getWidth(), this.getHeight());
            if(!this.J || !this.am) {
                this.d();
                this.J = true;
            }
            this.a(arr_f, v);
            if((this.n) && (this.isInfoWindowShown())) {
                this.af.c().redrawInfoWindow();
                if(System.currentTimeMillis() - this.as > 1000L) {
                    this.n = false;
                    return;
                }
            }
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "MarkerDelegateImp", "drawMarker");
            return;
        }
    }

    private void e() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public boolean equalsRemote(IOverlayImage iOverlayImage0) throws RemoteException {
    }

    private int f() {
    }

    private void g() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public float getAlpha() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate, com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public IPoint getAnchor() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getAnchorU() {
        return this.ab;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getAnchorV() {
        return this.ac;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate, com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public BitmapDescriptor getBitmapDescriptor() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public int getDisplayLevel() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public IPoint getGeoPoint() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public FPoint getGeoPosition() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate, com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public int getHeight() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public IAnimation getIAnimation() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker, com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public IMarkerAction getIMarkerAction() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public ArrayList getIcons() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public String getId() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate, com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public int getInfoWindowOffsetX() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate, com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public int getInfoWindowOffsetY() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public Object getObject() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public MarkerOptions getOptions() {
        return this.D;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public int getPeriod() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public LatLng getPosition() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate, com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public int getRealInfoWindowOffsetX() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate, com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public int getRealInfoWindowOffsetY() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public LatLng getRealPosition() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate, com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public Rect getRect() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getRotateAngle() {
        this.c();
        return this.p;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IMarker
    public String getSnippet() {
        return this.aa;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public int getTextureId() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IMarker
    public String getTitle() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate, com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public int getWidth() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getZIndex() {
        return this.z;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public int hashCodeRemote() {
        return super.hashCode();
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public void hideInfoWindow() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public boolean isAllowLow() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public boolean isBelowMaskLayer() {
        return this.K;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public boolean isClickable() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate, com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public boolean isContains() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate, com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public boolean isDestory() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IMarker
    public boolean isDraggable() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public boolean isFlat() {
        return this.q;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public boolean isInfoWindowAutoOverturn() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarkerAction, com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate, com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public boolean isInfoWindowEnable() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker, com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public boolean isInfoWindowShown() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public boolean isOnTap() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public boolean isPerspective() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public boolean isRemoved() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate, com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public boolean isViewMode() {
        return this.ap;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public boolean isVisible() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public void loadTexture(IAMapDelegate iAMapDelegate0) {
        int v3;
        x x1;
        if(!this.ak) {
            __monitor_enter(this);
            try {
                if(this.U != null) {
                    x[] arr_x = this.U;
                    for(int v = 0; v < arr_x.length; ++v) {
                        x x0 = arr_x[v];
                        if(x0 != null) {
                            this.af.a(x0);
                        }
                    }
                }
                this.U = null;
                if(this.ai != null) {
                    this.U = new x[this.ai.size()];
                    int v1 = Build.VERSION.SDK_INT < 12 ? 0 : 1;
                    Iterator iterator0 = this.ai.iterator();
                    int v2 = 0;
                    while(iterator0.hasNext()) {
                        Object object0 = iterator0.next();
                        BitmapDescriptor bitmapDescriptor0 = (BitmapDescriptor)object0;
                        if(v1 == 0) {
                            x1 = null;
                        label_26:
                            v3 = 0;
                        }
                        else {
                            x1 = iAMapDelegate0.getTextureItem(bitmapDescriptor0);
                            if(x1 == null) {
                                goto label_26;
                            }
                            v3 = x1.k();
                        }
                        if(x1 == null) {
                            x1 = new x(bitmapDescriptor0, v3);
                        }
                        if(v3 == 0) {
                            Bitmap bitmap0 = bitmapDescriptor0.getBitmap();
                            if(bitmap0 != null && !bitmap0.isRecycled()) {
                                this.R = bitmap0.getWidth();
                                this.S = bitmap0.getHeight();
                                int v4 = this.af.c().getBaseOverlayTextureID();
                                if(v4 == 0) {
                                    int v5 = this.f();
                                    x1.a(v5);
                                    if(v1 != 0) {
                                        iAMapDelegate0.addTextureItem(x1);
                                    }
                                    eq.b(v5, bitmap0, false);
                                }
                                else {
                                    if(this.af.a(bitmap0, x1)) {
                                        eq.a(v4, this.a(bitmap0), ((int)(x1.g() * 512.0f)), ((int)(x1.f() * 1024.0f)));
                                        x1.a(v4);
                                    }
                                    else {
                                        int v6 = this.f();
                                        eq.b(v6, bitmap0, false);
                                        x1.a(v6);
                                    }
                                    if(v1 != 0) {
                                        iAMapDelegate0.addTextureItem(x1);
                                    }
                                }
                            }
                        }
                        x1.m();
                        this.U[v2] = x1;
                        ++v2;
                    }
                    this.am = this.ai.size() == 1;
                    this.J = false;
                    this.ak = true;
                }
                goto label_66;
            }
            catch(Throwable throwable0) {
                try {
                    hd.c(throwable0, "MarkerDelegateImp", "loadtexture");
                    __monitor_exit(this);
                    return;
                label_66:
                    this.calFPoint();
                    __monitor_exit(this);
                    return;
                label_70:
                    __monitor_exit(this);
                }
                catch(Throwable throwable1) {
                    goto label_70;
                }
            }
            throw throwable1;
        }
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public void reLoadTexture() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public boolean remove() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public void set2Top() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setAlpha(float f) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setAnchor(float f, float f1) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IMarker
    public void setAnimation(Animation animation0) {
        IAnimation iAnimation0 = this.getIAnimation();
        if(iAnimation0 != null) {
            iAnimation0.setAnimation((animation0 == null ? null : animation0.glAnimation));
        }
    }

    @Override  // com.autonavi.base.amap.mapcore.interfaces.IAnimation
    public void setAnimation(GLAnimation gLAnimation0) {
    }

    @Override  // com.autonavi.base.amap.mapcore.interfaces.IAnimation, com.autonavi.amap.mapcore.interfaces.IMarker
    public void setAnimationListener(AnimationListener animation$AnimationListener0) {
        GLAnimation gLAnimation0 = this.g;
        if(gLAnimation0 != null) {
            gLAnimation0.setAnimationListener(animation$AnimationListener0);
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setAutoOverturnInfoWindow(boolean z) {
        this.E = z;
        this.D.autoOverturnInfoWindow(z);
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setBelowMaskLayer(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setClickable(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setDisplayLevel(int v) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setDraggable(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setFixingPointEnable(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setFlat(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IMarker
    public void setGeoPoint(IPoint iPoint0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setIcon(BitmapDescriptor bitmapDescriptor0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setIcons(ArrayList arrayList0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setInfoWindowEnable(boolean z) {
        this.F = z;
        if(!z) {
            this.hideInfoWindow();
        }
        this.D.infoWindowEnable(z);
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate, com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public void setInfoWindowOffset(int v, int v1) throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate, com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public void setInfoWindowShown(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setMarkerOptions(MarkerOptions markerOptions0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setObject(Object object0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public void setOnTap(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setPeriod(int v) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setPerspective(boolean z) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setPosition(LatLng latLng0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public void setPositionByPixels(int v, int v1) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setPositionNotUpdate(LatLng latLng0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setRotateAngle(float f) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarkerAction
    public void setRotateAngleNotUpdate(float f) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IMarkerAction, com.autonavi.amap.mapcore.interfaces.IMarker
    public void setSnippet(String s) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IMarkerAction, com.autonavi.amap.mapcore.interfaces.IMarker
    public void setTitle(String s) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setVisible(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setZIndex(float f) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMarker
    public void showInfoWindow() {
    }

    @Override  // com.autonavi.base.amap.mapcore.interfaces.IAnimation, com.autonavi.amap.mapcore.interfaces.IMarker
    public boolean startAnimation() {
    }
}

