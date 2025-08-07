package com.dji.industry.pilot.flightbase.map.mapdelegate;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.model.Location3D;
import com.dji.industry.pilot.flightbase.flyzone.FlyZoneController;
import com.dji.industry.pilot.flightbase.map.location.LocationClient;
import com.dji.industry.pilot.flightbase.map.location.OnLocationChangedListener;
import com.dji.mapkit.core.MapkitOptions;
import com.dji.mapkit.core.camera.DJICameraUpdateFactory;
import com.dji.mapkit.core.maps.DJIMap.OnMapClickListener;
import com.dji.mapkit.core.maps.DJIMap.OnMarkerClickListener;
import com.dji.mapkit.core.maps.DJIMap;
import com.dji.mapkit.core.maps.DJIMapView;
import com.dji.mapkit.core.maps.DJIUiSettings;
import com.dji.mapkit.core.models.DJIBitmapDescriptor;
import com.dji.mapkit.core.models.DJIBitmapDescriptorFactory;
import com.dji.mapkit.core.models.DJICameraPosition;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJICircle;
import com.dji.mapkit.core.models.annotations.DJICircleOptions;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import com.dji.mapkit.core.models.annotations.DJIMarkerOptions;
import com.dji.mapkit.core.models.annotations.DJIPolygonOptions;
import com.dji.mapkit.core.models.annotations.DJIPolyline;
import com.dji.mapkit.core.models.annotations.DJIPolylineOptions;
import com.dji.mapkit.core.places.DJIPlacesClient;
import java.util.List;
import java.util.Map;

public class DJIMapDelegate extends MapDelegate implements OnLocationChangedListener, OnMarkerClickListener {
    private DJIMap dAa;
    protected Location dAd;
    private DJIUiSettings dGM;
    private boolean dGN;
    private static final int dHF;
    private static final int dHJ;
    private SparseArray dHU;
    private int dIO;
    protected DJIMarker dIq;
    protected DJIMarker dIr;
    protected DJIMarker dJH;
    private static final int dJR;
    private static final int dJS;
    private static final int dJT;
    private static final int dJU;
    private static final int dJV;
    private DJIMapView dJW;
    private int dJX;
    private OnMapReadyListener dJY;
    private boolean dJZ;
    protected DJILatLng dKa;
    protected DJIMarker dKb;
    private DJIPolyline dKc;
    private List dKd;
    private List dKe;
    private DJIPolyline dKf;
    private List dKg;
    private static List dKh;
    private static int dKi;
    private List dKj;
    private int dKk;
    private int dKl;
    private DJIBitmapDescriptor dKm;
    private Map dKn;
    private OnAdsbMarkerClickListenr dKo;
    private boolean dKp;
    private FlyZoneController dKq;
    private boolean dKr;
    private List dKs;
    private DJIPlacesClient dKt;
    private DJICircle dKu;
    private boolean dKv;
    private int dKw;
    private int dKx;
    private int dKy;
    private Context mContext;

    static {
    }

