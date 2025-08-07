package com.dji.industry.pilot.flightbase.map.layer.impl;

import android.location.Location;
import android.os.Bundle;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.event.NullEvent;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcOnlineAppsCountListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.flightbase.map.PointGPSInfoMarker;
import com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer;
import com.dji.industry.pilot.flightbase.map.layer.MyLocationLayer.OnMyLocationChangedListener;
import com.dji.industry.pilot.flightbase.map.layer.MyLocationLayer;
import com.dji.industry.pilot.flightbase.map.location.LocationClient;
import com.dji.industry.pilot.flightbase.map.location.OnLocationChangedListener;
import com.dji.mapkit.core.camera.DJICameraUpdateFactory;
import com.dji.mapkit.core.maps.DJIMap;
import com.dji.mapkit.core.models.DJIBitmapDescriptorFactory;
import com.dji.mapkit.core.models.DJICameraPosition;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import com.dji.mapkit.core.models.annotations.DJIMarkerOptions;
import com.dji.mapkit.core.utils.DJIGpsUtils;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.remotecontroller.GPSData;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.RemoteControllerKey;

public class MyLocationLayerImpl extends BaseMapViewLayer implements MultiRcOnlineAppsCountListener, MyLocationLayer, OnLocationChangedListener {
    private static final String TAG;
    private DJIKey dIh;
    private DJIKey dIi;
    private double dJA;
    private double dJB;
    private GPSData dJC;
    private boolean dJD;
    private Location dJE;
    private Location dJF;
    private Location dJG;
    private DJIMarker dJH;
    private DJIMarker dJI;
    private PointGPSInfoMarker dJJ;
    private PointGPSInfoMarker dJK;
    private OnMyLocationChangedListener dJL;
    private int dJM;
    private static final int dJx;
    private static final String dJy;
    private DJIKey dJz;
    private Location mLastLocation;

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwww(Location location0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Location location0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0) {
        if(this.dAa != null && location0 != null) {
            LogUtil.d("MyLocationLayerImpl", "setMyLocation Latitude:" + location0.getLatitude() + ",Longitude:" + location0.getLongitude() + ",provider:" + location0.getProvider());
            DJIMarker dJIMarker0 = this.dJH;
            if(dJIMarker0 == null) {
                DJIMarkerOptions dJIMarkerOptions0 = new DJIMarkerOptions().Kkkk(new DJILatLng(location0.getLatitude(), location0.getLongitude())).Illllllllllllllllllll(0.5f, 0.5f).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIBitmapDescriptorFactory.yl(0x7F08030E)).yq(9);  // drawable:gs_rc_annotation_image
                this.dJH = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMarkerOptions0);
                this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraUpdateFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPosition.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJILatLng(location0.getLatitude(), location0.getLongitude()), 15.0f)));
            }
            else {
                dJIMarker0.Kkkkkkkkkkkkkk(new DJILatLng(location0.getLatitude(), location0.getLongitude()));
            }
            this.dJE = location0;
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.MyLocationLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMyLocationChangedListener myLocationLayer$OnMyLocationChangedListener0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.flightbase.map.PilotMapView$OnMapClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
        PointGPSInfoMarker pointGPSInfoMarker0 = this.dJJ;
        if(pointGPSInfoMarker0 != null) {
            pointGPSInfoMarker0.ayg();
            this.dJJ.clear();
            this.dJJ = null;
        }
        PointGPSInfoMarker pointGPSInfoMarker1 = this.dJK;
        if(pointGPSInfoMarker1 != null) {
            pointGPSInfoMarker1.ayg();
            this.dJK.clear();
            this.dJK = null;
        }
        return false;
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.mapkit.core.maps.DJIMap$OnMarkerClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
        if(dJIMarker0 == this.dJH) {
            if(this.dJJ == null) {
                this.dJJ = new PointGPSInfoMarker(this.dAa);
                this.dJJ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dJH.bSs());
            }
            this.dJH.remove();
            this.dJH = null;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.mLastLocation);
            return true;
        }
        if(dJIMarker0 == this.dJI && this.dJK == null) {
            this.dJK = new PointGPSInfoMarker(this.dAa);
            this.dJK.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dJI.bSs());
            return true;
        }
        PointGPSInfoMarker pointGPSInfoMarker0 = this.dJJ;
        if(pointGPSInfoMarker0 != null) {
            pointGPSInfoMarker0.ayg();
            this.dJJ.clear();
            this.dJJ = null;
        }
        PointGPSInfoMarker pointGPSInfoMarker1 = this.dJK;
        if(pointGPSInfoMarker1 != null) {
            pointGPSInfoMarker1.ayg();
            this.dJK.clear();
            this.dJK = null;
        }
        return false;
    }

    private void ayX() {
    }

    public void ayY() {
    }

    public void dS(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.dJz = RemoteControllerKey.create("GPSData");
        this.dIh = FlightControllerKey.create("HomeLocationLatitude");
        this.dIi = FlightControllerKey.create("HomeLocationLongitude");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dJz);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dIh);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dIi);
        this.dJE = LocationClient.getInstance().Illlllllllllllllllllll();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dJE);
        if(this.dJD) {
            LocationClient.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
        RxBus.aWN().register(this);
        MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.mapkit.core.maps.DJIMapView$OnDJIMapReadyCallback
    public void onDJIMapReady(DJIMap dJIMap0) {
        LogUtil.d("MyLocationLayerImpl", "onDJIMapReady: ");
        super.onDJIMapReady(dJIMap0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dJE);
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void onDestroy() {
    }

    public void onEventDeviceDisconnected(DroneEvent droneEvent0) {
    }

    public void onEventMultiRcGetOtherRcLocation(byte[] arr_b) {
    }

    public void onEventMultiRcReceiveOtherRcLocation(byte[] arr_b) {
    }

    @Subscribe(tags = {@Tag("tag_pilot_map_go_center")}, thread = EventThread.MAIN_THREAD)
    public void onGoCenter(NullEvent nullEvent0) {
        if(this.dAa != null && (this.Wwwwwwwwwwwwwwwwwwwwwwwww(this.dJE))) {
            this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraUpdateFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPosition.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJILatLng(this.dJE.getLatitude(), this.dJE.getLongitude()), 15.0f)));
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.location.OnLocationChangedListener
    public void onLocationChanged(Location location0) {
    }

    @Override  // com.dji.industry.pilot.domain.model.MultiRcAuthority$MultiRcOnlineAppsCountListener
    public void onMultiRcOnlineAppsCountChanged(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dJz)) {
            Location location0 = this.dJF;
            if(location0 != null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(location0);
                LogUtil.d("MyLocationLayerImpl", "Rc Location notifyLocationChanged");
                return;
            }
        }
        else if(((dJIKey0.equals(this.dIh)) || (dJIKey0.equals(this.dIi))) && (DJIGpsUtils.Wwwwwwwwwwwwwwwwww(this.dJA, this.dJB))) {
            if(this.dJG == null) {
                this.dJG = new Location("HomePosition");
            }
            this.dJG.setLatitude(this.dJA);
            this.dJG.setLongitude(this.dJB);
            if(this.dJE == null) {
                Location location1 = this.dJG;
                if(location1 != null) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(location1);
                    LogUtil.d("MyLocationLayerImpl", "Home Location notifyLocationChanged");
                }
            }
        }
    }
}

