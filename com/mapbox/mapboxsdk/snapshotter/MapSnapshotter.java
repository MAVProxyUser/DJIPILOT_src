package com.mapbox.mapboxsdk.snapshotter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.widget.TextView;
import com.mapbox.mapboxsdk.attribution.AttributionLayout;
import com.mapbox.mapboxsdk.attribution.AttributionMeasure;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.geometry.LatLngBounds;
import com.mapbox.mapboxsdk.log.Logger;
import com.mapbox.mapboxsdk.maps.Image;
import com.mapbox.mapboxsdk.maps.Style.Builder;
import com.mapbox.mapboxsdk.storage.FileSource;
import com.mapbox.mapboxsdk.style.layers.Layer;
import com.mapbox.mapboxsdk.style.sources.Source;

public class MapSnapshotter {
    public interface ErrorHandler {
        void onError(String arg1);
    }

    class Logo {
        final MapSnapshotter inp;
        private Bitmap inr;
        private Bitmap ins;
        private float scale;

        Logo(Bitmap bitmap0, Bitmap bitmap1, float f) {
            this.inr = bitmap0;
            this.ins = bitmap1;
            this.scale = f;
        }

        public Bitmap cxf() {
        }

        public Bitmap cxg() {
        }

        public float getScale() {
        }
    }

    public interface Observer {
        void onDidFinishLoadingStyle();

        void onStyleImageMissing(String arg1);
    }

    public static class Options {
        private int height;
        private CameraPosition iiP;
        private Builder ijK;
        private String ijp;
        private boolean ini;
        private LatLngBounds int;
        private String inu;
        private float pixelRatio;
        private int width;

        public Options(int v, int v1) {
        }

        public Options Wwwwww(String[] arr_s) {
        }

        public Options Wwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPosition cameraPosition0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Options mapSnapshotter$Options0) {
        }

