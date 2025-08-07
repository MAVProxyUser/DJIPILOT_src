package com.dji.industry.pilot.flightbase.map;

import com.dji.industry.pilot.common.ErrorConsumer;
import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.domain.event.AircraftLocationEvent;
import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate;
import com.dji.industry.pilot.utils.GpsUtils;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.flightcontroller.adsb.AirSenseAirplaneState;
import dji.common.flightcontroller.adsb.AirSenseWarningLevel;
import dji.common.remotecontroller.ProfessionalRC.Event;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

public class MapPanelPresenter implements Presenter {
    private static final String TAG;
    private boolean cSh;
    protected ActivationInteractor csO;
    protected FlightControllerInteractor csP;
    private View dGl;
    private static boolean dGn;
    protected FlightControllerRepository dGo;
    private Disposable dGp;
    private AirSenseAirplaneState[] dGq;
    private boolean dGr;
    private boolean dGs;
    private Location2D dzG;
    private CompositeDisposable mCompositeDisposable;

    static {
    }

    public MapPanelPresenter(View mapPanelContrast$View0, FlightControllerInteractor flightControllerInteractor0, ActivationInteractor activationInteractor0, FlightControllerRepository flightControllerRepository0) {
    }

    private void Illlll(Boolean boolean0) throws Exception {
    }

