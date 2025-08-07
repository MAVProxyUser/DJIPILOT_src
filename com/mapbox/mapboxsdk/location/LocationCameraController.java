package com.mapbox.mapboxsdk.location;

import android.content.Context;
import android.location.Location;
import android.view.MotionEvent;
import com.mapbox.android.gestures.AndroidGesturesManager;
import com.mapbox.android.gestures.MoveGestureDetector;
import com.mapbox.android.gestures.RotateGestureDetector;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.MapboxMap.CancelableCallback;
import com.mapbox.mapboxsdk.maps.MapboxMap.OnCameraMoveListener;
import com.mapbox.mapboxsdk.maps.MapboxMap.OnFlingListener;
import com.mapbox.mapboxsdk.maps.MapboxMap.OnMoveListener;
import com.mapbox.mapboxsdk.maps.MapboxMap.OnRotateListener;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Transform;
import java.util.Set;

final class LocationCameraController {
    class LocationGesturesManager extends AndroidGesturesManager {
        final LocationCameraController ibV;

        LocationGesturesManager(LocationCameraController locationCameraController0, Context context0) {
        }

        @Override  // com.mapbox.android.gestures.AndroidGesturesManager
        public boolean onTouchEvent(MotionEvent motionEvent0) {
        }
    }

    private final MapboxMap gZy;
    private final MoveGestureDetector hWw;
    private int ibC;
    private final Transform ibD;
    private final OnCameraTrackingChangedListener ibE;
    private LocationComponentOptions ibF;
    private final OnCameraMoveInvalidateListener ibG;
    private final AndroidGesturesManager ibH;
    private final AndroidGesturesManager ibI;
    private boolean ibJ;
    private LatLng ibK;
    private final AnimationsValueChangeListener ibL;
    private final AnimationsValueChangeListener ibM;
    private final AnimationsValueChangeListener ibN;
    private final AnimationsValueChangeListener ibO;
    private final AnimationsValueChangeListener ibP;
    private OnCameraMoveListener ibQ;
    OnMoveListener ibR;
    private OnRotateListener ibS;
    private OnFlingListener ibT;
    private boolean isEnabled;

