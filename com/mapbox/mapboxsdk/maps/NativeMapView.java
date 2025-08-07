package com.mapbox.mapboxsdk.maps;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.mapboxsdk.annotations.Marker;
import com.mapbox.mapboxsdk.annotations.Polygon;
import com.mapbox.mapboxsdk.annotations.Polyline;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.geometry.LatLngBounds;
import com.mapbox.mapboxsdk.geometry.ProjectedMeters;
import com.mapbox.mapboxsdk.log.Logger;
import com.mapbox.mapboxsdk.maps.renderer.MapRenderer;
import com.mapbox.mapboxsdk.storage.FileSource;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import com.mapbox.mapboxsdk.style.layers.CannotAddLayerException;
import com.mapbox.mapboxsdk.style.layers.Layer;
import com.mapbox.mapboxsdk.style.layers.TransitionOptions;
import com.mapbox.mapboxsdk.style.light.Light;
import com.mapbox.mapboxsdk.style.sources.CannotAddSourceException;
import com.mapbox.mapboxsdk.style.sources.Source;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

final class NativeMapView implements NativeMap {
    interface StateCallback extends StyleCallback {
        void onCameraDidChange(boolean arg1);

        void onCameraIsChanging();

        void onCameraWillChange(boolean arg1);

        boolean onCanRemoveUnusedStyleImage(String arg1);

        void onDidBecomeIdle();

        void onDidFailLoadingMap(String arg1);

        void onDidFinishLoadingMap();

        void onDidFinishRenderingFrame(boolean arg1);

        void onDidFinishRenderingMap(boolean arg1);

        void onSourceChanged(String arg1);

        void onStyleImageMissing(String arg1);

        void onWillStartRenderingFrame();

        void onWillStartRenderingMap();
    }

    interface StyleCallback {
        void onDidFinishLoadingStyle();

        void onWillStartLoadingMap();
    }

    public interface ViewCallback {
        Bitmap getViewContent();
    }

    private static final String TAG;
    private final Thread dBO;
    private boolean hkp;
    private final MapRenderer iip;
    private SnapshotReadyCallback ijA;
    private final FileSource ijw;
    private ViewCallback ijx;
    private StateCallback ijy;
    private double[] ijz;
    private long nativePtr;
    private final float pixelRatio;

    static {
    }

    public NativeMapView(Context context0, float f, boolean z, ViewCallback nativeMapView$ViewCallback0, StateCallback nativeMapView$StateCallback0, MapRenderer mapRenderer0) {
    }

