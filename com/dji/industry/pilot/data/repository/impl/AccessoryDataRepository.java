package com.dji.industry.pilot.data.repository.impl;

import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.data.repository.ComponentDataRepository;
import com.dji.industry.pilot.data.repository.object.Speaker;
import dji.keysdk.AccessoryAggregationKey;
import io.reactivex.Observable;

public class AccessoryDataRepository extends ComponentDataRepository implements AccessoryRepository {
    private Speaker cQy;

    private static Boolean F(Object object0) throws Exception {
    }

    private static Boolean G(Object object0) throws Exception {
        return Boolean.valueOf(((Boolean)object0).booleanValue());
    }

    private static Boolean H(Object object0) throws Exception {
    }

    private static Boolean I(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.AccessoryRepository
    public Speaker abt() {
    }

    @Override  // com.dji.industry.pilot.data.repository.AccessoryRepository
    public Observable abu() {
    }

    @Override  // com.dji.industry.pilot.data.repository.AccessoryRepository
    public Observable abv() {
    }

    @Override  // com.dji.industry.pilot.data.repository.AccessoryRepository
    public Observable abw() {
    }

    @Override  // com.dji.industry.pilot.data.repository.AccessoryRepository
    public Observable abx() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessoryAggregationKey.createRTKDongleKey("Connection")).map(-..Lambda.AccessoryDataRepository.IaXD6y9ETRV6QsY3jkH1GCzrtbI.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.data.repository.AccessoryRepository
    public boolean aby() {
        return ((Boolean)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessoryAggregationKey.createRTKDongleKey("Connection"), Boolean.valueOf(false))).booleanValue();
    }

    public static Boolean lambda$4OhnHET5dsszf5Eef3h3hc2MkJM(Object object0) {
    }

    public static Boolean lambda$IaXD6y9ETRV6QsY3jkH1GCzrtbI(Object object0) {
    }

    public static Boolean lambda$pVGW2JzGl22MvD8t1aPHInQQbgQ(Object object0) {
    }
}

