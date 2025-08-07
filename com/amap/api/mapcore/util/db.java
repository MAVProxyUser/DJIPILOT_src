package com.amap.api.mapcore.util;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint.Align;
import android.graphics.Paint.Cap;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.opengl.GLES20;
import android.os.RemoteException;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.TextOptions;
import com.autonavi.amap.mapcore.interfaces.IMarkerAction;
import com.autonavi.amap.mapcore.interfaces.IOverlayImage;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.overlays.ITextDelegate;
import com.autonavi.base.amap.mapcore.FPoint;
import com.autonavi.base.amap.mapcore.Rectangle;
import com.autonavi.base.amap.mapcore.interfaces.IAnimation;
import java.util.List;

public class db implements ITextDelegate {
    private int A;
    private boolean B;
    private List C;
    private boolean D;
    private boolean E;
    private float[] F;
    private static int a;
    private float b;
    private float c;
    private int d;
    private int e;
    private FPoint f;
    private int g;
    private BitmapDescriptor h;
    private int i;
    private int j;
    private String k;
    private LatLng l;
    private float m;
    private float n;
    private boolean o;
    private u p;
    private Object q;
    private String r;
    private int s;
    private int t;
    private int u;
    private Typeface v;
    private float w;
    private Rect x;
    private Paint y;
    private int z;

    static {
    }

    public db(TextOptions textOptions0, u u0) throws RemoteException {
    }

    private int a(boolean z, BitmapDescriptor bitmapDescriptor0) {
    }

    private static String a(String s) {
    }

    private void a() {
        if(this.r != null && this.r.trim().length() > 0) {
            try {
                this.y.setTypeface(this.v);
                this.y.setSubpixelText(true);
                this.y.setAntiAlias(true);
                this.y.setStrokeWidth(5.0f);
                this.y.setStrokeCap(Paint.Cap.ROUND);
                this.y.setTextSize(((float)this.u));
                this.y.setTextAlign(Paint.Align.CENTER);
                this.y.setColor(this.t);
                Paint.FontMetrics paint$FontMetrics0 = this.y.getFontMetrics();
                int v = (int)(paint$FontMetrics0.descent - paint$FontMetrics0.ascent);
                int v1 = (int)((((float)v) - paint$FontMetrics0.bottom - paint$FontMetrics0.top) / 2.0f);
                this.y.getTextBounds(this.r, 0, this.r.length(), this.x);
                Bitmap bitmap0 = Bitmap.createBitmap(this.x.width() + 6, v, Bitmap.Config.ARGB_8888);
                Canvas canvas0 = new Canvas(bitmap0);
                canvas0.drawColor(this.s);
                canvas0.drawText(this.r, ((float)(this.x.centerX() + 3)), ((float)v1), this.y);
                this.h = BitmapDescriptorFactory.fromBitmap(bitmap0);
                this.i = this.h.getWidth();
                this.j = this.h.getHeight();
            }
            catch(Throwable throwable0) {
                hd.c(throwable0, "TextDelegateImp", "initBitmap");
            }
            return;
        }
    }

    private void a(x x0) {
    }

    private void a(IAMapDelegate iAMapDelegate0, float[] arr_f, int v, float f) throws RemoteException {
    }

    private void b() {
    }

    private void c() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public boolean calFPoint() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public boolean checkInBounds() {
        Rectangle rectangle0 = this.p.c().getMapConfig().getGeoRectangle();
        return rectangle0 != null && (rectangle0.contains(this.z, this.A));
    }

    private int d() {
        int[] arr_v = {0};
        GLES20.glGenTextures(1, arr_v, 0);
        return arr_v[0];
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void destroy(boolean z) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public void drawMarker(IAMapDelegate iAMapDelegate0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public void drawMarker(IAMapDelegate iAMapDelegate0, float[] arr_f, int v, float f) {
    }

    private void e() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public boolean equalsRemote(IOverlayImage iOverlayImage0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IText
    public int getAlignX() throws RemoteException {
        return this.d;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IText
    public int getAlignY() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getAnchorU() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getAnchorV() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IText
    public int getBackgroundColor() throws RemoteException {
        return this.s;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IText
    public int getFontColor() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IText
    public int getFontSize() throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public IAnimation getIAnimation() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public IMarkerAction getIMarkerAction() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public String getId() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public Object getObject() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public LatLng getPosition() {
        return this.l;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public Rect getRect() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getRotateAngle() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IText
    public String getText() throws RemoteException {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public int getTextureId() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IText
    public Typeface getTypeface() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getZIndex() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public int hashCodeRemote() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public boolean isAllowLow() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public boolean isBelowMaskLayer() {
        return false;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public boolean isInfoWindowShown() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public boolean isOnTap() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public boolean isVisible() {
        return this.o;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public void loadTexture(IAMapDelegate iAMapDelegate0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public void reLoadTexture() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public boolean remove() {
        boolean z;
        synchronized(this) {
            this.b();
            this.o = false;
            z = this.p.a(this);
        }
        return z;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IText
    public void setAlign(int v, int v1) throws RemoteException {
        this.d = v;
        switch(v) {
            case 1: {
                this.m = 0.0f;
                break;
            }
            case 2: {
                this.m = 1.0f;
                break;
            }
            case 4: {
                this.m = 0.5f;
                break;
            }
            default: {
                this.m = 0.5f;
            }
        }
        this.e = v1;
        switch(v1) {
            case 8: {
                this.n = 0.0f;
                this.b();
                return;
            }
            case 16: {
                this.n = 1.0f;
                this.b();
                return;
            }
            case 0x20: {
                this.n = 0.5f;
                this.b();
                return;
            }
            default: {
                this.n = 0.5f;
                this.b();
                return;
            }
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setAnchor(float f, float f1) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IText
    public void setBackgroundColor(int v) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IText
    public void setFontColor(int v) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IText
    public void setFontSize(int v) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setObject(Object object0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayImageDelegate
    public void setOnTap(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setPosition(LatLng latLng0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setRotateAngle(float f) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IText
    public void setText(String s) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IText
    public void setTypeface(Typeface typeface0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setVisible(boolean z) {
        if(this.o == z) {
            return;
        }
        this.o = z;
        this.b();
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setZIndex(float f) {
        this.w = f;
        this.p.f();
    }
}

