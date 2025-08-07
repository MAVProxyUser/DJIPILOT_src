package com.dji.industry.pilot.homepage;

import android.content.Context;
import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.interactor.UpgradeInteractor;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class HomePresenter_Factory implements Factory {
    private final Provider csT;
    private final Provider csV;
    private final Provider csW;
    private final Provider csX;
    private final Provider csw;
    private final Provider csx;
    private final Provider csy;
    private final Provider dBH;
    private final Provider dEc;
    private final Provider dFo;
    private final Provider dQN;
    private final Provider dSP;
    private final Provider dYM;
    private final Provider dbk;
    private final Provider deD;
    private final Provider dga;
    private final Provider dzy;
    private final Provider eGi;
    private final Provider eGj;
    private final Provider eGk;
    private final Provider eGl;
    private final Provider edT;

    public HomePresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21) {
        this.dBH = provider0;
        this.csT = provider1;
        this.eGi = provider2;
        this.csx = provider3;
        this.dYM = provider4;
        this.dzy = provider5;
        this.dEc = provider6;
        this.csX = provider7;
        this.csV = provider8;
        this.dQN = provider9;
        this.csW = provider10;
        this.csw = provider11;
        this.edT = provider12;
        this.eGj = provider13;
        this.csy = provider14;
        this.eGk = provider15;
        this.eGl = provider16;
        this.deD = provider17;
        this.dSP = provider18;
        this.dga = provider19;
        this.dFo = provider20;
        this.dbk = provider21;
    }

    public static HomePresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21) {
    }

    public static HomePresenter aSA() {
    }

    public HomePresenter aSz() {
        HomePresenter homePresenter0 = HomePresenter_Factory.aSA();
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((Context)this.dBH.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((View)this.csT.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((UpgradeInteractor)this.eGi.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((AircraftInteractor)this.csx.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((AirLinkInteractor)this.dYM.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((CameraInteractor)this.dzy.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((GimbalInteractor)this.dEc.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((ActivationInteractor)this.csX.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((UserRepository)this.csV.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((FlightHubInteractor)this.dQN.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((FlightControllerInteractor)this.csW.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((RemoteControllerInteractor)this.csw.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((KeyManagerDataRepository)this.edT.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((PayloadDataRepository)this.eGj.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((DataLockerRepository)this.csy.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((AccessoryRepository)this.eGk.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((MissionFlightInteractor)this.eGl.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((UpgradeSelfRepository)this.deD.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((DatabaseUpgradeManager)this.dSP.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((FirmwareUpgradeRepository)this.dga.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((CameraRepository)this.dFo.get()));
        HomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(homePresenter0, ((DiagnosticRepository)this.dbk.get()));
        return homePresenter0;
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.aSz();
    }
}

