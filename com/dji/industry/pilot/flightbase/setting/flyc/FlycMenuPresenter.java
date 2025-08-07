package com.dji.industry.pilot.flightbase.setting.flyc;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.AircraftModel;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import dji.common.flightcontroller.UrgentStopMotorMode;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.List;

public class FlycMenuPresenter implements Presenter {
    private static final String TAG;
    FlightControllerInteractor csP;
    private static final int dTM;
    private View dTN;
    private RemoteControllerMode dTO;
    private CompositeDisposable dTP;
    RemoteControllerInteractor dsQ;
    AircraftInteractor mAircraftInteractor;

    public FlycMenuPresenter(View flycMenuContract$View0) {
    }

    private void Illll(Integer integer0) throws Exception {
    }

    private void Illlll(Integer integer0) throws Exception {
    }

    private void Illllllllllllllllllll(Throwable throwable0) throws Exception {
    }

    private void Illlllllllllllllllllll(Throwable throwable0) throws Exception {
        if(this.aDq()) {
            this.dTP.Wwwwwwwwwwwwwwwwwwwwwwww(this.csP.kM(UrgentStopMotorMode.NEVER.value()).flatMap(new -..Lambda.FlycMenuPresenter.WUyb1RyZhy6rJOcX8IVg129vjOM(this)).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.FlycMenuPresenter.sAbIq_CTn8MVIgBHkokcjM6n8jA(this), new -..Lambda.FlycMenuPresenter.D4ydGL-4XaOUy9t3miifdmtE9ZE(this)));
        }
        else {
            this.dTN.ep(false);
        }
        LogUtil.e("FlycMenuPresenter", "getUrgentStopMode error:" + throwable0.getMessage());
    }

    private static void Ssss(String s, String s1) throws Exception {
    }

    private ObservableTransformer Sssss(String s, String s1) {
    }

    private void Ssssss(Boolean boolean0) throws Exception {
        this.dTN.eo(boolean0.booleanValue());
    }

    private ObservableSource Sssssss(Boolean boolean0) throws Exception {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
        return this.dsQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerMode0).onErrorReturnItem(Boolean.valueOf(false)).observeOn(AndroidSchedulers.eiu());
    }

    static RemoteControllerMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuPresenter flycMenuPresenter0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuPresenter flycMenuPresenter0) {
    }

    static RemoteControllerMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuPresenter flycMenuPresenter0, RemoteControllerMode remoteControllerMode0) {
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Observable observable0) {
        return observable0.observeOn(AndroidSchedulers.eiu()).doOnComplete(new -..Lambda.FlycMenuPresenter.FXF49hQLsBhk3WdLfsLzFYuHRE0(s, s1));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) {
    }

    private void aDH() {
        this.dTP.Wwwwwwwwwwwwwwwwwwwwwwww(this.aDs().subscribe(new -..Lambda.FlycMenuPresenter.cQ-9gOJZOI2dnZuqUVxmxPqF0sc(this), new -..Lambda.FlycMenuPresenter.RfUo-srVudE75u7j9cd7JYl_fOc(this)));
    }

    private Observable aDI() {
    }

    private boolean aDJ() {
        AircraftModel aircraftModel0 = this.mAircraftInteractor.acj();
        return aircraftModel0 == AircraftModel.M210 || aircraftModel0 == AircraftModel.M210RTK || aircraftModel0 == AircraftModel.PM420PRO || aircraftModel0 == AircraftModel.PM420PRO_RTK;
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable aDm() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable aDn() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable aDo() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public boolean aDp() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public boolean aDq() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public boolean aDr() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable aDs() {
        return this.csP.aek().observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public boolean aDt() {
        return ("DJI Smart Controller".equalsIgnoreCase(this.dsQ.getDisplayName())) || ("DJI Smart Controller Enterprise".equalsIgnoreCase(this.dsQ.getDisplayName()));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public List aDu() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public AircraftModel acj() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public boolean acq() {
        return this.mAircraftInteractor.acq();
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public boolean acs() {
    }

    public Observable adO() {
    }

    private Observable adW() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable adi() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable adj() {

        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.11 implements Function {
            final FlycMenuPresenter dTQ;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.11(FlycMenuPresenter flycMenuPresenter0) {
            }

            public Location2D Illlllllllllllllllll(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable adk() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable adl() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable adn() {
    }

    private Observable ado() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable adr() {
        return this.csP.adr().onErrorReturnItem(Integer.valueOf(500)).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable aee() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable aeh() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable aei() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable agw() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public boolean aot() {
        return this.mAircraftInteractor.aot();
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public boolean aou() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public boolean aov() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable bb(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable bc(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable bd(boolean z) {
        Observable observable0 = this.csP.bd(z).onErrorReturnItem(Boolean.valueOf(false));
        return z ? observable0.compose(this.Sssss("DPilot_droneset_rtk_switch", "2")) : observable0.compose(this.Sssss("DPilot_droneset_rtk_switch", "1"));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable bf(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable bj(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public boolean isRTKSupported() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable kG(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable kH(int v) {
        return this.csP.kH(v).onErrorReturnItem(Boolean.valueOf(false)).compose(this.Sssss("DPilot_droneset_rth_altitude", String.valueOf(v)));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable kI(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable kJ(int v) {
    }

    public static void lambda$D4ydGL-4XaOUy9t3miifdmtE9ZE(FlycMenuPresenter flycMenuPresenter0, Throwable throwable0) {
    }

    public static void lambda$FXF49hQLsBhk3WdLfsLzFYuHRE0(String s, String s1) {
        FlycMenuPresenter.Ssss(s, s1);
    }

    public static void lambda$RfUo-srVudE75u7j9cd7JYl_fOc(FlycMenuPresenter flycMenuPresenter0, Throwable throwable0) {
        flycMenuPresenter0.Illlllllllllllllllllll(throwable0);
    }

    public static ObservableSource lambda$WUyb1RyZhy6rJOcX8IVg129vjOM(FlycMenuPresenter flycMenuPresenter0, Boolean boolean0) {
    }

    public static void lambda$cQ-9gOJZOI2dnZuqUVxmxPqF0sc(FlycMenuPresenter flycMenuPresenter0, Integer integer0) {
    }

    public static void lambda$dJQDFmsLODZSUn1vTryWhyxMfJI(FlycMenuPresenter flycMenuPresenter0, Boolean boolean0) {
    }

    public static void lambda$sAbIq_CTn8MVIgBHkokcjM6n8jA(FlycMenuPresenter flycMenuPresenter0, Integer integer0) {
        flycMenuPresenter0.Illlll(integer0);
    }

    public static ObservableSource lambda$z9IxsnaKeRYWzubKomoipaZ6p-s(String s, String s1, Observable observable0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable nP(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable nQ(int v) {
        return this.csP.kL(v).onErrorReturnItem(Boolean.valueOf(false)).compose(this.Sssss("DPilot_droneset_critical_low_battery", String.valueOf(v)));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$Presenter
    public Observable nR(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {

        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.10 implements Consumer {
            final FlycMenuPresenter dTQ;
            final AircraftModel dTR;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.10(FlycMenuPresenter flycMenuPresenter0, AircraftModel aircraftModel0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.1 implements Consumer {
            final FlycMenuPresenter dTQ;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.1(FlycMenuPresenter flycMenuPresenter0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.2 implements Consumer {
            final FlycMenuPresenter dTQ;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.2(FlycMenuPresenter flycMenuPresenter0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.3 implements Consumer {
            final FlycMenuPresenter dTQ;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.3(FlycMenuPresenter flycMenuPresenter0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Illllllllllll(((Integer)object0));
            }
        }


        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.4 implements Consumer {
            final FlycMenuPresenter dTQ;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.4(FlycMenuPresenter flycMenuPresenter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                FlycMenuPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dTQ).en(boolean0.booleanValue());
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.5 implements Consumer {
            final FlycMenuPresenter dTQ;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.5(FlycMenuPresenter flycMenuPresenter0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.6 implements Consumer {
            final FlycMenuPresenter dTQ;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.6(FlycMenuPresenter flycMenuPresenter0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.7 implements Consumer {
            final FlycMenuPresenter dTQ;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.7() {
                FlycMenuPresenter.this = flycMenuPresenter0;
                super();
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Illllllllllll(((Integer)object0));
            }
        }


        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.8 implements Consumer {
            final FlycMenuPresenter dTQ;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.8(FlycMenuPresenter flycMenuPresenter0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.9 implements Consumer {
            final FlycMenuPresenter dTQ;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuPresenter.9(FlycMenuPresenter flycMenuPresenter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

