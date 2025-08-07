package com.dji.industry.pilot.flightbase.flyzone;

import android.content.Context;
import android.location.Location;
import android.util.SparseArray;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.flightbase.flyzone.events.NfzUIEvent.NfzUIEventAction;
import com.dji.industry.pilot.flightbase.flyzone.events.NfzUIEvent;
import com.dji.industry.pilot.flightbase.map.location.OnLocationChangedListener;
import com.dji.mapkit.core.maps.DJIMap;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.common.flightcontroller.flyzone.FlyZoneCategory;
import dji.common.flightcontroller.flyzone.FlyZoneInformation;
import dji.common.flightcontroller.flyzone.SubFlyZoneInformation;
import dji.common.flightcontroller.flyzone.SubFlyZoneShape;
import dji.common.model.LocationCoordinate2D;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;

public class FlyZoneController implements OnLocationChangedListener {
    private DJIMap dAa;
    private Disposable dAb;
    private Location2D dAc;
    private Location dAd;
    private List dAe;
    private List dAf;
    private List dAg;
    private List dAh;
    private int dAi;
    private int dAj;
    private int dAk;
    private int dAl;
    private int dAm;
    private int dAn;
    private int dAo;
    private int dAp;
    private int dAq;
    private int dAr;
    private SparseArray dAs;
    private SparseArray dAt;
    private boolean dAu;
    private int dAv;
    private static final int dAw;
    private Disposable dAx;
    FlightControllerRepository diO;
    private Disposable dtD;
    FlyZoneRepository dtk;
    private static final int dzZ;
    private boolean gI;
    AircraftInteractor mAircraftInteractor;
    private CompositeDisposable mCompositeDisposable;
    private Context mContext;

    public FlyZoneController(DJIMap dJIMap0, Context context0) {
    }

    public void Wwwwwwwwwwwwwwww(double f, double f1) {
    }

    private void Wwwwwwwwwwwwwwwww(double f, double f1) {
    }

    private void Wwwwwwwwwwwwwwwwww(ArrayList arrayList0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwww(ArrayList arrayList0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone customUnlockZone0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone customUnlockZone0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, Throwable throwable0) throws Exception {
        this.Wwwwwwwwwwwwwwww(f, f1);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, List list0) throws Exception {
        int v = 0;
        for(Object object0: list0) {
            CustomUnlockZone customUnlockZone0 = (CustomUnlockZone)object0;
            LogUtil.d(("custom type=" + customUnlockZone0.getUnlockZoneType()), new Object[0]);
            if((customUnlockZone0.isExpired()) || !this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(customUnlockZone0)) {
                continue;
            }
            LogUtil.d(("有打开的特殊解禁区域 " + customUnlockZone0.getName()), new Object[0]);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(customUnlockZone0);
            v = 1;
        }
        if(v == 0) {
            this.Wwwwwwwwwwwwwwww(f, f1);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation flyZoneInformation0, Boolean boolean0) throws Exception {
        LogUtil.d(("fly zone " + flyZoneInformation0.getName() + " is enable " + boolean0), new Object[0]);
        if(!boolean0.booleanValue()) {
            if(flyZoneInformation0.getSubFlyZones() == null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyZoneInformation0.getCoordinate(), flyZoneInformation0.getRadius(), flyZoneInformation0.getCategory());
            }
            else {
                SubFlyZoneInformation[] arr_subFlyZoneInformation = flyZoneInformation0.getSubFlyZones();
                for(int v = 0; v < arr_subFlyZoneInformation.length; ++v) {
                    SubFlyZoneInformation subFlyZoneInformation0 = arr_subFlyZoneInformation[v];
                    LogUtil.d(("fly zone shape " + subFlyZoneInformation0.getShape()), new Object[0]);
                    if(subFlyZoneInformation0.getShape() == SubFlyZoneShape.POLYGON) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(subFlyZoneInformation0.getVertices(), subFlyZoneInformation0.getMaxFlightHeight(), flyZoneInformation0.getCategory());
                    }
                    else if(subFlyZoneInformation0.getShape() == SubFlyZoneShape.CYLINDER) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(subFlyZoneInformation0.getCenter(), subFlyZoneInformation0.getRadius(), flyZoneInformation0.getCategory());
                    }
                }
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate2D locationCoordinate2D0, double f, FlyZoneCategory flyZoneCategory0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, FlyZoneCategory flyZoneCategory0) {
    }

    void atQ() {
    }

    private void aud() {
    }

    public void aue() {
        Location2D location2D0 = this.dAc;
        if(location2D0 == null) {
            return;
        }
        this.Wwwwwwwwwwwwwwwww(location2D0.getLatitude(), this.dAc.getLongitude());
    }

    public void auf() {
    }

    private void clear() {
    }

    public static void lambda$-94TqQMczVNX35rLG3LYdEMlmAs(FlyZoneController flyZoneController0, ArrayList arrayList0) {
    }

    public static void lambda$7pyrFn26UWAPLslc42nUuuWarnY(FlyZoneController flyZoneController0, FlyZoneInformation flyZoneInformation0, Boolean boolean0) {
        flyZoneController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyZoneInformation0, boolean0);
    }

    public static void lambda$NAd-VC68QWlV4NrXPEk7nKeFMbU(FlyZoneController flyZoneController0, double f, double f1, Throwable throwable0) {
    }

    public static void lambda$TVK1FtP0VtUp0bIBmLlQAvrNsaw(FlyZoneController flyZoneController0, Location2D location2D0) {
    }

    public static void lambda$XE2-i27M8nFe00MWtKj1vOIgF0I(FlyZoneController flyZoneController0, double f, double f1, List list0) {
    }

    public static boolean lambda$eSKr20Kjap0P6Qm2Um0uHbTieHY(Location2D location2D0) {
    }

    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void onEventUpdateFlyZones(NfzUIEvent nfzUIEvent0) {
        if(nfzUIEvent0.auh() == NfzUIEventAction.ACTION_UPDATE_FLY_ZONES_ON_MAP) {
            this.aue();
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.location.OnLocationChangedListener
    public void onLocationChanged(Location location0) {
    }

    public void onStart() {
    }

    public void onStop() {
    }
}