        public Options Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options mapSnapshotter$Options0) {
        }

        public Options Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder style$Builder0) {
        }

        static CameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options mapSnapshotter$Options0) {
        }

        static LatLngBounds Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options mapSnapshotter$Options0) {
            return mapSnapshotter$Options0.int;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options mapSnapshotter$Options0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options mapSnapshotter$Options0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options mapSnapshotter$Options0) {
            return mapSnapshotter$Options0.pixelRatio;
        }

        public Options bz(float f) {
        }

        public String cuJ() {
        }

        public String cuK() {
        }

        public CameraPosition cuy() {
        }

        public String cvh() {
        }

        public String cvn() {
            return this.ijK == null ? "mapbox://styles/mapbox/streets-v11" : this.ijK.getUri();
        }

        public String cvo() {
        }

        public Builder cxh() {
        }

        public LatLngBounds cxi() {
        }

        @Deprecated
        public String cxj() {
            return this.ijK == null ? "mapbox://styles/mapbox/streets-v11" : this.ijK.getUri();
        }

        public int getHeight() {
        }

        public float getPixelRatio() {
        }

        public int getWidth() {
            return this.width;
        }

        public Options ox(boolean z) {
            this.ini = z;
            return this;
        }

        public Options qK(String s) {
        }

        public Options qL(String s) {
        }

        public Options qM(String s) {
        }

        public Options qN(String s) {
        }

        public Options qO(String s) {
        }
    }

    public interface SnapshotReadyCallback {
        void onSnapshotReady(MapSnapshot arg1);
    }

    private static final String TAG;
    private final Context context;
    private boolean ijL;
    private static final int inj;
    private Options ink;
    private SnapshotReadyCallback inl;
    private ErrorHandler inm;
    private Observer inn;
    private long nativePtr;

    public MapSnapshotter(Context context0, Options mapSnapshotter$Options0) {
    }

    private Logo Kk(Bitmap bitmap0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0, String s) {
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, Bitmap bitmap1) {
    }

    static ErrorHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapSnapshotter mapSnapshotter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0, String s) {
    }

    private TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapSnapshot mapSnapshot0, boolean z, float f) {
    }

    private AttributionMeasure Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapSnapshot mapSnapshot0, Bitmap bitmap0, int v) {
    }

    static SnapshotReadyCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapSnapshotter mapSnapshotter0) {
        return mapSnapshotter0.inl;
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapSnapshot mapSnapshot0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, Canvas canvas0, int v, AttributionLayout attributionLayout0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, AttributionMeasure attributionMeasure0, PointF pointF0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapSnapshot mapSnapshot0, Bitmap bitmap0, Canvas canvas0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapSnapshot mapSnapshot0, Canvas canvas0, int v, AttributionLayout attributionLayout0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapSnapshot mapSnapshot0, Canvas canvas0, AttributionMeasure attributionMeasure0, AttributionLayout attributionLayout0) {
        PointF pointF0 = attributionLayout0.cpz();
        if(pointF0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, attributionMeasure0, pointF0);
            return;
        }
        Bitmap bitmap0 = mapSnapshot0.getBitmap();
        Logger.e("Mbgl-MapSnapshotter", String.format("Could not generate attribution for snapshot size: %s x %s. You are required to provide your own attribution for the used sources: %s", bitmap0.getWidth(), bitmap0.getHeight(), mapSnapshot0.cxd()));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Layer layer0, int v) {
        this.nativeAddLayerAt(layer0.getNativePtr(), v);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Source source0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapSnapshot mapSnapshot0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer mapSnapshotter$Observer0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SnapshotReadyCallback mapSnapshotter$SnapshotReadyCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SnapshotReadyCallback mapSnapshotter$SnapshotReadyCallback0, ErrorHandler mapSnapshotter$ErrorHandler0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0, boolean z) {
    }

    public void cancel() {
    }

    private void checkThread() {
    }

    @Override
    protected native void finalize() throws Throwable {
    }

    private native void nativeAddImages(Image[] arg1) {
    }

    private native void nativeAddLayerAbove(long arg1, String arg2) {
    }

    private native void nativeAddLayerAt(long arg1, int arg2) {
    }

    private native void nativeAddLayerBelow(long arg1, String arg2) {
    }

    private native void nativeAddSource(Source arg1, long arg2) {
    }

    protected native void nativeCancel() {
    }

    private native Layer nativeGetLayer(String arg1) {
    }

    private native Source nativeGetSource(String arg1) {
    }

    protected native void nativeInitialize(MapSnapshotter arg1, FileSource arg2, float arg3, int arg4, int arg5, String arg6, String arg7, LatLngBounds arg8, CameraPosition arg9, boolean arg10, String arg11) {
    }

    protected native void nativeStart() {
    }

    protected void onDidFailLoadingStyle(String s) {
    }

    protected void onDidFinishLoadingStyle() {
    }

    protected void onSnapshotFailed(String s) {

        class com.mapbox.mapboxsdk.snapshotter.MapSnapshotter.2 implements Runnable {
            final MapSnapshotter inp;
            final String inq;

            com.mapbox.mapboxsdk.snapshotter.MapSnapshotter.2(MapSnapshotter mapSnapshotter0, String s) {
            }

            @Override
            public void run() {
            }
        }

    }

    protected void onSnapshotReady(MapSnapshot mapSnapshot0) {

        class com.mapbox.mapboxsdk.snapshotter.MapSnapshotter.1 implements Runnable {
            final MapSnapshot ino;
            final MapSnapshotter inp;

            com.mapbox.mapboxsdk.snapshotter.MapSnapshotter.1(MapSnapshot mapSnapshot0) {
                MapSnapshotter.this = mapSnapshotter0;
                this.ino = mapSnapshot0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    protected void onStyleImageMissing(String s) {
    }

    public Layer qs(String s) {
    }

    public Source qu(String s) {
        this.checkThread();
        return this.ijL ? this.nativeGetSource(s) : null;
    }

    protected void reset() {
        this.inl = null;
        this.inm = null;
    }

    public native void setCameraPosition(CameraPosition arg1) {
    }

    public native void setRegion(LatLngBounds arg1) {
    }

    public native void setSize(int arg1, int arg2) {
    }

    public native void setStyleJson(String arg1) {
    }

    public native void setStyleUrl(String arg1) {
    }
}

