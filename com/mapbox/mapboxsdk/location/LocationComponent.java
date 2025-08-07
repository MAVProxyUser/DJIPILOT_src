package com.mapbox.mapboxsdk.location;

import android.content.Context;
import android.location.Location;
import com.mapbox.mapboxsdk.R.style;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.location.engine.LocationEngine;
import com.mapbox.mapboxsdk.location.engine.LocationEngineCallback;
import com.mapbox.mapboxsdk.location.engine.LocationEngineRequest;
import com.mapbox.mapboxsdk.location.engine.LocationEngineResult;
import com.mapbox.mapboxsdk.maps.MapboxMap.CancelableCallback;
import com.mapbox.mapboxsdk.maps.MapboxMap.OnCameraIdleListener;
import com.mapbox.mapboxsdk.maps.MapboxMap.OnCameraMoveListener;
import com.mapbox.mapboxsdk.maps.MapboxMap.OnDeveloperAnimationListener;
import com.mapbox.mapboxsdk.maps.MapboxMap.OnMapClickListener;
import com.mapbox.mapboxsdk.maps.MapboxMap.OnMapLongClickListener;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Style;
import com.mapbox.mapboxsdk.maps.Transform;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class LocationComponent {
    class CameraTransitionListener implements OnLocationCameraTransitionListener {
        final LocationComponent icC;
        private final OnLocationCameraTransitionListener icD;

        private CameraTransitionListener(LocationComponent locationComponent0, OnLocationCameraTransitionListener onLocationCameraTransitionListener0) {
        }

        CameraTransitionListener(LocationComponent locationComponent0, OnLocationCameraTransitionListener onLocationCameraTransitionListener0, com.mapbox.mapboxsdk.location.LocationComponent.1 locationComponent$10) {
        }

        @Override  // com.mapbox.mapboxsdk.location.OnLocationCameraTransitionListener
        public void Ba(int v) {
        }

        @Override  // com.mapbox.mapboxsdk.location.OnLocationCameraTransitionListener
        public void Bb(int v) {
        }

        private void reset(int v) {
        }
    }

    static final class CurrentLocationEngineCallback implements LocationEngineCallback {
        private final WeakReference icE;

        CurrentLocationEngineCallback(LocationComponent locationComponent0) {
            this.icE = new WeakReference(locationComponent0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineResult locationEngineResult0) {
        }

        @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineCallback
        public void onFailure(Exception exception0) {
        }

        @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineCallback
        public void onSuccess(Object object0) {
        }
    }

    static class InternalLocationEngineProvider {
        LocationEngine Wwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
        }
    }

    static final class LastLocationEngineCallback implements LocationEngineCallback {
        private final WeakReference icE;

        LastLocationEngineCallback(LocationComponent locationComponent0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineResult locationEngineResult0) {
        }

        @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineCallback
        public void onFailure(Exception exception0) {
        }

        @Override  // com.mapbox.mapboxsdk.location.engine.LocationEngineCallback
        public void onSuccess(Object object0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LocationEngineResult)object0));
        }
    }

    private static final String TAG;
    private Style gYR;
    private final MapboxMap gZy;
    private final Transform ibD;
    private LocationComponentOptions ibF;
    private OnCameraMoveInvalidateListener ibG;
    private OnCameraMoveListener ibQ;
    private InternalLocationEngineProvider ibX;
    private LocationEngine ibY;
    private LocationEngineRequest ibZ;
    OnRenderModeChangedListener icA;
    private final OnDeveloperAnimationListener icB;
    private LocationEngineCallback ica;
    private LocationEngineCallback icb;
    private CompassEngine icc;
    private LocationLayerController icd;
    private LocationCameraController ice;
    private LocationAnimatorCoordinator icf;
    private Location icg;
    private CameraPosition ich;
    private boolean ici;
    private boolean icj;
    private boolean ick;
    private boolean icl;
    private boolean icm;
    private StaleStateManager icn;
    private final CopyOnWriteArrayList ico;
    private final CopyOnWriteArrayList icp;
    private final CopyOnWriteArrayList icq;
    private final CopyOnWriteArrayList icr;
    private final CopyOnWriteArrayList ics;
    private long ict;
    private OnCameraIdleListener icu;
    private OnMapClickListener icv;
    private OnMapLongClickListener icw;
    private OnLocationStaleListener icx;
    private CompassListener icy;
    OnCameraTrackingChangedListener icz;
    private boolean isEnabled;
    private long lastUpdateTime;

    LocationComponent() {
    }

    public LocationComponent(MapboxMap mapboxMap0, Transform transform0, List list0) {
    }

    LocationComponent(MapboxMap mapboxMap0, Transform transform0, List list0, LocationEngineCallback locationEngineCallback0, LocationEngineCallback locationEngineCallback1, LocationLayerController locationLayerController0, LocationCameraController locationCameraController0, LocationAnimatorCoordinator locationAnimatorCoordinator0, StaleStateManager staleStateManager0, CompassEngine compassEngine0, InternalLocationEngineProvider locationComponent$InternalLocationEngineProvider0, boolean z) {
    }

    public void AW(int v) {
    }

    public void AX(int v) {
    }

    public Location Illlllllllllllllllllll() {
    }

    public void Kk(double f) {
    }

    public void Kk(Context context0, int v) {
    }

    public void Kkk(double f) {
    }

    public void Wwwwwwwwwwwwwwwwwwww(Location location0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0) {
    }

    static CopyOnWriteArrayList Wwwwwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0) {
    }

    static CopyOnWriteArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0) {
    }

    static OnCameraMoveListener Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0) {
    }

    static CopyOnWriteArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
        int[] arr_v = locationComponentOptions0.cse();
        if(arr_v != null) {
            this.gZy.setPadding(arr_v[0], arr_v[1], arr_v[2], arr_v[3]);
        }
    }

    static CopyOnWriteArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
        this.crq();
        this.ibF = locationComponentOptions0;
        if(this.gZy.bVs() != null) {
            this.icd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationComponentOptions0);
            this.ice.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationComponentOptions0);
            this.icn.setEnabled(locationComponentOptions0.csc());
            this.icn.Zzzzzzzz(locationComponentOptions0.csd());
            this.icf.bd(locationComponentOptions0.csn());
            this.icf.ni(locationComponentOptions0.cso());
            this.icf.nj(locationComponentOptions0.csp());
            if(locationComponentOptions0.csq().booleanValue()) {
                this.cqZ();
            }
            else {
                this.crh();
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationComponentOptions0);
        }
    }

    static LocationLayerController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0) {
        return locationComponent0.icd;
    }

    static CopyOnWriteArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0) {
    }

    static LocationAnimatorCoordinator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassEngine compassEngine0) {
        if(this.icm) {
            this.icm = false;
            compassEngine0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.icy);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, long v, CancelableCallback mapboxMap$CancelableCallback0) {
        this.crq();
        if(!this.icl) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMap$CancelableCallback0, null);
            return;
        }
        if(this.avP() == 8) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMap$CancelableCallback0, "LocationComponent#tiltWhileTracking method can only be used when a camera mode other than CameraMode#NONE is engaged.");
            return;
        }
        if(this.ice.cqR()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMap$CancelableCallback0, "LocationComponent#tiltWhileTracking method call is ignored because the camera mode is transitioning");
            return;
        }
        this.icf.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, this.gZy.cuy(), v, mapboxMap$CancelableCallback0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraTrackingChangedListener onCameraTrackingChangedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLocationClickListener onLocationClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLocationLongClickListener onLocationLongClickListener0) {
        this.icq.remove(onLocationLongClickListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLocationStaleListener onLocationStaleListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRenderModeChangedListener onRenderModeChangedListener0) {
    }

    static MapboxMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Style style0, boolean z, LocationComponentOptions locationComponentOptions0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0, List list0, boolean z, boolean z1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0, float f) {
        locationComponent0.bf(f);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0, Location location0, boolean z) {
        locationComponent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(location0, z);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponent locationComponent0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CancelableCallback mapboxMap$CancelableCallback0, String s) {
    }

    private Location[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0, List list0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, long v) {
        this.crq();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, v, null);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, long v, CancelableCallback mapboxMap$CancelableCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1, Double double0, Double double1, Double double2, OnLocationCameraTransitionListener onLocationCameraTransitionListener0) {
        this.crq();
        this.ice.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, this.icg, v1, double0, double1, double2, new CameraTransitionListener(this, onLocationCameraTransitionListener0, null));
        this.nm(true);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, OnLocationCameraTransitionListener onLocationCameraTransitionListener0) {
    }

    @Deprecated
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Style style0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, style0, LocationComponentOptions.Illllllllllllllllllllllllllll(context0, style.mapbox_LocationComponent));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Style style0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Style style0, LocationComponentOptions locationComponentOptions0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Style style0, LocationEngine locationEngine0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Style style0, LocationEngine locationEngine0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Style style0, LocationEngine locationEngine0, LocationComponentOptions locationComponentOptions0) {
    }

    @Deprecated
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Style style0, LocationEngine locationEngine0, LocationEngineRequest locationEngineRequest0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, style0, locationEngine0, locationEngineRequest0, style.mapbox_LocationComponent);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Style style0, LocationEngine locationEngine0, LocationEngineRequest locationEngineRequest0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Style style0, LocationEngine locationEngine0, LocationEngineRequest locationEngineRequest0, LocationComponentOptions locationComponentOptions0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Style style0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Style style0, boolean z, LocationEngineRequest locationEngineRequest0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Style style0, boolean z, LocationEngineRequest locationEngineRequest0, LocationComponentOptions locationComponentOptions0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassEngine compassEngine0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponentActivationOptions locationComponentActivationOptions0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraTrackingChangedListener onCameraTrackingChangedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLocationClickListener onLocationClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLocationLongClickListener onLocationLongClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLocationStaleListener onLocationStaleListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRenderModeChangedListener onRenderModeChangedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngine locationEngine0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationEngineRequest locationEngineRequest0) {
    }

    public int avP() {
        this.crq();
        return this.ice.avP();
    }

    private void bG(Context context0) {
    }

    private void bf(float f) {
    }

    public boolean cqX() {
    }

    public LocationComponentOptions cqY() {
    }

    private void cqZ() {
        if((this.isEnabled) && (this.icl)) {
            this.icf.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ibF);
            this.icd.nh(true);
        }
    }

    public void cra() {
    }

    public void crb() {
    }

    public LocationEngineRequest crc() {
    }

    public LocationEngine crd() {
    }

    public CompassEngine cre() {
    }

    public void crf() {
    }

    public void crg() {
    }

    private void crh() {
    }

    private void cri() {
    }

    private void crj() {
    }

    private void crk() {
    }

    private void crl() {
    }

    private void crm() {
    }

    private void crn() {
    }

    private void cro() {
    }

    private void crp() {
    }

    private void crq() {
    }

    public boolean crr() {
    }

    public int getRenderMode() {
    }

    public void nl(boolean z) {
    }

    private void nm(boolean z) {
    }

    private void nn(boolean z) {
    }

    public void onDestroy() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public void setRenderMode(int v) {
    }

    class com.mapbox.mapboxsdk.location.LocationComponent.10 implements OnDeveloperAnimationListener {
        final LocationComponent icC;

        com.mapbox.mapboxsdk.location.LocationComponent.10(LocationComponent locationComponent0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnDeveloperAnimationListener
        public void crs() {
        }
    }


    class com.mapbox.mapboxsdk.location.LocationComponent.1 implements OnCameraMoveListener {
        final LocationComponent icC;

        com.mapbox.mapboxsdk.location.LocationComponent.1(LocationComponent locationComponent0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnCameraMoveListener
        public void bVy() {
        }
    }


    class com.mapbox.mapboxsdk.location.LocationComponent.2 implements OnCameraIdleListener {
        final LocationComponent icC;

        com.mapbox.mapboxsdk.location.LocationComponent.2(LocationComponent locationComponent0) {
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnCameraIdleListener
        public void crt() {
        }
    }


    class com.mapbox.mapboxsdk.location.LocationComponent.3 implements OnMapClickListener {
        final LocationComponent icC;

        com.mapbox.mapboxsdk.location.LocationComponent.3() {
            LocationComponent.this = locationComponent0;
            super();
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnMapClickListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
        }
    }


    class com.mapbox.mapboxsdk.location.LocationComponent.4 implements OnMapLongClickListener {
        final LocationComponent icC;

        com.mapbox.mapboxsdk.location.LocationComponent.4() {
            LocationComponent.this = locationComponent0;
            super();
        }

        @Override  // com.mapbox.mapboxsdk.maps.MapboxMap$OnMapLongClickListener
        public boolean Wwwwwwwwwwwwww(LatLng latLng0) {
        }
    }


    class com.mapbox.mapboxsdk.location.LocationComponent.5 implements OnLocationStaleListener {
        final LocationComponent icC;

        com.mapbox.mapboxsdk.location.LocationComponent.5() {
            LocationComponent.this = locationComponent0;
            super();
        }

        @Override  // com.mapbox.mapboxsdk.location.OnLocationStaleListener
        public void no(boolean z) {
            LocationComponent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponent.this).nw(z);
            for(Object object0: LocationComponent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponent.this)) {
                ((OnLocationStaleListener)object0).no(z);
            }
        }
    }


    class com.mapbox.mapboxsdk.location.LocationComponent.6 implements OnCameraMoveInvalidateListener {
        final LocationComponent icC;

        com.mapbox.mapboxsdk.location.LocationComponent.6(LocationComponent locationComponent0) {
        }

        @Override  // com.mapbox.mapboxsdk.location.OnCameraMoveInvalidateListener
        public void cru() {
            LocationComponent.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.icC).bVy();
        }
    }


    class com.mapbox.mapboxsdk.location.LocationComponent.7 implements CompassListener {
        final LocationComponent icC;

        com.mapbox.mapboxsdk.location.LocationComponent.7() {
            LocationComponent.this = locationComponent0;
            super();
        }

        @Override  // com.mapbox.mapboxsdk.location.CompassListener
        public void AU(int v) {
        }

        @Override  // com.mapbox.mapboxsdk.location.CompassListener
        public void bc(float f) {
        }
    }


    class com.mapbox.mapboxsdk.location.LocationComponent.8 implements OnCameraTrackingChangedListener {
        final LocationComponent icC;

        com.mapbox.mapboxsdk.location.LocationComponent.8(LocationComponent locationComponent0) {
        }

        @Override  // com.mapbox.mapboxsdk.location.OnCameraTrackingChangedListener
        public void AY(int v) {
        }

        @Override  // com.mapbox.mapboxsdk.location.OnCameraTrackingChangedListener
        public void crv() {
        }
    }


    class com.mapbox.mapboxsdk.location.LocationComponent.9 implements OnRenderModeChangedListener {
        final LocationComponent icC;

        com.mapbox.mapboxsdk.location.LocationComponent.9(LocationComponent locationComponent0) {
        }

        @Override  // com.mapbox.mapboxsdk.location.OnRenderModeChangedListener
        public void AZ(int v) {
        }
    }

}