    private void Illllllllll(Integer integer0) throws Exception {
        this.dGl.axL().nu(integer0.intValue());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirSenseAirplaneState[] arr_airSenseAirplaneState) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirSenseAirplaneState[] arr_airSenseAirplaneState) {
        if(arr_airSenseAirplaneState != null && (this.dGr)) {
            AirSenseAirplaneState[] arr_airSenseAirplaneState1 = this.dGq;
            if(arr_airSenseAirplaneState1 != null) {
                for(int v1 = 0; v1 < arr_airSenseAirplaneState1.length; ++v1) {
                    AirSenseAirplaneState airSenseAirplaneState0 = arr_airSenseAirplaneState1[v1];
                    int v3 = 0;
                    for(int v2 = 0; v2 < arr_airSenseAirplaneState.length; ++v2) {
                        if(arr_airSenseAirplaneState[v2].getCode().equals(airSenseAirplaneState0.getCode())) {
                            v3 = 1;
                        }
                    }
                    if(v3 == 0 && this.dGl.axL() != null) {
                        this.dGl.axL().gY(airSenseAirplaneState0.getCode());
                    }
                }
            }
            for(int v = 0; v < arr_airSenseAirplaneState.length; ++v) {
                AirSenseAirplaneState airSenseAirplaneState1 = arr_airSenseAirplaneState[v];
                if(airSenseAirplaneState1.getWarningLevel() != AirSenseWarningLevel.LEVEL_0) {
                    int v4 = 0x7F0800CC;  // drawable:adsb_aircraft_warrning_blue
                    switch(com.dji.industry.pilot.flightbase.map.MapPanelPresenter.4.dGu[airSenseAirplaneState1.getWarningLevel().ordinal()]) {
                        case 2: {
                            v4 = 0x7F0800CE;  // drawable:adsb_aircraft_warrning_yellow
                            break;
                        }
                        case 3: 
                        case 4: {
                            v4 = 0x7F0800CD;  // drawable:adsb_aircraft_warrning_red_close
                        }
                    }
                    Location2D location2D0 = GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dzG, ((float)airSenseAirplaneState1.getDistance()), airSenseAirplaneState1.getRelativeDirection());
                    if(this.dGl.axL() != null) {
                        this.dGl.axL().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(airSenseAirplaneState1.getCode(), location2D0, airSenseAirplaneState1.getHeading(), v4);
                    }
                }
            }
            this.dGq = arr_airSenseAirplaneState;
        }
    }

    static AirSenseAirplaneState[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapPanelPresenter mapPanelPresenter0) {
        return mapPanelPresenter0.dGq;
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapPanelPresenter mapPanelPresenter0) {
    }

    public Observable Zj() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapPanelContrast$Presenter
    public Observable adG() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapPanelContrast$Presenter
    public Observable aeo() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapPanelContrast$Presenter
    public MapDelegate axL() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapPanelContrast$Presenter
    public void axM() {

        class com.dji.industry.pilot.flightbase.map.MapPanelPresenter.1 implements Consumer {
            final MapPanelPresenter dGt;

            com.dji.industry.pilot.flightbase.map.MapPanelPresenter.1(MapPanelPresenter mapPanelPresenter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.map.MapPanelPresenter.2 implements Consumer {
            final MapPanelPresenter dGt;

            com.dji.industry.pilot.flightbase.map.MapPanelPresenter.2(MapPanelPresenter mapPanelPresenter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftLocationEvent aircraftLocationEvent0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapPanelContrast$Presenter
    public boolean axN() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapPanelContrast$Presenter
    public void axO() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapPanelContrast$Presenter
    public boolean axP() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapPanelContrast$Presenter
    public boolean axQ() {
    }

    protected FlightControllerDataRepository axV() {
    }

    private void axW() {
    }

    private void axX() {
        Disposable disposable0 = this.Zj().subscribe(new Consumer() {
            final MapPanelPresenter dGt;

            {
                MapPanelPresenter.this = mapPanelPresenter0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }, new ErrorConsumer("getAirSenseSystemConnectedCallback"));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
        Disposable disposable1 = this.axY().subscribe(new -..Lambda.MapPanelPresenter.AViCyLVzuraixemhryJG7kDG8ek(this), new ErrorConsumer("getAirSenseAirplaneStatesCallback"));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable1);
    }

    public Observable axY() {
        return this.axV().UW().observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapPanelContrast$Presenter
    public void dL(boolean z) {
    }

    private void gV(String s) throws Exception {
    }

    public static void lambda$AViCyLVzuraixemhryJG7kDG8ek(MapPanelPresenter mapPanelPresenter0, AirSenseAirplaneState[] arr_airSenseAirplaneState) {
    }

    public static void lambda$F_qQvq4g9PqFeZ23uuvR0Va_Jn0(MapPanelPresenter mapPanelPresenter0, Boolean boolean0) {
        mapPanelPresenter0.Illlll(boolean0);
    }

    public static void lambda$Y0AHJ1Du9iek0nbDmEdVY1k7sRE(MapPanelPresenter mapPanelPresenter0, String s) {
    }

    public static void lambda$pVVOoP6l8qkH4WjiIGjp5EjhTIE(MapPanelPresenter mapPanelPresenter0, Integer integer0) {
    }

    public void onAircraftLocationEvent(AircraftLocationEvent aircraftLocationEvent0) {
        if(aircraftLocationEvent0.anI().getLatitude() != NaN) {
            if(aircraftLocationEvent0.anI().getLongitude() == NaN) {
                return;
            }
            this.dGl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(aircraftLocationEvent0.anI(), aircraftLocationEvent0.getHeading());
            this.dzG.setLatitude(aircraftLocationEvent0.anI().getLatitude());
            this.dzG.setLongitude(aircraftLocationEvent0.anI().getLongitude());
        }
    }

    public void onEventProfessionalButton(Event professionalRC$Event0) {
    }

    @Subscribe(tags = {@Tag("pref_key_map_switch")}, thread = EventThread.MAIN_THREAD)
    public void onMapSwitchChanged(Integer integer0) {
        this.axW();
    }

    public void onShowRouteChanged(Boolean boolean0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
        if(this.cSh) {
            this.cSh = false;
            RxBus.aWN().unregister(this);
        }
        if(this.dGp != null && !this.dGp.isDisposed()) {
            this.dGp.dispose();
        }
        this.mCompositeDisposable.dispose();
    }

    class com.dji.industry.pilot.flightbase.map.MapPanelPresenter.4 {
        static final int[] dGu;

        static {
        }
    }

}

