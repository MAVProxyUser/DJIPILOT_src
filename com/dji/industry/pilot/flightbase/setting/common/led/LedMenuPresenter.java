package com.dji.industry.pilot.flightbase.setting.common.led;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import dji.common.flightcontroller.LEDsSettings.Builder;
import dji.common.flightcontroller.LEDsSettings;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;

public class LedMenuPresenter implements Presenter {
    private CompositeDisposable dQM;
    View dRG;
    private DJIKey dRI;
    FlightControllerRepository diO;
    KeyManagerDataRepository dzC;
    AircraftInteractor mAircraftInteractor;

    @Override  // com.dji.industry.pilot.flightbase.setting.common.led.LedMenuContract$Presenter
    public Observable aBW() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.led.LedMenuContract$Presenter
    public Observable aBX() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.led.LedMenuContract$Presenter
    public Observable aBY() {
    }

    private Builder aCl() {
        LEDsSettings lEDsSettings0 = (LEDsSettings)this.dzC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dRI, null);
        if(lEDsSettings0 == null) {
            return null;
        }
        boolean z = false;
        Builder lEDsSettings$Builder0 = new Builder().frontLEDsOn((lEDsSettings0 == null ? false : lEDsSettings0.areFrontLEDsOn())).rearLEDsOn((lEDsSettings0 == null ? false : lEDsSettings0.areRearLEDsOn())).statusIndicatorOn((lEDsSettings0 == null ? false : lEDsSettings0.isStatusIndicatorOn()));
        if(lEDsSettings0 != null) {
            z = lEDsSettings0.areBeaconsOn();
        }
        return lEDsSettings$Builder0.beaconsOn(z);
    }

    private boolean aCm() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.led.LedMenuContract$Presenter
    public Observable aeW() {
        return this.diO.aeW().observeOn(AndroidSchedulers.eiu());
    }

    private boolean afa() {
    }

    private static Boolean at(Object object0) throws Exception {
        return Boolean.valueOf(((LEDsSettings)object0).isStatusIndicatorOn());
    }

    private static Boolean au(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.led.LedMenuContract$Presenter
    public Observable bn(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.led.LedMenuContract$Presenter
    public Observable ec(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.led.LedMenuContract$Presenter
    public Observable ed(boolean z) {
        Builder lEDsSettings$Builder0 = this.aCl();
        if(lEDsSettings$Builder0 == null) {
            return Observable.just(Boolean.valueOf(false));
        }
        lEDsSettings$Builder0.frontLEDsOn(z).rearLEDsOn(z);
        if(!this.aCm()) {
            lEDsSettings$Builder0.statusIndicatorOn(z);
        }
        return this.dzC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dRI, lEDsSettings$Builder0.build());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.led.LedMenuContract$Presenter
    public Observable ee(boolean z) {
        Builder lEDsSettings$Builder0 = this.aCl();
        if(lEDsSettings$Builder0 == null) {
            return Observable.just(Boolean.valueOf(false));
        }
        lEDsSettings$Builder0.statusIndicatorOn(z);
        return this.dzC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dRI, lEDsSettings$Builder0.build());
    }

    private Builder ef(boolean z) {
        FlightControllerKey flightControllerKey0 = FlightControllerKey.create("LEDsEnabledSettings");
        LEDsSettings lEDsSettings0 = (LEDsSettings)this.dzC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey0, null);
        if(lEDsSettings0 == null) {
            return null;
        }
        boolean z1 = false;
        Builder lEDsSettings$Builder0 = new Builder().frontLEDsOn((lEDsSettings0 == null ? false : lEDsSettings0.areFrontLEDsOn())).rearLEDsOn((lEDsSettings0 == null ? false : lEDsSettings0.areRearLEDsOn()));
        if(lEDsSettings0 != null) {
            z1 = lEDsSettings0.isStatusIndicatorOn();
        }
        return lEDsSettings$Builder0.statusIndicatorOn(z1).beaconsOn(z);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.led.LedMenuContract$Presenter
    public Observable kO(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.led.LedMenuContract$Presenter
    public Observable kP(int v) {
    }

    public static Boolean lambda$XdjdtJaRNjiPPcAYQFF1QOn4FRU(Object object0) {
        return LedMenuPresenter.at(object0);
    }

    public static Boolean lambda$qI1PcbTfzx1QIsHC94R-tzU8Gu0(Object object0) {
        return LedMenuPresenter.au(object0);
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

