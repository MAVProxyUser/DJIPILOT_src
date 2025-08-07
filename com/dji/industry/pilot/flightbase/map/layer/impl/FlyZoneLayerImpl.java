package com.dji.industry.pilot.flightbase.map.layer.impl;

import android.location.Location;
import android.os.Bundle;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.PreferencesUtil;
import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.flightbase.flyzone.events.NfzUIEvent;
import com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer;
import com.dji.industry.pilot.flightbase.map.layer.FlyZoneLayer;
import com.dji.industry.pilot.flightbase.map.location.OnLocationChangedListener;
import com.dji.industry.pilot.nfz.NfzUtils;
import com.dji.industry.pilot.utils.GpsUtils;
import com.dji.mapkit.core.maps.DJIMap;
import dji.common.flightcontroller.GPSSignalLevel;
import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.common.flightcontroller.flyzone.FlyZoneCategory;
import dji.common.flightcontroller.flyzone.FlyZoneInformation;
import dji.common.flysafe.UnlockZoneType;
import dji.common.model.LocationCoordinate2D;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.pilot.flyforbid.FlyforbidEventManager.FlyForbidUIAction;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FlyZoneLayerImpl extends BaseMapViewLayer implements FlyZoneLayer, OnLocationChangedListener {
    private static final String TAG;
    private CompositeDisposable csJ;
    private DJIKey dHM;
    private DJIKey dHN;
    private static final int dJd;
    private static final int dJe;
    private DJIKey dJf;
    private Location2D dJg;
    private boolean dJh;
    private final Set dJi;
    private final List dJj;
    private final List dJk;
    private final List dJl;
    private final List dJm;
    private boolean dJn;
    AircraftRepository dJo;
    private List dJp;
    private Disposable dtD;
    FlyZoneRepository dtk;
    private Location2D dzG;

    public FlyZoneLayerImpl() {
        this.dzG = new Location2D(181.0, 181.0);
        this.dJi = new HashSet();
        this.dJj = new ArrayList();
        this.dJk = new ArrayList();
        this.dJl = new ArrayList();
        this.dJm = new ArrayList();
        this.csJ = new CompositeDisposable();
        this.dJp = new ArrayList();
    }

    private static void Kkkkkkkkkkkkkkkkk(Throwable throwable0) throws Exception {
    }

    private void Uuuuuu(List list0) {
        NfzUtils.log("drawFlyZones: ");
        for(Object object0: list0) {
            FlyZoneInformation flyZoneInformation0 = (FlyZoneInformation)object0;
            if(!this.dJi.contains(flyZoneInformation0.getCategory())) {
                continue;
            }
            if((NfzUtils.afG()) && (this.dJo.acg())) {
                boolean z = false;
                for(Object object1: this.dJp) {
                    FlyZoneInformation flyZoneInformation1 = (FlyZoneInformation)object1;
                    if(flyZoneInformation1.getFlyZoneID() != flyZoneInformation0.getFlyZoneID() || !flyZoneInformation1.isEnabled() || (NfzUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyZoneInformation1))) {
                        continue;
                    }
                    z = true;
                    break;
                }
                NfzUtils.log(("解禁的授权区 id=" + flyZoneInformation0.getFlyZoneID() + " name=" + flyZoneInformation0.getName() + " enable=" + z + " expired=" + NfzUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyZoneInformation0)));
                if(z) {
                    continue;
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyZoneInformation0);
                continue;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyZoneInformation0);
        }
    }

    public void Wwwwwwwwwwwwww(double f, double f1) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.FlyZoneLayer
    public void Wwwwwwwwwwwwwww(double f, double f1) {
    }

    public void Wwwwwwwwwwwwwwww(double f, double f1) {
    }

    private void Wwwwwwwwwwwwwwwww(double f, double f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, List list0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone customUnlockZone0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation flyZoneInformation0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneCategory flyZoneCategory0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, List list0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, Throwable throwable0) throws Exception {
        if(this.dJo != null && (this.dJo.acg()) && (NfzUtils.afG())) {
            this.Wwwwwwwwwwwwwwww(f, f1);
            return;
        }
        this.Wwwwwwwwwwwwww(f, f1);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate2D locationCoordinate2D0, double f, FlyZoneCategory flyZoneCategory0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, FlyZoneCategory flyZoneCategory0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone customUnlockZone0) {
        return customUnlockZone0.getUnlockZoneType() == UnlockZoneType.CIRCLE_UNLOCK_AREA || customUnlockZone0.getUnlockZoneType() == UnlockZoneType.PENTAGON_UNLOCK;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneCategory flyZoneCategory0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.FlyZoneLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneCategory flyZoneCategory0, boolean z) {
    }

    private void atQ() {
    }

    private void aue() {
    }

    private void auf() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.FlyZoneLayer
    public void ayA() {
        this.ayO();
    }

    private void ayO() {
    }

    private void ayP() {
        NfzUtils.log("drawFlyZones: ");
        double f = this.dzG.getLatitude();
        double f1 = this.dzG.getLongitude();
        Disposable disposable0 = this.dtk.Wwwwwwwwwwwwwwwwwwwww(f, f1).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.FlyZoneLayerImpl.TK1z8ovmoEDBVeZSnJjyxjoGnpI(this), -..Lambda.FlyZoneLayerImpl.w7Nu_Kzqjclyub7rrLDX_V9FWYw.INSTANCE);
        this.csJ.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private int ayQ() {
    }

    private int ayR() {
    }

    private int ayS() {
        return AndUtil.jb(0x7F06011D);  // color:flysafe_area_unlimit_fill
    }

    private int ayT() {
    }

    private void ayU() {
    }

    private void ayV() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer
    public void ayo() {
        super.ayo();
        this.dHM = FlightControllerKey.create("AircraftLocationLatitude");
        this.dHN = FlightControllerKey.create("AircraftLocationLongitude");
        this.dJf = FlightControllerKey.create("GPSSignalLevel");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dHM);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dHN);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dJf);
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.FlyZoneLayer
    public void ayy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.FlyZoneLayer
    public void ayz() {
    }

    public static void lambda$2ZYaRZUk8s0xzcethxPuV8hH2dA(FlyZoneLayerImpl flyZoneLayerImpl0, double f, double f1, Throwable throwable0) {
    }

    public static void lambda$TK1z8ovmoEDBVeZSnJjyxjoGnpI(FlyZoneLayerImpl flyZoneLayerImpl0, List list0) {
        flyZoneLayerImpl0.Uuuuuu(list0);
    }

    public static void lambda$e0KnGoz7j0GfUaP2H4xzCmRH6Sg(FlyZoneLayerImpl flyZoneLayerImpl0, double f, double f1, List list0) {
    }

    public static ObservableSource lambda$vMQcx_HDbeN8QSu4AyX-xYdyT_Y(FlyZoneLayerImpl flyZoneLayerImpl0, double f, double f1, List list0) {
    }

    public static void lambda$w7Nu_Kzqjclyub7rrLDX_V9FWYw(Throwable throwable0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.mapkit.core.maps.DJIMapView$OnDJIMapReadyCallback
    public void onDJIMapReady(DJIMap dJIMap0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void onDestroy() {
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent3MainThread(FlyForbidUIAction flyforbidEventManager$FlyForbidUIAction0) {
        if(flyforbidEventManager$FlyForbidUIAction0 == FlyForbidUIAction.REFRESH_MAP_MARKER && (PreferencesUtil.getBoolean("pref_key_show_fly_zone_layer", true))) {
            this.ayO();
        }
    }

    public void onEventUpdateFlyZones(NfzUIEvent nfzUIEvent0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.location.OnLocationChangedListener
    public void onLocationChanged(Location location0) {
        if(location0 != null && (Location2D.Wwwwwwwwwwwwwwwwww(location0.getLatitude(), location0.getLongitude())) && (this.dJg == null || ((GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dJg.latitude, this.dJg.longitude, location0.getLatitude(), location0.getLongitude()) > 10000.0f)))) {
            this.dJg = new Location2D(location0.getLatitude(), location0.getLongitude());
            this.ayO();
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dHM)) {
            this.dzG.setLatitude(((Double)object0).doubleValue());
            return;
        }
        if(dJIKey0.equals(this.dHN)) {
            this.dzG.setLongitude(((Double)object0).doubleValue());
            return;
        }
        if(dJIKey0.equals(this.dJf)) {
            this.dJh = ((GPSSignalLevel)object0).value() >= GPSSignalLevel.LEVEL_3.value();
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.map.layer.impl.FlyZoneLayerImpl.1 {
        static final int[] dJq;
        static final int[] dJr;

        static {
        }
    }

}

