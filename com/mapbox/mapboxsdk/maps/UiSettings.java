package com.mapbox.mapboxsdk.maps;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageView;
import com.mapbox.mapboxsdk.R.dimen;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.maps.widgets.CompassView;

public final class UiSettings {
    private final Projection gYL;
    private final MapView hYk;
    private final int[] iiT;
    private final int[] iiX;
    CompassView iiq;
    private boolean ije;
    private boolean ijf;
    private boolean ijg;
    private boolean ijh;
    private boolean iji;
    private boolean ijj;
    private boolean ijk;
    boolean ikA;
    boolean ikB;
    private double ikC;
    private final FocalPointChangeListener ikk;
    ImageView ikl;
    private final int[] ikn;
    private AttributionDialogManager iko;
    ImageView ikp;
    private boolean ikq;
    private boolean ikr;
    private boolean iks;
    private boolean ikt;
    private boolean iku;
    private boolean ikv;
    private float ikw;
    private boolean ikx;
    private PointF iky;
    boolean ikz;
    private final float pixelRatio;

    UiSettings(Projection projection0, FocalPointChangeListener focalPointChangeListener0, float f, MapView mapView0) {
    }

    public void BH(int v) {
    }

    public void BI(int v) {
    }

    public void BJ(int v) {
    }

    public void BK(int v) {
    }

    private void Illllllllllllllllllllllllll(View view0, int v) {
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
        frameLayout$LayoutParams0.gravity = v;
        view0.setLayoutParams(frameLayout$LayoutParams0);
    }

    private void Kkkkkkkkkkkkkk(Bundle bundle0) {
    }

    private void Kkkkkkkkkkkkkkk(Bundle bundle0) {
    }

    private void Kkkkkkkkkkkkkkkk(Bundle bundle0) {
    }

    private void Kkkkkkkkkkkkkkkkk(Bundle bundle0) {
        this.od(bundle0.getBoolean("mapbox_deselectMarkerOnTap"));
    }

    private void Kkkkkkkkkkkkkkkkkk(Bundle bundle0) {
    }

