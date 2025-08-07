package com.dji.industry.pilot.data.mock;

import com.dji.industry.pilot.data.repository.RemoteControllerDataRepository;
import com.dji.industry.pilot.domain.model.RcMasterSlaverState;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import io.reactivex.Observable;
import javax.inject.Inject;

public class MockRemoteControllerDataRepository extends RemoteControllerDataRepository {
    private static RemoteControllerMode cKZ;
    private static RcMasterSlaverState cLa;
    MockSDCardKeyManagerDataRepository cLb;

    static {
    }

    @Inject
    public MockRemoteControllerDataRepository() {
        MockRemoteControllerDataRepository.cLa.gC("1234");
        MockRemoteControllerDataRepository.cLa.setMasterId("4321");
        MockRemoteControllerDataRepository.cLa.setIsConnected(false);
        MockRemoteControllerDataRepository.cLa.gG("123456");
        MockRemoteControllerDataRepository.cLa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockRemoteControllerDataRepository.cKZ);
    }

    @Override  // com.dji.industry.pilot.data.repository.RemoteControllerDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.RemoteControllerDataRepository
    public Observable Zp() {
        return Observable.just(MockRemoteControllerDataRepository.cKZ);
    }

    @Override  // com.dji.industry.pilot.data.repository.RemoteControllerDataRepository
    public Observable Zq() {
        return Observable.just(Boolean.valueOf(true));
    }

    @Override  // com.dji.industry.pilot.data.repository.RemoteControllerDataRepository
    public Observable Zr() {
        return Observable.just(Boolean.valueOf(true));
    }

    @Override  // com.dji.industry.pilot.data.repository.RemoteControllerDataRepository
    public Observable Zs() {
        MockRemoteControllerDataRepository.cLa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockRemoteControllerDataRepository.cKZ);
        return Observable.just(MockRemoteControllerDataRepository.cLa);
    }

    @Override  // com.dji.industry.pilot.data.repository.RemoteControllerDataRepository
    public boolean isConnected() {
        return true;
    }
}

