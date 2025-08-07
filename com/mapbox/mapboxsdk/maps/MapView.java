package com.mapbox.mapboxsdk.maps;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.mapbox.android.gestures.AndroidGesturesManager;
import com.mapbox.mapboxsdk.exceptions.MapboxConfigurationException;
import com.mapbox.mapboxsdk.maps.renderer.MapRenderer;
import com.mapbox.mapboxsdk.maps.renderer.glsurfaceview.GLSurfaceViewMapRenderer;
import com.mapbox.mapboxsdk.maps.renderer.glsurfaceview.MapboxGLSurfaceView;
import com.mapbox.mapboxsdk.maps.renderer.textureview.TextureViewMapRenderer;
import com.mapbox.mapboxsdk.maps.widgets.CompassView;
import com.mapbox.mapboxsdk.utils.BitmapUtils;
import java.util.List;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class MapView extends FrameLayout implements ViewCallback {
    static class AttributionClickListener implements View.OnClickListener {
        private UiSettings ihw;
        private final AttributionDialogManager iiy;

        private AttributionClickListener(Context context0, MapboxMap mapboxMap0) {
        }

        AttributionClickListener(Context context0, MapboxMap mapboxMap0, com.mapbox.mapboxsdk.maps.MapView.1 mapView$10) {
        }

        private AttributionDialogManager cug() {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }

        public void onStop() {
        }
    }

    class FocalPointInvalidator implements FocalPointChangeListener {
        final MapView iiw;
        private final List iiz;

        private FocalPointInvalidator(MapView mapView0) {
        }

        FocalPointInvalidator(com.mapbox.mapboxsdk.maps.MapView.1 mapView$10) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.FocalPointChangeListener
        public void Wwwwwwwwwwwwwwwww(PointF pointF0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocalPointChangeListener focalPointChangeListener0) {
        }
    }

    class GesturesManagerInteractionListener implements OnGesturesManagerInteractionListener {
        final MapView iiw;

        private GesturesManagerInteractionListener(MapView mapView0) {
        }

        GesturesManagerInteractionListener(MapView mapView0, com.mapbox.mapboxsdk.maps.MapView.1 mapView$10) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnFlingListener mapboxMap$OnFlingListener0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapClickListener mapboxMap$OnMapClickListener0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapLongClickListener mapboxMap$OnMapLongClickListener0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMoveListener mapboxMap$OnMoveListener0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRotateListener mapboxMap$OnRotateListener0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnScaleListener mapboxMap$OnScaleListener0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnShoveListener mapboxMap$OnShoveListener0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnFlingListener mapboxMap$OnFlingListener0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapClickListener mapboxMap$OnMapClickListener0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapLongClickListener mapboxMap$OnMapLongClickListener0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMoveListener mapboxMap$OnMoveListener0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRotateListener mapboxMap$OnRotateListener0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnScaleListener mapboxMap$OnScaleListener0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnShoveListener mapboxMap$OnShoveListener0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidGesturesManager androidGesturesManager0, boolean z, boolean z1) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public AndroidGesturesManager ctV() {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnGesturesManagerInteractionListener
        public void cuh() {
        }
    }

    class InitialRenderCallback implements OnDidFinishRenderingFrameListener {
        private int iiA;
        final MapView iiw;

        InitialRenderCallback() {
            mapView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InitialRenderCallback mapView$InitialRenderCallback0) {
        }

        private void onDestroy() {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapView$OnDidFinishRenderingFrameListener
        public void onDidFinishRenderingFrame(boolean z) {
        }
    }

    class MapCallback implements OnCameraDidChangeListener, OnCameraIsChangingListener, OnDidFailLoadingMapListener, OnDidFinishLoadingMapListener, OnDidFinishLoadingStyleListener, OnDidFinishRenderingFrameListener {
        private final List iiB;
        final MapView iiw;

        MapCallback(MapView mapView0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapReadyCallback onMapReadyCallback0) {
        }

        private void axM() {
        }

        void cui() {
            MapView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iiw).cuk();
            this.axM();
            MapView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iiw).cul();
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapView$OnCameraDidChangeListener
        public void onCameraDidChange(boolean z) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapView$OnCameraIsChangingListener
        public void onCameraIsChanging() {
        }

        void onDestroy() {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapView$OnDidFailLoadingMapListener
        public void onDidFailLoadingMap(String s) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapView$OnDidFinishLoadingMapListener
        public void onDidFinishLoadingMap() {
            if(MapView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iiw) != null) {
                MapView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iiw).cun();
            }
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapView$OnDidFinishLoadingStyleListener
        public void onDidFinishLoadingStyle() {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapView$OnDidFinishRenderingFrameListener
        public void onDidFinishRenderingFrame(boolean z) {
        }
    }

    public interface OnCameraDidChangeListener {
        void onCameraDidChange(boolean arg1);
    }

    public interface OnCameraIsChangingListener {
        void onCameraIsChanging();
    }

    public interface OnCameraWillChangeListener {
        void onCameraWillChange(boolean arg1);
    }

    public interface OnCanRemoveUnusedStyleImageListener {
        boolean onCanRemoveUnusedStyleImage(String arg1);
    }

    public interface OnDidBecomeIdleListener {
        void onDidBecomeIdle();
    }

    public interface OnDidFailLoadingMapListener {
        void onDidFailLoadingMap(String arg1);
    }

    public interface OnDidFinishLoadingMapListener {
        void onDidFinishLoadingMap();
    }

    public interface OnDidFinishLoadingStyleListener {
        void onDidFinishLoadingStyle();
    }

    public interface OnDidFinishRenderingFrameListener {
        void onDidFinishRenderingFrame(boolean arg1);
    }

    public interface OnDidFinishRenderingMapListener {
        void onDidFinishRenderingMap(boolean arg1);
    }

    public interface OnSourceChangedListener {
        void qm(String arg1);
    }

    public interface OnStyleImageMissingListener {
        void onStyleImageMissing(String arg1);
    }

    public interface OnWillStartLoadingMapListener {
        void onWillStartLoadingMap();
    }

    public interface OnWillStartRenderingFrameListener {
        void onWillStartRenderingFrame();
    }

    public interface OnWillStartRenderingMapListener {
        void onWillStartRenderingMap();
    }

    private boolean byY;
    private MapboxMap gZy;
    private PointF hXn;
    private boolean hkp;
    private MapGestureDetector iif;
    private final MapChangeReceiver iii;
    private final MapCallback iij;
    private final InitialRenderCallback iik;
    private NativeMap iil;
    private View iim;
    private AttributionClickListener iin;
    MapboxMapOptions iio;
    private MapRenderer iip;
    private CompassView iiq;
    private final FocalPointInvalidator iir;
    private final GesturesManagerInteractionListener iis;
    private final CameraChangeDispatcher iit;
    private MapKeyListener iiu;
    private Bundle iiv;

    public MapView(Context context0) {
    }

    public MapView(Context context0, AttributeSet attributeSet0) {
    }

    public MapView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MapView(Context context0, MapboxMapOptions mapboxMapOptions0) {
    }

    static MapGestureDetector Wwwwwwwwwwwwwwwwwwwwwwwww(MapView mapView0) {
        return mapView0.iif;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(MapView mapView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(MapView mapView0) {
    }

    private View.OnClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraChangeDispatcher cameraChangeDispatcher0) {

        class com.mapbox.mapboxsdk.maps.MapView.3 implements View.OnClickListener {
            final MapView iiw;
            final CameraChangeDispatcher iix;

            com.mapbox.mapboxsdk.maps.MapView.3(CameraChangeDispatcher cameraChangeDispatcher0) {
                MapView.this = mapView0;
                this.iix = cameraChangeDispatcher0;
                super();
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MapView mapView0) {
    }

    static PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapView mapView0) {
    }

    private OnCompassAnimationListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraChangeDispatcher cameraChangeDispatcher0) {

        class com.mapbox.mapboxsdk.maps.MapView.2 implements OnCompassAnimationListener {
            final MapView iiw;
            final CameraChangeDispatcher iix;

            com.mapbox.mapboxsdk.maps.MapView.2(CameraChangeDispatcher cameraChangeDispatcher0) {
                MapView.this = mapView0;
                this.iix = cameraChangeDispatcher0;
                super();
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnCompassAnimationListener
            public void cue() {
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnCompassAnimationListener
            public void cuf() {
                if(MapView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapView.this) != null) {
                    MapView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapView.this).oo(false);
                }
                this.iix.crt();
            }
        }

    }

    static MapboxMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapView mapView0) {
        return mapView0.gZy;
    }

    static CompassView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapView mapView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapOptions mapboxMapOptions0) {
        String s = mapboxMapOptions0.cvh();
        if(mapboxMapOptions0.cve()) {
            TextureView textureView0 = new TextureView(this.getContext());
            this.iip = new TextureViewMapRenderer(this.getContext(), textureView0, s, mapboxMapOptions0.cvf()) {
                final MapView iiw;

                @Override  // com.mapbox.mapboxsdk.maps.renderer.textureview.TextureViewMapRenderer
                public void onSurfaceCreated(GL10 gL100, EGLConfig eGLConfig0) {
                }
            };
            this.addView(textureView0, 0);
            this.iim = textureView0;
        }
        else {
            MapboxGLSurfaceView mapboxGLSurfaceView0 = new MapboxGLSurfaceView(this.getContext());
            mapboxGLSurfaceView0.setZOrderMediaOverlay(this.iio.cuI());
            this.iip = new GLSurfaceViewMapRenderer(this.getContext(), mapboxGLSurfaceView0, s) {
                final MapView iiw;

                @Override  // com.mapbox.mapboxsdk.maps.renderer.glsurfaceview.GLSurfaceViewMapRenderer
                public void onSurfaceCreated(GL10 gL100, EGLConfig eGLConfig0) {
                }
            };
            this.addView(mapboxGLSurfaceView0, 0);
            this.iim = mapboxGLSurfaceView0;
        }
        boolean z = this.iio.cuH();
        this.iil = new NativeMapView(this.getContext(), this.getPixelRatio(), z, this, this.iii, this.iip);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraDidChangeListener mapView$OnCameraDidChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraIsChangingListener mapView$OnCameraIsChangingListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraWillChangeListener mapView$OnCameraWillChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCanRemoveUnusedStyleImageListener mapView$OnCanRemoveUnusedStyleImageListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDidBecomeIdleListener mapView$OnDidBecomeIdleListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDidFailLoadingMapListener mapView$OnDidFailLoadingMapListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDidFinishLoadingMapListener mapView$OnDidFinishLoadingMapListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDidFinishLoadingStyleListener mapView$OnDidFinishLoadingStyleListener0) {
        this.iii.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapView$OnDidFinishLoadingStyleListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDidFinishRenderingFrameListener mapView$OnDidFinishRenderingFrameListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDidFinishRenderingMapListener mapView$OnDidFinishRenderingMapListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSourceChangedListener mapView$OnSourceChangedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnStyleImageMissingListener mapView$OnStyleImageMissingListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnWillStartLoadingMapListener mapView$OnWillStartLoadingMapListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnWillStartRenderingFrameListener mapView$OnWillStartRenderingFrameListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnWillStartRenderingMapListener mapView$OnWillStartRenderingMapListener0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, MapboxMapOptions mapboxMapOptions0) {
        if(this.isInEditMode()) {
            return;
        }
        throw new MapboxConfigurationException();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraDidChangeListener mapView$OnCameraDidChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraIsChangingListener mapView$OnCameraIsChangingListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraWillChangeListener mapView$OnCameraWillChangeListener0) {
        this.iii.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapView$OnCameraWillChangeListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCanRemoveUnusedStyleImageListener mapView$OnCanRemoveUnusedStyleImageListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDidBecomeIdleListener mapView$OnDidBecomeIdleListener0) {
        this.iii.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapView$OnDidBecomeIdleListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDidFailLoadingMapListener mapView$OnDidFailLoadingMapListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDidFinishLoadingMapListener mapView$OnDidFinishLoadingMapListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDidFinishLoadingStyleListener mapView$OnDidFinishLoadingStyleListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDidFinishRenderingFrameListener mapView$OnDidFinishRenderingFrameListener0) {
        this.iii.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapView$OnDidFinishRenderingFrameListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDidFinishRenderingMapListener mapView$OnDidFinishRenderingMapListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSourceChangedListener mapView$OnSourceChangedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnStyleImageMissingListener mapView$OnStyleImageMissingListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnWillStartLoadingMapListener mapView$OnWillStartLoadingMapListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnWillStartRenderingFrameListener mapView$OnWillStartRenderingFrameListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnWillStartRenderingMapListener mapView$OnWillStartRenderingMapListener0) {
        this.iii.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapView$OnWillStartRenderingMapListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapReadyCallback onMapReadyCallback0) {
    }

    private void ctW() {
    }

    protected CompassView ctX() {
    }

    protected ImageView ctY() {
    }

    protected ImageView ctZ() {
    }

    private FocalPointChangeListener cua() {

        class com.mapbox.mapboxsdk.maps.MapView.1 implements FocalPointChangeListener {
            final MapView iiw;

            com.mapbox.mapboxsdk.maps.MapView.1(MapView mapView0) {
            }

            @Override  // com.mapbox.mapboxsdk.maps.FocalPointChangeListener
            public void Wwwwwwwwwwwwwwwww(PointF pointF0) {
                this.iiw.hXn = pointF0;
            }
        }

    }

    private void cub() {

        class com.mapbox.mapboxsdk.maps.MapView.6 implements Runnable {
            final MapView iiw;

            com.mapbox.mapboxsdk.maps.MapView.6(MapView mapView0) {
            }

            @Override
            public void run() {
                if(!MapView.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.iiw) && MapView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iiw) == null) {
                    MapView.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.iiw);
                    MapView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iiw).onStart();
                }
            }
        }

    }

    private boolean cuc() {
        return this.iif != null;
    }

    private boolean cud() {
        return this.iiu != null;
    }

    MapboxMap getMapboxMap() {
    }

    public float getPixelRatio() {
    }

    public View getRenderView() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.NativeMapView$ViewCallback
    public Bitmap getViewContent() {
        return BitmapUtils.bS(this);
    }

    public boolean isDestroyed() {
    }

    public void onCreate(Bundle bundle0) {
    }

    public void onDestroy() {
        this.hkp = true;
        this.iii.clear();
        this.iij.onDestroy();
        InitialRenderCallback.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iik);
        CompassView compassView0 = this.iiq;
        if(compassView0 != null) {
            compassView0.cwM();
        }
        MapboxMap mapboxMap0 = this.gZy;
        if(mapboxMap0 != null) {
            mapboxMap0.onDestroy();
        }
        NativeMap nativeMap0 = this.iil;
        if(nativeMap0 != null) {
            nativeMap0.destroy();
            this.iil = null;
        }
        MapRenderer mapRenderer0 = this.iip;
        if(mapRenderer0 != null) {
            mapRenderer0.onDestroy();
        }
    }

    @Override  // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
    }

    @Override  // android.view.View
    public boolean onKeyLongPress(int v, KeyEvent keyEvent0) {
    }

    @Override  // android.view.View
    public boolean onKeyUp(int v, KeyEvent keyEvent0) {
    }

    public void onLowMemory() {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void onSaveInstanceState(Bundle bundle0) {
        if(this.gZy != null) {
            bundle0.putBoolean("mapbox_savedState", true);
            this.gZy.onSaveInstanceState(bundle0);
        }
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        return !this.cuc() ? super.onTouchEvent(motionEvent0) : (this.iif.onTouchEvent(motionEvent0)) || (super.onTouchEvent(motionEvent0));
    }

    @Override  // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent0) {
    }

    public void queueEvent(Runnable runnable0) {
    }

    public static void setMapStrictModeEnabled(boolean z) {
    }

    void setMapboxMap(MapboxMap mapboxMap0) {
    }

    public void setMaximumFps(int v) {
    }
}

