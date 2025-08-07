package com.amap.api.mapcore.util;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.Matrix;
import android.os.RemoteException;
import android.view.animation.AnimationUtils;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.GL3DModelOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.animation.Animation;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.animation.GLAnimation;
import com.autonavi.amap.mapcore.animation.GLAnimationSet;
import com.autonavi.amap.mapcore.animation.GLTransformation;
import com.autonavi.amap.mapcore.animation.GLTranslateAnimation;
import com.autonavi.amap.mapcore.interfaces.IglModel;
import com.autonavi.base.ae.gmap.GLMapState;
import com.autonavi.base.amap.api.mapcore.BaseOverlayImp;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.FPoint;
import java.util.List;

public class cr extends BaseOverlayImp implements IglModel {
    private boolean A;
    private boolean B;
    private FPoint C;
    private int D;
    private int E;
    private float F;
    private float G;
    private String H;
    private String I;
    private float J;
    float[] a;
    float[] b;
    Rect c;
    float d;
    private boolean e;
    private String f;
    private float[] g;
    private q h;
    private BitmapDescriptor i;
    private IAMapDelegate j;
    private int k;
    private int l;
    private LatLng m;
    private GLAnimation n;
    private boolean o;
    private boolean p;
    private Bitmap q;
    private b r;
    private float s;
    private Object t;
    private float u;
    private float v;
    private float w;
    private boolean x;
    private o y;
    private int z;

    public cr(o o0, GL3DModelOptions gL3DModelOptions0, IAMapDelegate iAMapDelegate0) {
        int v = 1;
        this.e = true;
        this.g = new float[16];
        this.o = true;
        this.p = true;
        this.u = 18.0f;
        this.v = -1.0f;
        this.w = 0.0f;
        this.x = false;
        this.A = false;
        this.B = false;
        this.C = FPoint.obtain();
        this.a = new float[16];
        this.b = new float[16];
        this.c = new Rect(0, 0, 0, 0);
        this.D = 0;
        this.E = 0;
        this.F = 0.5f;
        this.G = 0.5f;
        this.d = 1.0f;
        this.J = -1.0f;
        if(gL3DModelOptions0 != null && iAMapDelegate0 != null) {
            this.y = o0;
            this.j = iAMapDelegate0;
            this.i = gL3DModelOptions0.getBitmapDescriptor();
            List list0 = gL3DModelOptions0.getTextrue();
            List list1 = gL3DModelOptions0.getVertext();
            this.m = gL3DModelOptions0.getLatLng();
            this.s = gL3DModelOptions0.getAngle();
            this.setModelFixedLength(gL3DModelOptions0.getModelFixedLength());
            if(this.m != null) {
                IPoint iPoint0 = IPoint.obtain();
                GLMapState.lonlat2Geo(this.m.longitude, this.m.latitude, iPoint0);
                this.k = iPoint0.x;
                this.l = iPoint0.y;
            }
            if(list0 != null && list0.size() > 0 && list1 != null) {
                int v1 = list1.size() <= 0 ? 0 : 1;
                if(this.i == null) {
                    v = 0;
                }
                if((v1 & v) != 0) {
                    this.h = new q(list1, list0);
                    this.h.a(this.s);
                }
            }
            this.a = new float[16];
            this.b = new float[4];
        }
    }

    private int a(Bitmap bitmap0) {
    }

    private void a(GLAnimation gLAnimation0) {
        if((gLAnimation0 instanceof GLTranslateAnimation)) {
            ((GLTranslateAnimation)gLAnimation0).mFromXDelta = (double)this.k;
            ((GLTranslateAnimation)gLAnimation0).mFromYDelta = (double)this.l;
            IPoint iPoint0 = IPoint.obtain();
            GLMapState.lonlat2Geo(((GLTranslateAnimation)gLAnimation0).mToXDelta, ((GLTranslateAnimation)gLAnimation0).mToYDelta, iPoint0);
            ((GLTranslateAnimation)gLAnimation0).mToXDelta = (double)iPoint0.x;
            ((GLTranslateAnimation)gLAnimation0).mToYDelta = (double)iPoint0.y;
            iPoint0.recycle();
        }
    }

    public void a() {
        try {
            if(this.h != null) {
                if(this.r == null) {
                    this.r = (b)this.j.getGLShader(5);
                }
                if(this.v == -1.0f) {
                    this.v = this.j.getUnitLengthByZoom(((int)this.u));
                }
                if(this.e) {
                    this.z = this.a(this.i.getBitmap());
                    this.h.a(this.z);
                    this.e = false;
                }
                this.d();
                int v = this.k - ((int)this.j.getMapConfig().getSX());
                this.C.x = (float)v;
                int v1 = this.l - ((int)this.j.getMapConfig().getSY());
                this.C.y = (float)v1;
                Matrix.setIdentityM(this.g, 0);
                Matrix.multiplyMM(this.g, 0, this.j.getProjectionMatrix(), 0, this.j.getViewMatrix(), 0);
                Matrix.translateM(this.g, 0, ((float)v), ((float)v1), 0.0f);
                this.d = this.x ? this.c() : this.b();
                Matrix.scaleM(this.g, 0, this.d, this.d, this.d);
                this.h.a(this.r, this.g);
                if(this.B) {
                    this.j.redrawInfoWindow();
                    this.B = false;
                    return;
                }
            }
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return;
        }
    }