    LocationCameraController(Context context0, MapboxMap mapboxMap0, Transform transform0, OnCameraTrackingChangedListener onCameraTrackingChangedListener0, LocationComponentOptions locationComponentOptions0, OnCameraMoveInvalidateListener onCameraMoveInvalidateListener0) {
        this.ibL = new AnimationsValueChangeListener() {
            final LocationCameraController ibV;

            {
                LocationCameraController.this = locationCameraController0;
                super();
            }

            public void Wwwwwwwwwwwwwww(LatLng latLng0) {
            }

            @Override  // com.mapbox.mapboxsdk.location.MapboxAnimator$AnimationsValueChangeListener
            public void el(Object object0) {
            }
        };
        this.ibM = new AnimationsValueChangeListener() {
            final LocationCameraController ibV;

            public void QQOOOOO(Float float0) {
            }

            @Override  // com.mapbox.mapboxsdk.location.MapboxAnimator$AnimationsValueChangeListener
            public void el(Object object0) {
            }
        };
        this.ibN = new AnimationsValueChangeListener() {
            final LocationCameraController ibV;

            public void QQOOOOO(Float float0) {
            }

            @Override  // com.mapbox.mapboxsdk.location.MapboxAnimator$AnimationsValueChangeListener
            public void el(Object object0) {
            }
        };
        this.ibO = new AnimationsValueChangeListener() {
            final LocationCameraController ibV;

            public void QQOOOOO(Float float0) {
            }

            @Override  // com.mapbox.mapboxsdk.location.MapboxAnimator$AnimationsValueChangeListener
            public void el(Object object0) {
            }
        };
        this.ibP = new AnimationsValueChangeListener() {
            final LocationCameraController ibV;

            public void QQOOOOO(Float float0) {
            }

            @Override  // com.mapbox.mapboxsdk.location.MapboxAnimator$AnimationsValueChangeListener
            public void el(Object object0) {
            }
        };
        this.ibQ = new OnCameraMoveListener() {
            final LocationCameraController ibV;

            {
                LocationCameraController.this = locationCameraController0;
                super();
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnCameraMoveListener
            public void bVy() {
                if((LocationCameraController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController.this)) && LocationCameraController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController.this) != null && (LocationCameraController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController.this).csh())) {
                    LocationCameraController.this.gZy.cuw().Wwwwwwwwwwwwwwww(LocationCameraController.this.gZy.bUS().Wwwwwwwwwww(LocationCameraController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController.this)));
                }
            }
        };
        this.ibR = new OnMoveListener() {
            final LocationCameraController ibV;
            private boolean ibW;

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnMoveListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnMoveListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
                if(this.ibW) {
                    moveGestureDetector0.interrupt();
                    return;
                }
                if((LocationCameraController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ibV)) || (LocationCameraController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ibV))) {
                    this.ibV.AX(8);
                    moveGestureDetector0.interrupt();
                }
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnMoveListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
            }
        };
        this.ibS = new OnRotateListener() {
            final LocationCameraController ibV;

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnRotateListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0) {
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnRotateListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0) {
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnRotateListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0) {
            }
        };
        this.ibT = new OnFlingListener() {
            final LocationCameraController ibV;

            {
                LocationCameraController.this = locationCameraController0;
                super();
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnFlingListener
            public void onFling() {
            }
        };
        this.gZy = mapboxMap0;
        this.ibD = transform0;
        this.ibH = mapboxMap0.ctV();
        this.ibI = new LocationGesturesManager(this, context0);
        this.hWw = this.ibI.cnY();
        mapboxMap0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ibS);
        mapboxMap0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ibT);
        mapboxMap0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ibR);
        mapboxMap0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ibQ);
        this.ibE = onCameraTrackingChangedListener0;
        this.ibG = onCameraMoveInvalidateListener0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationComponentOptions0);
    }

    LocationCameraController(MapboxMap mapboxMap0, Transform transform0, MoveGestureDetector moveGestureDetector0, OnCameraTrackingChangedListener onCameraTrackingChangedListener0, OnCameraMoveInvalidateListener onCameraMoveInvalidateListener0, AndroidGesturesManager androidGesturesManager0, AndroidGesturesManager androidGesturesManager1) {
        this.ibL = new AnimationsValueChangeListener() {
            final LocationCameraController ibV;

            {
                LocationCameraController.this = locationCameraController0;
                super();
            }

            public void Wwwwwwwwwwwwwww(LatLng latLng0) {
            }

            @Override  // com.mapbox.mapboxsdk.location.MapboxAnimator$AnimationsValueChangeListener
            public void el(Object object0) {
            }
        };
        this.ibM = new AnimationsValueChangeListener() {
            final LocationCameraController ibV;

            public void QQOOOOO(Float float0) {
            }

            @Override  // com.mapbox.mapboxsdk.location.MapboxAnimator$AnimationsValueChangeListener
            public void el(Object object0) {
            }
        };
        this.ibN = new AnimationsValueChangeListener() {
            final LocationCameraController ibV;

            public void QQOOOOO(Float float0) {
            }

            @Override  // com.mapbox.mapboxsdk.location.MapboxAnimator$AnimationsValueChangeListener
            public void el(Object object0) {
            }
        };
        this.ibO = new AnimationsValueChangeListener() {
            final LocationCameraController ibV;

            public void QQOOOOO(Float float0) {
            }

            @Override  // com.mapbox.mapboxsdk.location.MapboxAnimator$AnimationsValueChangeListener
            public void el(Object object0) {
            }
        };
        this.ibP = new AnimationsValueChangeListener() {
            final LocationCameraController ibV;

            public void QQOOOOO(Float float0) {
            }

            @Override  // com.mapbox.mapboxsdk.location.MapboxAnimator$AnimationsValueChangeListener
            public void el(Object object0) {
            }
        };
        this.ibQ = new OnCameraMoveListener() {
            final LocationCameraController ibV;

            {
                LocationCameraController.this = locationCameraController0;
                super();
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnCameraMoveListener
            public void bVy() {
                if((LocationCameraController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController.this)) && LocationCameraController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController.this) != null && (LocationCameraController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController.this).csh())) {
                    LocationCameraController.this.gZy.cuw().Wwwwwwwwwwwwwwww(LocationCameraController.this.gZy.bUS().Wwwwwwwwwww(LocationCameraController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController.this)));
                }
            }
        };
        this.ibR = new OnMoveListener() {
            final LocationCameraController ibV;
            private boolean ibW;

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnMoveListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnMoveListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
                if(this.ibW) {
                    moveGestureDetector0.interrupt();
                    return;
                }
                if((LocationCameraController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ibV)) || (LocationCameraController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ibV))) {
                    this.ibV.AX(8);
                    moveGestureDetector0.interrupt();
                }
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnMoveListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
            }
        };
        this.ibS = new OnRotateListener() {
            final LocationCameraController ibV;

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnRotateListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0) {
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnRotateListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0) {
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnRotateListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0) {
            }
        };
        this.ibT = new OnFlingListener() {
            final LocationCameraController ibV;

            {
                LocationCameraController.this = locationCameraController0;
                super();
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnFlingListener
            public void onFling() {
            }
        };
        this.gZy = mapboxMap0;
        mapboxMap0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ibQ);
        this.ibD = transform0;
        this.hWw = moveGestureDetector0;
        this.ibE = onCameraTrackingChangedListener0;
        this.ibG = onCameraMoveInvalidateListener0;
        this.ibI = androidGesturesManager1;
        this.ibH = androidGesturesManager0;
    }

    void AX(int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController locationCameraController0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController locationCameraController0) {
        return locationCameraController0.cqV();
    }

    static LocationComponentOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController locationCameraController0) {
    }

    static LatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController locationCameraController0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
        this.ibF = locationComponentOptions0;
        if(locationComponentOptions0.csh()) {
            AndroidGesturesManager androidGesturesManager0 = this.gZy.ctV();
            AndroidGesturesManager androidGesturesManager1 = this.ibI;
            if(androidGesturesManager0 != androidGesturesManager1) {
                this.gZy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidGesturesManager1, true, true);
            }
            this.cqS();
            return;
        }
        AndroidGesturesManager androidGesturesManager2 = this.gZy.ctV();
        AndroidGesturesManager androidGesturesManager3 = this.ibH;
        if(androidGesturesManager2 != androidGesturesManager3) {
            this.gZy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidGesturesManager3, true, true);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController locationCameraController0, float f) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController locationCameraController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController locationCameraController0, float f) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController locationCameraController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController locationCameraController0, float f) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController locationCameraController0, LatLng latLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Location location0, long v, Double double0, Double double1, Double double2, OnLocationCameraTransitionListener onLocationCameraTransitionListener0) {

        class com.mapbox.mapboxsdk.location.LocationCameraController.1 implements CancelableCallback {
            final OnLocationCameraTransitionListener ibU;
            final LocationCameraController ibV;

            com.mapbox.mapboxsdk.location.LocationCameraController.1(LocationCameraController locationCameraController0, OnLocationCameraTransitionListener onLocationCameraTransitionListener0) {
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$CancelableCallback
            public void onCancel() {
            }

            @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$CancelableCallback
            public void onFinish() {
            }
        }

    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCameraController locationCameraController0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Location location0, long v1, Double double0, Double double1, Double double2, OnLocationCameraTransitionListener onLocationCameraTransitionListener0) {
    }

    int avP() {
    }

    private void be(float f) {
    }

    Set cqQ() {
    }

    boolean cqR() {
    }

    private void cqS() {
    }

    boolean cqT() {
    }

    private boolean cqU() {
    }

    private boolean cqV() {
        switch(this.ibC) {
            case 16: 
            case 22: 
            case 0x20: 
            case 34: 
            case 36: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    private boolean cqW() {
    }

    private void nk(boolean z) {
    }

    private void setBearing(float f) {
    }

    void setEnabled(boolean z) {
    }

    private void setZoom(float f) {
    }
}

