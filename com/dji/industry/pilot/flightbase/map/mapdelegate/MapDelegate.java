package com.dji.industry.pilot.flightbase.map.mapdelegate;

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.model.Location3D;
import com.dji.mapkit.core.models.annotations.DJICircleOptions;
import com.dji.mapkit.core.models.annotations.DJIPolygonOptions;
import java.util.List;

public abstract class MapDelegate {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MapDelegateProvider extends Enum {
        public static final enum MapDelegateProvider GAODE;
        public static final enum MapDelegateProvider GOOGLE;
        public static final enum MapDelegateProvider MPABOX;
        private static final MapDelegateProvider[] dKE;

        static {
            MapDelegateProvider.GAODE = new MapDelegateProvider("GAODE", 0);
            MapDelegateProvider.GOOGLE = new MapDelegateProvider("GOOGLE", 1);
            MapDelegateProvider.MPABOX = new MapDelegateProvider("MPABOX", 2);
            MapDelegateProvider.dKE = new MapDelegateProvider[]{MapDelegateProvider.GAODE, MapDelegateProvider.GOOGLE, MapDelegateProvider.MPABOX};
        }

        private MapDelegateProvider(String s, int v) {
        }

        public static MapDelegateProvider valueOf(String s) {
        }

        public static MapDelegateProvider[] values() {
        }
    }

    public interface OnAdsbMarkerClickListenr {
        void gZ(String arg1);
    }

    public interface OnCameraChangeListener {
        void axy();

        void onChanged();
    }

    public interface OnMapMarkerClickListener {
        boolean azz();
    }

    public interface OnMapReadyListener {
        void axM();
    }

    public interface OnMyLocationChangedListener {
        void onMyLocationChange(Location arg1);
    }

    public interface OnSingleTapListener {
        void onSingleTap();
    }

    public static final int MAP_TYPE_BUS;
    public static final int MAP_TYPE_NAVI;
    public static final int MAP_TYPE_NIGHT;
    public static final int MAP_TYPE_NORMAL;
    public static final int MAP_TYPE_SATELLITE;
    public static final int dJx;
    protected OnSingleTapListener dKA;
    protected OnMyLocationChangedListener dKB;
    protected OnCameraChangeListener dKC;
    protected OnMapMarkerClickListener dKD;

    public abstract void Uu(List arg1);

    public abstract void Uuu(List arg1);

    public abstract void Uuuu(List arg1);

    public abstract void Uuuuu(List arg1);

    public abstract void Uuuuuuu(float arg1);

    public abstract void Uuuuuuuu(float arg1);

    public abstract void Wwwwwwwww(ViewGroup arg1);

    public abstract void Wwwwwwwwwww(Bundle arg1);

    public abstract void Wwwwwwwwwwwwwwww(double arg1, double arg2);

    public abstract void Wwwwwwwwwwwwwwwwwww(Location2D arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwww(Location2D arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwww(Location2D arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwww(Location2D arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwww(Location2D arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Location arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float arg1, float arg2, boolean arg3);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup arg1, double arg2, double arg3, float arg4, float arg5);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D arg1, float arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location3D arg1, float arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnAdsbMarkerClickListenr arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraChangeListener arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapMarkerClickListener arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapReadyListener arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMyLocationChangedListener arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSingleTapListener arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICircleOptions arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPolygonOptions arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, Location2D arg2, float arg3, int arg4);

    public abstract MapDelegateProvider azg();

    public abstract View azh();

    public abstract void azi();

    public abstract void azj();

    public abstract void azm();

    public abstract void azn();

    public abstract void azo();

    public abstract float azp();

    public abstract double azq();

    public abstract double azr();

    public abstract float azs();

    public abstract void azt();

    public abstract void azu();

    public OnSingleTapListener azw() {
    }

    public OnMyLocationChangedListener azx() {
        return this.dKB;
    }

    public OnCameraChangeListener azy() {
    }

    public abstract void dT(boolean arg1);

    public abstract void dU(boolean arg1);

    public abstract void dV(boolean arg1);

    public abstract void dW(boolean arg1);

    public abstract void gX(String arg1);

    public abstract void gY(String arg1);

    public abstract boolean isRotateGesturesEnabled();

    public abstract void nu(int arg1);

    public abstract void onActivityResult(int arg1, int arg2, Intent arg3);

    public abstract void onAttachedToWindow();

    public abstract void onDetachedFromWindow();

    public abstract void onLowMemory();

    public abstract void onPause();

    public abstract void onResumed();

    public abstract void onSaveInstanceState(Bundle arg1);

    public abstract void onStart();

    public abstract void onStop();

    public abstract void setMapType(int arg1);

    public abstract void setRotateGesturesEnabled(boolean arg1);
}

