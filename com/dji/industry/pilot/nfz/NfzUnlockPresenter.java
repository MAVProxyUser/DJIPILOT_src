package com.dji.industry.pilot.nfz;

import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.common.flightcontroller.flyzone.FlyZoneInformation;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

public class NfzUnlockPresenter implements Presenter {
    FlightControllerInteractor csP;
    FlyZoneRepository dtk;
    private Map gal;

    @Inject
    public NfzUnlockPresenter() {
        this.gal = new HashMap();
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwww(List list0, String s) throws Exception {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone customUnlockZone0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, String s) throws Exception {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone customUnlockZone0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation flyZoneInformation0) {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation flyZoneInformation0, boolean z) {
        return this.dtk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyZoneInformation0, z).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public Observable aBz() {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public Observable afD() {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public Observable afw() {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public Observable afx() {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public Observable afy() {
    }

    private List bs(List list0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public Observable bwZ() {
        return this.csP.aed().observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public Observable bxa() {
        return this.afw().map(new -..Lambda.NfzUnlockPresenter.70qyAC8ulTiNHRVgrh2zvAUkAEU(this)).onErrorReturnItem(new ArrayList()).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public Observable bxb() {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public Observable bxc() {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public Observable bxd() {
        return this.csP.aed().observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public String cf(Object object0) {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public boolean isConnected() {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzContract$Presenter
    public boolean isFlying() {
    }

    public static List lambda$70qyAC8ulTiNHRVgrh2zvAUkAEU(NfzUnlockPresenter nfzUnlockPresenter0, List list0) {
    }

    public static List lambda$jgp4RdqAbuuuj3AaskDD_z6VXfI(NfzUnlockPresenter nfzUnlockPresenter0, List list0, List list1, String s) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