    public void a(String s) {
    }

    private float b() {
        float f = this.j.getMapConfig().getMapPerPixelUnitLength();
        if((this.j.getMapConfig().getSZ() >= this.u)) {
            this.J = f;
            return f / this.J;
        }
        return f / this.v;
    }

    private float c() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public boolean checkInBounds() {
    }

    private void d() {
        if(!this.o && (this.n != null && !this.n.hasEnded())) {
            this.e();
            GLTransformation gLTransformation0 = new GLTransformation();
            this.n.getTransformation(AnimationUtils.currentAnimationTimeMillis(), gLTransformation0);
            if(!Double.isNaN(gLTransformation0.x) && !Double.isNaN(gLTransformation0.y)) {
                this.k = (int)gLTransformation0.x;
                this.l = (int)gLTransformation0.y;
                return;
            }
        }
        else {
            this.o = true;
        }
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public void destroy() {
        Bitmap bitmap0 = this.q;
        if(bitmap0 != null) {
            eq.b(bitmap0);
        }
        o o0 = this.y;
        if(o0 != null) {
            o0.a(this.z);
        }
        q q0 = this.h;
        if(q0 != null) {
            q0.c();
        }
    }

    private void e() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public IPoint getAnchor() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public BitmapDescriptor getBitmapDescriptor() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public FPoint getGeoPosition() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public int getHeight() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public String getId() {
        return this.f;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public int getInfoWindowOffsetX() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public int getInfoWindowOffsetY() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public Object getObject() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public LatLng getPosition() {
        return this.m;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public int getRealInfoWindowOffsetX() {
        return this.D;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public int getRealInfoWindowOffsetY() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public LatLng getRealPosition() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public Rect getRect() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public float getRotateAngle() {
        return 0.0f;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public String getSnippet() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public String getTitle() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public int getWidth() {
        float f = this.j.getMapConfig().getMapPerPixelUnitLength();
        return (int)(this.h.b() * this.d / f);
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public boolean isContains() {
        return this.y.a(this);
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public boolean isDestory() {
        return false;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public boolean isInfoWindowEnable() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public boolean isViewMode() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public boolean isVisible() {
        return this.p;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public boolean remove() {
        IAMapDelegate iAMapDelegate0 = this.j;
        if(iAMapDelegate0 != null) {
            iAMapDelegate0.removeGLModel(this.f);
        }
        return true;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public void setAnimation(Animation animation0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public void setGeoPoint(IPoint iPoint0) {
        if(iPoint0 != null) {
            this.k = iPoint0.x;
            this.l = iPoint0.y;
            DPoint dPoint0 = DPoint.obtain();
            GLMapState.geo2LonLat(this.k, this.l, dPoint0);
            this.m = new LatLng(dPoint0.y, dPoint0.x, false);
            dPoint0.recycle();
        }
        this.j.setRunLowFrame(false);
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public void setInfoWindowOffset(int v, int v1) throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.InfoWindowCalculate
    public void setInfoWindowShown(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IglModel
    public void setModelFixedLength(int v) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public void setObject(Object object0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public void setPosition(LatLng latLng0) {
        if(latLng0 != null) {
            this.m = latLng0;
            IPoint iPoint0 = IPoint.obtain();
            GLMapState.lonlat2Geo(latLng0.longitude, latLng0.latitude, iPoint0);
            this.k = iPoint0.x;
            this.l = iPoint0.y;
            iPoint0.recycle();
        }
        this.B = true;
        this.j.setRunLowFrame(false);
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public void setRotateAngle(float f) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public void setSnippet(String s) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public void setTitle(String s) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public void setVisible(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IglModel
    public void setZoomLimit(float f) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IglModel
    public void showInfoWindow() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IglModel
    public boolean startAnimation() {
        GLAnimation gLAnimation0 = this.n;
        if(gLAnimation0 != null) {
            if((gLAnimation0 instanceof GLAnimationSet)) {
                for(Object object0: ((GLAnimationSet)gLAnimation0).getAnimations()) {
                    this.a(((GLAnimation)object0));
                    ((GLAnimation)object0).setDuration(((GLAnimationSet)gLAnimation0).getDuration());
                }
            }
            else {
                this.a(gLAnimation0);
            }
            this.o = false;
            this.n.start();
        }
        return false;
    }
}

