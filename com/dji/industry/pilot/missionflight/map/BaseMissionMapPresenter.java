package com.dji.industry.pilot.missionflight.map;

import android.graphics.Bitmap;
import android.location.Location;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.flightbase.map.location.LocationClient;
import com.dji.industry.pilot.flightbase.map.location.OnLocationChangedListener;
import com.dji.mapkit.core.MapkitOptions;
import com.hwangjr.rxbus.RxBus;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.util.LocationUtils;
import dji.keysdk.DJIKey;
import io.reactivex.CompletableEmitter;
import io.reactivex.disposables.CompositeDisposable;

class BaseMissionMapPresenter implements KeyView, OnLocationChangedListener, Presenter {
    private static final String TAG;
    private CompositeDisposable cCd;
    private double dIF;
    private double dIG;
    private float dIH;
    private DJIKey dIh;
    private DJIKey dIi;
    private Location dJE;
    private Location dJF;
    private Location dJG;
    private boolean dJh;
    private DJIKey dJz;
    private KeyPresenter drg;
    private DJIKey dyZ;
    private static final float fAE;
    private static final float fAF;
    private static final int fAG;
    private DJIKey fAH;
    private DJIKey fAI;
    private DJIKey fAJ;
    private View fAK;
    private LocationClient fAL;
    private int fAM;
    private LocationCoordinate3D fAN;
    private float fAO;
    private boolean fAP;
    private MissionMapOptions fAo;

    static {
        BaseMissionMapPresenter.TAG = "BaseMissionMapPresenter";
    }

    public BaseMissionMapPresenter(View baseMissionMapContract$View0) {
    }

    private static boolean Wwwwwwwwwww(double f, double f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0, LocationCoordinate3D locationCoordinate3D1) {
        return locationCoordinate3D0 != null && locationCoordinate3D1 != null && ((LocationUtils.getDistanceInMeterFromTwoGPSLocations(locationCoordinate3D0.getLatitude(), locationCoordinate3D0.getLongitude(), locationCoordinate3D1.getLatitude(), locationCoordinate3D1.getLongitude()) > 1.0));
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionMapOptions missionMapOptions0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$Presenter
    public MapkitOptions axF() {
    }

    private void ayJ() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$Presenter
    public void bmI() {
    }

    private void bmJ() {
    }

    private void bmK() {
        this.fAK.Mm(this.fAO);
        this.fAK.tooYoung(this.fAO + this.dIH);
    }

    private void bmL() {
    }

    private static void bmM() throws Exception {
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_notify_snapshot_update", Boolean.valueOf(true));
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$Presenter
    public void destroy() {
    }

    public static void lambda$4wlSJVxn0U9iwzbMc8dy6ZKyR8E() {
    }

    public static void lambda$T6bo_Zs83rg3meQOv2tFK2NqI2A(String s, Bitmap bitmap0, CompletableEmitter completableEmitter0) {
    }

    public void onEventDeviceDisconnected(DroneEvent droneEvent0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.location.OnLocationChangedListener
    public void onLocationChanged(Location location0) {
    }

    public void onMapSwitchChanged(Integer integer0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$Presenter
    public void onPause() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$Presenter
    public void onResume() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$Presenter
    public void start() {
        RxBus.aWN().register(this);
        this.drg.onStart();
        if(this.fAL == null) {
            this.fAL = LocationClient.getInstance();
            if(!this.fAL.azb()) {
                this.fAK.bmF();
            }
        }
        this.fAL.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.dJE = this.fAL.Illlllllllllllllllllll();
        Location location0 = this.dJE;
        if(location0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(location0);
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$Presenter
    public void stop() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

