package com.dji.industry.pilot.domain.interactor;

import com.dji.industry.pilot.domain.model.FlyRecord;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import com.dji.industry.pilot.domain.repository.FlightHubRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;

public class FlightHubInteractor {
    private FlightHubRepository dkm;
    private RemoteControllerRepository dkn;

    public FlightHubInteractor(FlightHubRepository flightHubRepository0, RemoteControllerRepository remoteControllerRepository0) {
    }

    static RemoteControllerRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubInteractor flightHubInteractor0) {
        return flightHubInteractor0.dkn;
    }

    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, String s1, String s2) {
        return this.dkm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, s, s1, s2);
    }

    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyRecord flyRecord0) {
    }

    public Single afd() {
    }

    public void afg() {
    }

    public boolean aoI() {
    }

    public Single br(boolean z) {
    }

    public Single bt(boolean z) {
        return this.dkm.bt(z);
    }

    public void bu(boolean z) {
    }

    public Single ct(boolean z) {

        class com.dji.industry.pilot.domain.interactor.FlightHubInteractor.1 implements Function {
            final FlightHubInteractor dko;

            com.dji.industry.pilot.domain.interactor.FlightHubInteractor.1() {
                FlightHubInteractor.this = flightHubInteractor0;
                super();
            }

            public SingleSource Kkkk(Boolean boolean0) throws Exception {
                return boolean0.booleanValue() ? FlightHubInteractor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubInteractor.this).Zp().onErrorReturnItem(RemoteControllerMode.MASTER).map(new Function() {
                    final com.dji.industry.pilot.domain.interactor.FlightHubInteractor.1 dkp;

                    {
                        com.dji.industry.pilot.domain.interactor.FlightHubInteractor.1.this = flightHubInteractor$10;
                        super();
                    }

                    public Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.Function
                    public Object apply(Object object0) throws Exception {
                        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((RemoteControllerMode)object0));
                    }
                }).single(Boolean.valueOf(true)) : Single.fE(Boolean.valueOf(false));
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Kkkk(((Boolean)object0));
            }
        }

    }

    public String eO(String s) {
    }

    public Single eQ(String s) {
    }

    public Single eR(String s) {
    }

    public Single eS(String s) {
    }

    public Single eT(String s) {
    }

    public Single kR(int v) {
        return this.dkm.kR(v);
    }
}