    public DJIMapDelegate(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Uu(List list0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Uuu(List list0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Uuuu(List list0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Uuuuu(List list0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Uuuuuuu(float f) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Uuuuuuuu(float f) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwww(ViewGroup viewGroup0) {
        this.mContext = viewGroup0.getContext();
        this.dJW = new DJIMapView(((Activity)this.mContext), this.axF());
        viewGroup0.addView(this.dJW, new ViewGroup.LayoutParams(-1, -1));
        if(!this.dJZ) {
            OnMapReadyListener mapDelegate$OnMapReadyListener0 = this.dJY;
            if(mapDelegate$OnMapReadyListener0 != null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapDelegate$OnMapReadyListener0);
            }
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwww(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwww(double f, double f1) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwww(Location2D location2D0) {
        if(this.dAa != null && location2D0 != null && !Double.isNaN(location2D0.getLatitude()) && !Double.isNaN(location2D0.getLongitude())) {
            this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraUpdateFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPosition.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJILatLng(location2D0.getLatitude(), location2D0.getLongitude()), 15.0f)));
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwww(Location2D location2D0) {
        if(this.dAa == null) {
            return;
        }
        DJILatLng dJILatLng0 = new DJILatLng(location2D0.getLatitude(), location2D0.getLongitude());
        if(this.dKj == null) {
            for(Object object0: DJIMapDelegate.dKh) {
                DJIPolylineOptions dJIPolylineOptions0 = this.azl();
                dJIPolylineOptions0.setPoints(((List)object0));
                DJIPolyline dJIPolyline0 = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIPolylineOptions0);
                this.dKd.add(dJIPolyline0);
            }
        }
        if(this.dKj == null || this.dKj.size() == 50) {
            this.dKf = this.Wwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0);
        }
        else if(this.dKf == null) {
            this.dKf = this.Wwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0);
        }
        else {
            this.dKj.add(dJILatLng0);
            this.dKf.setPoints(this.dKj);
        }
        ++DJIMapDelegate.dKi;
        if(DJIMapDelegate.dKi > 50000) {
            this.azk();
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwww(Location2D location2D0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(Location location0) {
    }

    private DJIPolyline Wwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMap dJIMap0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPosition dJICameraPosition0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, double f, double f1, float f2, float f3) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0, float f) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location3D location3D0, float f) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnAdsbMarkerClickListenr mapDelegate$OnAdsbMarkerClickListenr0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraChangeListener mapDelegate$OnCameraChangeListener0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapMarkerClickListener mapDelegate$OnMapMarkerClickListener0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapReadyListener mapDelegate$OnMapReadyListener0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMyLocationChangedListener mapDelegate$OnMyLocationChangedListener0) {
        this.dKB = mapDelegate$OnMyLocationChangedListener0;
        this.Wwwwwwwwwwwwwwwwwwwwwwww(LocationClient.getInstance().Illlllllllllllllllllll());
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSingleTapListener mapDelegate$OnSingleTapListener0) {

        class com.dji.industry.pilot.flightbase.map.mapdelegate.DJIMapDelegate.1 implements OnMapClickListener {
            final DJIMapDelegate dKz;

            com.dji.industry.pilot.flightbase.map.mapdelegate.DJIMapDelegate.1() {
                DJIMapDelegate.this = dJIMapDelegate0;
                super();
            }

            @Override  // com.dji.mapkit.core.maps.DJIMap$OnMapClickListener
            public void onMapClick(DJILatLng dJILatLng0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICircleOptions dJICircleOptions0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPolygonOptions dJIPolygonOptions0) {
        DJIMap dJIMap0 = this.dAa;
        if(dJIMap0 != null) {
            dJIMap0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIPolygonOptions0);
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Location2D location2D0, float f, int v) {
        DJIMarker dJIMarker0 = (DJIMarker)this.dKn.get(s);
        if(dJIMarker0 == null) {
            DJIMarkerOptions dJIMarkerOptions0 = new DJIMarkerOptions();
            DJIBitmapDescriptor dJIBitmapDescriptor0 = this.ns(v);
            dJIMarkerOptions0.Kkkk(new DJILatLng(location2D0.getLatitude(), location2D0.getLongitude())).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIBitmapDescriptor0).lK(false).aA(f).Illllllllllllllllllll(0.5f, 0.5f);
            DJIMarker dJIMarker1 = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMarkerOptions0);
            this.dKn.put(s, dJIMarker1);
            return;
        }
        dJIMarker0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ns(v));
        dJIMarker0.Kkkkkkkkkkkkkk(new DJILatLng(location2D0.getLatitude(), location2D0.getLongitude()));
        dJIMarker0.setRotation(f);
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap$OnMarkerClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
        if(this.dKD != null) {
            return this.dKD.azz();
        }
        for(Object object0: this.dKn.keySet()) {
            String s = (String)object0;
            if(this.dKn.get(s) != dJIMarker0) {
                continue;
            }
            OnAdsbMarkerClickListenr mapDelegate$OnAdsbMarkerClickListenr0 = this.dKo;
            if(mapDelegate$OnAdsbMarkerClickListenr0 == null) {
                continue;
            }
            mapDelegate$OnAdsbMarkerClickListenr0.gZ(s);
            return true;
        }
        return true;
    }

    private MapkitOptions axF() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public MapDelegateProvider azg() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public View azh() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void azi() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void azj() {
        DJIPolyline dJIPolyline0 = this.dKc;
        if(dJIPolyline0 != null) {
            dJIPolyline0.remove();
            this.dKc = null;
            this.dKg.clear();
        }
    }

    private void azk() {
    }

    private DJIPolylineOptions azl() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void azm() {
        List list0 = this.dKe;
        if(list0 != null) {
            for(Object object0: list0) {
                ((DJIPolyline)object0).remove();
            }
            this.dKe.clear();
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void azn() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void azo() {
        if(this.dAa != null && this.dAd != null) {
            LogUtil.d("eleven", "moveCameraToMyLocation " + this.dAd.getLatitude() + " " + this.dAd.getLongitude());
            DJICameraPosition dJICameraPosition0 = DJICameraPosition.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJILatLng(this.dAd.getLatitude(), this.dAd.getLongitude()), 15.0f);
            this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraUpdateFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJICameraPosition0));
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public float azp() {
        return this.dAa == null ? 0.0f : this.dAa.bRu().bearing;
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public double azq() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public double azr() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public float azs() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void azt() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void azu() {
    }

    private void azv() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void dT(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void dU(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void dV(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void dW(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void gX(String s) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void gY(String s) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public boolean isRotateGesturesEnabled() {
    }

    public static void lambda$9v8ZjdiLIG5JO9GBDNvK9COKLHU(DJIMapDelegate dJIMapDelegate0, DJICameraPosition dJICameraPosition0) {
    }

    public static void lambda$BwN32WJdd5mmKEFHgRza0b42BV4(DJIMapDelegate dJIMapDelegate0, DJIMap dJIMap0) {
    }

    private DJIBitmapDescriptor ns(int v) {
        DJIBitmapDescriptor dJIBitmapDescriptor0 = (DJIBitmapDescriptor)this.dHU.get(v);
        if(dJIBitmapDescriptor0 == null) {
            dJIBitmapDescriptor0 = DJIBitmapDescriptorFactory.Kkkkkkkkk(BitmapFactory.decodeResource(this.mContext.getResources(), v));
            this.dHU.put(v, dJIBitmapDescriptor0);
        }
        return dJIBitmapDescriptor0;
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void nu(int v) {
        if(this.dKw != v) {
            this.dKw = v;
            this.azv();
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.location.OnLocationChangedListener
    public void onLocationChanged(Location location0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void onLowMemory() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void onPause() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void onResumed() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void setMapType(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate
    public void setRotateGesturesEnabled(boolean z) {
    }
}

