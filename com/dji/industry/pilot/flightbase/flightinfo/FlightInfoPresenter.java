package com.dji.industry.pilot.flightbase.flightinfo;

import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.MissionInteractor;
import com.hwangjr.rxbus.RxBus;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import javax.inject.Inject;

public class FlightInfoPresenter implements Presenter {
    private CompositeDisposable cCd;
    private FlightControllerInteractor csP;
    private MissionInteractor dyU;
    private static final long dyV;
    private View dyq;

    @Inject
    public FlightInfoPresenter(View flightInfoContract$View0, FlightControllerInteractor flightControllerInteractor0, MissionInteractor missionInteractor0) {
        this.dyq = flightInfoContract$View0;
        this.csP = flightControllerInteractor0;
        this.dyU = missionInteractor0;
    }

    private void Wwwwwww(Float float0) throws Exception {
    }

    private void Wwwwwwww(Float float0) throws Exception {
    }

    private void Wwwwwwwww(Float float0) throws Exception {
        this.dyq.Llll(ConvertUtil.toFloat(float0));
    }

    private void Wwwwwwwwww(Float float0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.flightinfo.FlightInfoContract$Presenter
    public Observable afL() {
    }

    public static void lambda$5P1zrCq6ioHeVi0IJEptdvr5hhA(FlightInfoPresenter flightInfoPresenter0, Float float0) {
    }

    public static void lambda$9xOENA17o9UW60SdUqn5dMJIgyw(FlightInfoPresenter flightInfoPresenter0, Float float0) {
    }

    public static void lambda$KN2c_zSLaHk_pfyXTSGwPbBcgu4(FlightInfoPresenter flightInfoPresenter0, Float float0) {
        flightInfoPresenter0.Wwwwwwwwww(float0);
    }

    public static void lambda$nFQhQC4iCmhBLOhSZVXkRPmbC2A(FlightInfoPresenter flightInfoPresenter0, Float float0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
        this.cCd = new CompositeDisposable();
        try {
            RxBus.aWN().register(this);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
        this.registerListener();
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    private void registerListener() {
    }
}