    public NativeMapView(Context context0, boolean z, ViewCallback nativeMapView$ViewCallback0, StateCallback nativeMapView$StateCallback0, MapRenderer mapRenderer0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public boolean BG(int v) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void By(int v) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public double Illllllllllllll(double f) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Illlllllllllllll(double f) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Illllllllllllllll(double f) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Illlllllllllllllll(double f) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Illllllllllllllllll(double f) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public RectF Wwwwwwwwwwwww(RectF rectF0) {
        return new RectF(rectF0.left / this.pixelRatio, rectF0.top / this.pixelRatio, rectF0.right / this.pixelRatio, rectF0.bottom / this.pixelRatio);
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public ProjectedMeters Wwwwwwwwwwwww(LatLng latLng0) {
        return this.qz("projectedMetersForLatLng") ? null : this.nativeProjectedMetersForLatLng(latLng0.getLatitude(), latLng0.getLongitude());
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public long[] Wwwwwwwwwwwwww(RectF rectF0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public long[] Wwwwwwwwwwwwwww(RectF rectF0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public long Wwwwwwwwwwwwwwwwwww(Marker marker0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionOptions transitionOptions0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0) {
    }

    private double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f) {
        if(arr_f == null) {
            arr_f = this.ijz;
        }
        this.ijz = null;
        return arr_f == null ? null : new double[]{arr_f[1] / ((double)this.pixelRatio), arr_f[0] / ((double)this.pixelRatio), arr_f[3] / ((double)this.pixelRatio), arr_f[2] / ((double)this.pixelRatio)};
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0) {
        return this.qz("addPolygon") ? 0L : this.nativeAddPolygons(new Polygon[]{polygon0})[0];
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polyline polyline0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, long v) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, long v) {
        if(this.qz("setPitch")) {
            return;
        }
        this.nativeSetPitch(f, v);
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0, String s) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, double[] arr_f1) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v) {
        if(this.qz("removeAnnotations")) {
            return;
        }
        this.nativeRemoveAnnotations(arr_v);
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, long v) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SnapshotReadyCallback mapboxMap$SnapshotReadyCallback0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0) {
        if(this.qz("addLayer")) {
            return;
        }
        this.nativeAddLayer(layer0.getNativePtr(), null);
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0, String s) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, double[] arr_f1) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Source source0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, int[] arr_v, double f, double f1) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0, int[] arr_v, double f, double f1) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public LatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProjectedMeters projectedMeters0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, String[] arr_s, Expression expression0) {
        if(this.qz("queryRenderedFeatures")) {
            return new ArrayList();
        }
        Feature[] arr_feature = this.nativeQueryRenderedFeaturesForPoint(pointF0.x / this.pixelRatio, pointF0.y / this.pixelRatio, arr_s, (expression0 == null ? null : expression0.toArray()));
        return arr_feature != null ? Arrays.asList(arr_feature) : new ArrayList();
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, String[] arr_s, Expression expression0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3, long v) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, long v) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, PointF pointF0, long v) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polyline polyline0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0, double f, double f1, double f2, double[] arr_f) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0, double f, double f1, double f2, double[] arr_f, long v) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0, double f, double f1, double f2, double[] arr_f, long v, boolean z) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0, long v) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0, int v) {
        if(this.qz("addLayerAt")) {
            return;
        }
        this.nativeAddLayerAt(layer0.getNativePtr(), v);
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Source source0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1, float f, byte[] arr_b) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng[] arr_latLng, RectF rectF0, double f, long v) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Image[] arr_image) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void Zz(long v) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void aZ(int v, int v1) {
        if(this.qz("resizeView")) {
            return;
        }
        int v2 = (int)Math.ceil(((float)v) / this.pixelRatio);
        int v3 = (int)Math.ceil(((float)v1) / this.pixelRatio);
        if(v2 >= 0) {
            if(v3 >= 0) {
                if(v2 > 0xFFFF) {
                    Logger.e("Mbgl-NativeMapView", String.format("Device returned an out of range width size, capping value at 65535 instead of %s", v2));
                    v2 = 0xFFFF;
                }
                if(v3 > 0xFFFF) {
                    Logger.e("Mbgl-NativeMapView", String.format("Device returned an out of range height size, capping value at 65535 instead of %s", v3));
                    v3 = 0xFFFF;
                }
                this.nativeResizeView(v2, v3);
                return;
            }
            throw new IllegalArgumentException("height cannot be negative.");
        }
        throw new IllegalArgumentException("width cannot be negative.");
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public LatLng bVK() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public double cpT() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public double cpV() {
        return this.qz("getZoom") ? 0.0 : this.nativeGetZoom();
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void cuj() {
        this.nativeTriggerRepaint();
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public int cur() {
        return this.qz("nativeGetPrefetchZoomDelta") ? 0 : this.nativeGetPrefetchZoomDelta();
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public double cuu() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public double cuv() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void cux() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public CameraPosition cuy() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void cuz() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void cvk() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public double cvl() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void cvm() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public String cvn() {
        return this.qz("getStyleUri") ? "" : this.nativeGetStyleUrl();
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public String cvo() {
        return this.qz("getStyleJson") ? "" : this.nativeGetStyleJson();
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public boolean cvp() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public List cvq() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public TransitionOptions cvr() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public Light cvs() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public double[] cvt() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public boolean cvu() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public long[] dS(List list0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public long[] dT(List list0) {
        return this.qz("addPolylines") ? new long[0] : this.nativeAddPolylines(((Polyline[])list0.toArray(new Polyline[list0.size()])));
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public long[] dU(List list0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void destroy() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public boolean getDebug() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public double getMaxZoom() {
        return this.qz("getMaxZoom") ? 0.0 : this.nativeGetMaxZoom();
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public double getMinZoom() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public long getNativePtr() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public float getPixelRatio() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public boolean isDestroyed() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public LatLng latLngForPixel(PointF pointF0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void nU(boolean z) {
        if(this.qz("setReachability")) {
            return;
        }
        this.nativeSetReachability(z);
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void nV(boolean z) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void nW(boolean z) {
    }

    private native void nativeAddAnnotationIcon(String arg1, int arg2, int arg3, float arg4, byte[] arg5) {
    }

    private native void nativeAddImage(String arg1, Bitmap arg2, float arg3, boolean arg4) {
    }

    private native void nativeAddImages(Image[] arg1) {
    }

    private native void nativeAddLayer(long arg1, String arg2) throws CannotAddLayerException {
    }

    private native void nativeAddLayerAbove(long arg1, String arg2) throws CannotAddLayerException {
    }

    private native void nativeAddLayerAt(long arg1, int arg2) throws CannotAddLayerException {
    }

    private native long[] nativeAddMarkers(Marker[] arg1) {
    }

    private native long[] nativeAddPolygons(Polygon[] arg1) {
    }

    private native long[] nativeAddPolylines(Polyline[] arg1) {
    }

    private native void nativeAddSource(Source arg1, long arg2) throws CannotAddSourceException {
    }

    private native void nativeCancelTransitions() {
    }

    private native void nativeDestroy() {
    }

    private native void nativeEaseTo(double arg1, double arg2, double arg3, long arg4, double arg5, double arg6, double[] arg7, boolean arg8) {
    }

    private native void nativeFlyTo(double arg1, double arg2, double arg3, long arg4, double arg5, double arg6, double[] arg7) {
    }

    private native double nativeGetBearing() {
    }

    private native CameraPosition nativeGetCameraForGeometry(Geometry arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7) {
    }

    private native CameraPosition nativeGetCameraForLatLngBounds(LatLngBounds arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7) {
    }

    private native CameraPosition nativeGetCameraPosition() {
    }

    private native boolean nativeGetDebug() {
    }

    private native Bitmap nativeGetImage(String arg1) {
    }

    private native LatLng nativeGetLatLng() {
    }

    private native Layer nativeGetLayer(String arg1) {
    }

    private native Layer[] nativeGetLayers() {
    }

    private native Light nativeGetLight() {
    }

    private native double nativeGetMaxPitch() {
    }

    private native double nativeGetMaxZoom() {
    }

    private native double nativeGetMetersPerPixelAtLatitude(double arg1, double arg2) {
    }

    private native double nativeGetMinPitch() {
    }

    private native double nativeGetMinZoom() {
    }

    private native double nativeGetPitch() {
    }

    private native boolean nativeGetPrefetchTiles() {
    }

    private native int nativeGetPrefetchZoomDelta() {
    }

    private native Source nativeGetSource(String arg1) {
    }

    private native Source[] nativeGetSources() {
    }

    private native String nativeGetStyleJson() {
    }

    private native String nativeGetStyleUrl() {
    }

    private native double nativeGetTopOffsetPixelsForAnnotationSymbol(String arg1) {
    }

    private native long nativeGetTransitionDelay() {
    }

    private native long nativeGetTransitionDuration() {
    }

    private native TransitionOptions nativeGetTransitionOptions() {
    }

    private native void nativeGetVisibleCoordinateBounds(double[] arg1) {
    }

    private native double nativeGetZoom() {
    }

    private native void nativeInitialize(NativeMapView arg1, FileSource arg2, MapRenderer arg3, float arg4, boolean arg5) {
    }

    private native boolean nativeIsFullyLoaded() {
    }

    private native void nativeJumpTo(double arg1, double arg2, double arg3, double arg4, double arg5, double[] arg6) {
    }

    private native LatLng nativeLatLngForPixel(float arg1, float arg2) {
    }

    private native LatLng nativeLatLngForProjectedMeters(double arg1, double arg2) {
    }

    private native void nativeLatLngsForPixels(double[] arg1, double[] arg2, float arg3) {
    }

    private native void nativeMoveBy(double arg1, double arg2, long arg3) {
    }

    private native void nativeOnLowMemory() {
    }

    private native PointF nativePixelForLatLng(double arg1, double arg2) {
    }

    private native void nativePixelsForLatLngs(double[] arg1, double[] arg2, float arg3) {
    }

    private native ProjectedMeters nativeProjectedMetersForLatLng(double arg1, double arg2) {
    }

    private native long[] nativeQueryPointAnnotations(RectF arg1) {
    }

    private native Feature[] nativeQueryRenderedFeaturesForBox(float arg1, float arg2, float arg3, float arg4, String[] arg5, Object[] arg6) {
    }

    private native Feature[] nativeQueryRenderedFeaturesForPoint(float arg1, float arg2, String[] arg3, Object[] arg4) {
    }

    private native long[] nativeQueryShapeAnnotations(RectF arg1) {
    }

    private native void nativeRemoveAnnotationIcon(String arg1) {
    }

    private native void nativeRemoveAnnotations(long[] arg1) {
    }

    private native void nativeRemoveImage(String arg1) {
    }

    private native boolean nativeRemoveLayer(long arg1) {
    }

    private native boolean nativeRemoveLayerAt(int arg1) {
    }

    private native boolean nativeRemoveSource(Source arg1, long arg2) {
    }

    private native void nativeResetNorth() {
    }

    private native void nativeResetPosition() {
    }

    private native void nativeResetZoom() {
    }

    private native void nativeResizeView(int arg1, int arg2) {
    }

    private native void nativeRotateBy(double arg1, double arg2, double arg3, double arg4, long arg5) {
    }

    private native void nativeSetBearing(double arg1, long arg2) {
    }

    private native void nativeSetBearingXY(double arg1, double arg2, double arg3, long arg4) {
    }

    private native void nativeSetDebug(boolean arg1) {
    }

    private native void nativeSetGestureInProgress(boolean arg1) {
    }

    private native void nativeSetLatLng(double arg1, double arg2, double[] arg3, long arg4) {
    }

    private native void nativeSetLatLngBounds(LatLngBounds arg1) {
    }

    private native void nativeSetMaxPitch(double arg1) {
    }

    private native void nativeSetMaxZoom(double arg1) {
    }

    private native void nativeSetMinPitch(double arg1) {
    }

    private native void nativeSetMinZoom(double arg1) {
    }

    private native void nativeSetPitch(double arg1, long arg2) {
    }

    private native void nativeSetPrefetchTiles(boolean arg1) {
    }

    private native void nativeSetPrefetchZoomDelta(int arg1) {
    }

    private native void nativeSetReachability(boolean arg1) {
    }

    private native void nativeSetStyleJson(String arg1) {
    }

    private native void nativeSetStyleUrl(String arg1) {
    }

    private native void nativeSetTransitionDelay(long arg1) {
    }

    private native void nativeSetTransitionDuration(long arg1) {
    }

    private native void nativeSetTransitionOptions(TransitionOptions arg1) {
    }

    private native void nativeSetVisibleCoordinateBounds(LatLng[] arg1, RectF arg2, double arg3, long arg4) {
    }

    private native void nativeSetZoom(double arg1, double arg2, double arg3, long arg4) {
    }

    private native void nativeTakeSnapshot() {
    }

    private native void nativeTriggerRepaint() {
    }

    private native void nativeUpdateMarker(long arg1, double arg2, double arg3, String arg4) {
    }

    private native void nativeUpdatePolygon(long arg1, Polygon arg2) {
    }

    private native void nativeUpdatePolyline(long arg1, Polyline arg2) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void no(String s) {
    }

    private void onCameraDidChange(boolean z) {
    }

    private void onCameraIsChanging() {
        StateCallback nativeMapView$StateCallback0 = this.ijy;
        if(nativeMapView$StateCallback0 != null) {
            nativeMapView$StateCallback0.onCameraIsChanging();
        }
    }

    private void onCameraWillChange(boolean z) {
    }

    private boolean onCanRemoveUnusedStyleImage(String s) {
        return this.ijy == null ? true : this.ijy.onCanRemoveUnusedStyleImage(s);
    }

    private void onDidBecomeIdle() {
        StateCallback nativeMapView$StateCallback0 = this.ijy;
        if(nativeMapView$StateCallback0 != null) {
            nativeMapView$StateCallback0.onDidBecomeIdle();
        }
    }

    private void onDidFailLoadingMap(String s) {
    }

    private void onDidFinishLoadingMap() {
    }

    private void onDidFinishLoadingStyle() {
    }

    private void onDidFinishRenderingFrame(boolean z) {
    }

    private void onDidFinishRenderingMap(boolean z) {
        StateCallback nativeMapView$StateCallback0 = this.ijy;
        if(nativeMapView$StateCallback0 != null) {
            nativeMapView$StateCallback0.onDidFinishRenderingMap(z);
        }
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void onLowMemory() {
    }

    protected void onSnapshotReady(Bitmap bitmap0) {
    }

    private void onSourceChanged(String s) {
    }

    private void onStyleImageMissing(String s) {
    }

    private void onWillStartLoadingMap() {
    }

    private void onWillStartRenderingFrame() {
    }

    private void onWillStartRenderingMap() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public PointF pixelForLatLng(LatLng latLng0) {
        if(this.qz("pixelForLatLng")) {
            return new PointF();
        }
        PointF pointF0 = this.nativePixelForLatLng(latLng0.getLatitude(), latLng0.getLongitude());
        pointF0.set(pointF0.x * this.pixelRatio, pointF0.y * this.pixelRatio);
        return pointF0;
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void qr(String s) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public Layer qs(String s) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public boolean qt(String s) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public Source qu(String s) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public boolean qv(String s) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public Bitmap qw(String s) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public double qx(String s) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void qy(String s) {
    }

    private boolean qz(String s) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void setApiBaseUrl(String s) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void setDebug(boolean z) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void setOnFpsChangedListener(OnFpsChangedListener mapboxMap$OnFpsChangedListener0) {

        class com.mapbox.mapboxsdk.maps.NativeMapView.1 implements Runnable {
            final Handler TX;
            final OnFpsChangedListener ijB;
            final NativeMapView ijC;

            com.mapbox.mapboxsdk.maps.NativeMapView.1(NativeMapView nativeMapView0, OnFpsChangedListener mapboxMap$OnFpsChangedListener0, Handler handler0) {
            }

            @Override
            public void run() {
                if(this.ijB != null) {
                    this.ijC.iip.setOnFpsChangedListener(new OnFpsChangedListener() {
                        final com.mapbox.mapboxsdk.maps.NativeMapView.1 ijD;

                        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnFpsChangedListener
                        public void Illlllllllllllllllllllll(double f) {

                            class com.mapbox.mapboxsdk.maps.NativeMapView.1.1.1 implements Runnable {
                                final double ijE;
                                final com.mapbox.mapboxsdk.maps.NativeMapView.1.1 ijF;

                                com.mapbox.mapboxsdk.maps.NativeMapView.1.1.1(com.mapbox.mapboxsdk.maps.NativeMapView.1.1 nativeMapView$1$10, double f) {
                                }

                                @Override
                                public void run() {
                                }
                            }

                        }
                    });
                    return;
                }
                this.ijC.iip.setOnFpsChangedListener(null);
            }
        }

    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public void setStyleJson(String s) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMap
    public List tX() {
    }
}

