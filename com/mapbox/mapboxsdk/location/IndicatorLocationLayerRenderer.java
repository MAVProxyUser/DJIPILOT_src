package com.mapbox.mapboxsdk.location;

import android.graphics.Bitmap;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.Style;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import com.mapbox.mapboxsdk.style.layers.Layer;
import com.mapbox.mapboxsdk.style.layers.PropertyValue;

class IndicatorLocationLayerRenderer implements LocationLayerRenderer {
    private Style gYR;
    private Layer gZY;
    private final LayerSourceProvider ibl;
    private LatLng ibm;
    private double ibn;
    private float ibo;

    IndicatorLocationLayerRenderer(LayerSourceProvider layerSourceProvider0) {
    }

    private void Kkkk(double f) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Kkkkk(double f) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Kkkkkk(double f) {
    }

    private void Kkkkkkkkkkkkkk(int v, boolean z) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Kkkkkkkkkkkkkkk(int v, boolean z) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void QQOOOOOO(Float float0) {
        this.gZY.Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{LocationPropertyFactory.QQOO(float0)});
        this.ibo = (float)float0;
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void QQOOOOOOO(Float float0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void QQOOOOOOOO(Float float0) {
        this.Kkkk(((double)(((float)float0))));
    }

    private void Wwwwwwwwwwwwwwww(LatLng latLng0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwww(boolean z, int v) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwww(float f, int v) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, String s4) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Style style0) {
        this.gYR = style0;
        this.gZY = this.ibl.cqD();
        LatLng latLng0 = this.ibm;
        if(latLng0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(latLng0);
        }
        this.Kkkk(this.ibn);
        this.QQOOOOOO(Float.valueOf(this.ibo));
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Float float0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Bitmap bitmap0, Bitmap bitmap1, Bitmap bitmap2, Bitmap bitmap3, Bitmap bitmap4, Bitmap bitmap5) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponentPositionManager locationComponentPositionManager0) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void cqz() {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void hide() {
    }

    private void ng(boolean z) {
    }

    @Override  // com.mapbox.mapboxsdk.location.LocationLayerRenderer
    public void nh(boolean z) {
    }
}

