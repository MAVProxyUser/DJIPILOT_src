package com.mapbox.mapboxsdk.maps;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import com.mapbox.geojson.Geometry;
import com.mapbox.mapboxsdk.annotations.Marker;
import com.mapbox.mapboxsdk.annotations.Polygon;
import com.mapbox.mapboxsdk.annotations.Polyline;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.geometry.LatLngBounds;
import com.mapbox.mapboxsdk.geometry.ProjectedMeters;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import com.mapbox.mapboxsdk.style.layers.Layer;
import com.mapbox.mapboxsdk.style.layers.TransitionOptions;
import com.mapbox.mapboxsdk.style.light.Light;
import com.mapbox.mapboxsdk.style.sources.Source;
import java.util.List;

interface NativeMap {
    boolean BG(int arg1);

    void By(int arg1);

    double Illllllllllllll(double arg1);

    void Illlllllllllllll(double arg1);

    void Illllllllllllllll(double arg1);

    void Illlllllllllllllll(double arg1);

    void Illllllllllllllllll(double arg1);

    RectF Wwwwwwwwwwwww(RectF arg1);

    ProjectedMeters Wwwwwwwwwwwww(LatLng arg1);

    long[] Wwwwwwwwwwwwww(RectF arg1);

    long[] Wwwwwwwwwwwwwww(RectF arg1);

    long Wwwwwwwwwwwwwwwwwww(Marker arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwww(Marker arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwww(TransitionOptions arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds arg1);

    long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon arg1);

    long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polyline arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double arg1, long arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double arg1, long arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer arg1, String arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arg1, double[] arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arg1);

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double arg1, double arg2, long arg3);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SnapshotReadyCallback arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer arg1, String arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arg1, double[] arg2);

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Source arg1);

    CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry arg1, int[] arg2, double arg3, double arg4);

    CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds arg1, int[] arg2, double arg3, double arg4);

    LatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProjectedMeters arg1);

    List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF arg1, String[] arg2, Expression arg3);

    List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF arg1, String[] arg2, Expression arg3);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double arg1, double arg2, double arg3, double arg4, long arg5);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double arg1, double arg2, double arg3, long arg4);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double arg1, PointF arg2, long arg3);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polyline arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng arg1, double arg2, double arg3, double arg4, double[] arg5);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng arg1, double arg2, double arg3, double arg4, double[] arg5, long arg6);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng arg1, double arg2, double arg3, double arg4, double[] arg5, long arg6, boolean arg7);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng arg1, long arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer arg1, int arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Source arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, int arg2, int arg3, float arg4, byte[] arg5);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng[] arg1, RectF arg2, double arg3, long arg4);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Image[] arg1);

    void Zz(long arg1);

    void aZ(int arg1, int arg2);

    LatLng bVK();

    double cpT();

    double cpV();

    void cuj();

    int cur();

    double cuu();

    double cuv();

    void cux();

    CameraPosition cuy();

    void cuz();

    void cvk();

    double cvl();

    void cvm();

    String cvn();

    String cvo();

    boolean cvp();

    List cvq();

    TransitionOptions cvr();

    Light cvs();

    double[] cvt();

    boolean cvu();

    long[] dS(List arg1);

    long[] dT(List arg1);

    long[] dU(List arg1);

    void destroy();

    boolean getDebug();

    double getMaxZoom();

    double getMinZoom();

    long getNativePtr();

    float getPixelRatio();

    boolean isDestroyed();

    LatLng latLngForPixel(PointF arg1);

    void nU(boolean arg1);

    void nV(boolean arg1);

    void nW(boolean arg1);

    void no(String arg1);

    void onLowMemory();

    PointF pixelForLatLng(LatLng arg1);

    void qr(String arg1);

    Layer qs(String arg1);

    boolean qt(String arg1);

    Source qu(String arg1);

    boolean qv(String arg1);

    Bitmap qw(String arg1);

    double qx(String arg1);

    void qy(String arg1);

    void setApiBaseUrl(String arg1);

    void setDebug(boolean arg1);

    void setOnFpsChangedListener(OnFpsChangedListener arg1);

    void setStyleJson(String arg1);

    List tX();
}