    private void Kkkkkkkkkkkkkkkkkkk(Bundle bundle0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkk(Bundle bundle0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkk(Bundle bundle0) {
        bundle0.putInt("mapbox_logoGravity", this.cuU());
        bundle0.putInt("mapbox_logoMarginLeft", this.cvS());
        bundle0.putInt("mapbox_logoMarginTop", this.cvT());
        bundle0.putInt("mapbox_logoMarginRight", this.cvU());
        bundle0.putInt("mapbox_logoMarginBottom", this.cvV());
        bundle0.putBoolean("mapbox_logoEnabled", this.cvR());
    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(Bundle bundle0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(Bundle bundle0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkk(Bundle bundle0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(Bundle bundle0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkk(int v, int v1, int v2, int v3) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(int v, int v1, int v2, int v3) {
        ImageView imageView0 = this.ikp;
        if(imageView0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(imageView0, this.iiX, v, v1, v2, v3);
        }
    }

    public void Www(int v, int v1, int v2, int v3) {
        CompassView compassView0 = this.iiq;
        if(compassView0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(compassView0, this.iiT, v, v1, v2, v3);
        }
    }

    public void Wwwwwwwwwwwwwwww(PointF pointF0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPosition cameraPosition0) {
        this.ikC = -cameraPosition0.bearing;
        CompassView compassView0 = this.iiq;
        if(compassView0 != null) {
            compassView0.Illllllllll(this.ikC);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapOptions mapboxMapOptions0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, MapboxMapOptions mapboxMapOptions0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapOptions mapboxMapOptions0, Resources resources0) {
        this.ikB = true;
        this.ikp = this.hYk.ctZ();
        this.nZ(mapboxMapOptions0.cuT());
        this.BI(mapboxMapOptions0.cuU());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0, mapboxMapOptions0.cuV());
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, MapboxMapOptions mapboxMapOptions0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int[] arr_v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, int[] arr_v) {
        if(arr_v != null) {
            this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(arr_v[0], arr_v[1], arr_v[2], arr_v[3]);
            return;
        }
        int v = (int)resources0.getDimension(dimen.mapbox_four_dp);
        this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(v, v, v, v);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int[] arr_v, int v, int v1, int v2, int v3) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapOptions mapboxMapOptions0, Resources resources0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributionDialogManager attributionDialogManager0) {
    }

    public void by(float f) {
    }

    public PointF coF() {
    }

    public int cuQ() {
    }

    public int cuU() {
    }

    public boolean cvM() {
    }

    public int cvN() {
    }

    public int cvO() {
    }

    public int cvP() {
        return this.iiT[2];
    }

    public int cvQ() {
    }

    public boolean cvR() {
    }

    public int cvS() {
    }

    public int cvT() {
    }

    public int cvU() {
        return this.iiX[2];
    }

    public int cvV() {
    }

    public boolean cvW() {
    }

    public AttributionDialogManager cvX() {
    }

    public int cvY() {
        return this.ikn[0];
    }

    public int cvZ() {
    }

    public int cva() {
    }

    public int cwa() {
    }

    public int cwb() {
    }

    public boolean cwc() {
    }

    public boolean cwd() {
    }

    public float cwe() {
        return this.ikw;
    }

    public boolean cwf() {
    }

    public boolean cwg() {
    }

    public boolean cwh() {
    }

    public boolean cwi() {
    }

    public boolean cwj() {
    }

    public boolean cwk() {
    }

    public boolean cwl() {
    }

    public boolean cwm() {
        return this.ikv;
    }

    public boolean cwn() {
    }

    public Drawable getCompassImage() {
        return this.iiq == null ? null : this.iiq.getCompassImage();
    }

    public float getHeight() {
    }

    float getPixelRatio() {
    }

    public float getWidth() {
    }

    public void invalidate() {
    }

    public boolean isCompassEnabled() {
    }

    public boolean isRotateGesturesEnabled() {
    }

    public boolean isScrollGesturesEnabled() {
    }

    public boolean isTiltGesturesEnabled() {
    }

    public boolean isZoomGesturesEnabled() {
    }

    public void nY(boolean z) {
    }

    public void nZ(boolean z) {
    }

    public void oa(boolean z) {
        if((z) && !this.ikA) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hYk.getContext(), this.hYk.iio);
        }
        ImageView imageView0 = this.ikl;
        if(imageView0 != null) {
            imageView0.setVisibility((z ? 0 : 8));
        }
    }

    public void ob(boolean z) {
    }

    public void oc(boolean z) {
    }

    public void od(boolean z) {
    }

    public void oe(boolean z) {
    }

    public void og(boolean z) {
    }

    public void oh(boolean z) {
    }

    public void oi(boolean z) {
    }

    public void oj(boolean z) {
    }

    public void ok(boolean z) {
    }

    public void ol(boolean z) {
    }

    public void om(boolean z) {
    }

    void onRestoreInstanceState(Bundle bundle0) {
    }

    void onSaveInstanceState(Bundle bundle0) {
    }

    public void setAllGesturesEnabled(boolean z) {
        this.setScrollGesturesEnabled(z);
        this.setRotateGesturesEnabled(z);
        this.setTiltGesturesEnabled(z);
        this.setZoomGesturesEnabled(z);
        this.ob(z);
        this.oc(z);
    }

    public void setCompassEnabled(boolean z) {
    }

    public void setCompassImage(Drawable drawable0) {
    }

    public void setRotateGesturesEnabled(boolean z) {
    }

    public void setScrollGesturesEnabled(boolean z) {
    }

    public void setTiltGesturesEnabled(boolean z) {
    }

    public void setZoomGesturesEnabled(boolean z) {
    }
}

