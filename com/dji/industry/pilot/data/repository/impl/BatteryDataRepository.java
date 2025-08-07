package com.dji.industry.pilot.data.repository.impl;

import com.dji.industry.pilot.data.repository.BatteryRepository;
import com.dji.industry.pilot.data.repository.ComponentDataRepository;
import dji.common.battery.BatteryOverview;
import dji.keysdk.BatteryKey;
import io.reactivex.Observable;

public class BatteryDataRepository extends ComponentDataRepository implements BatteryRepository {
    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.BatteryRepository
    public Observable acx() {
    }

    @Override  // com.dji.industry.pilot.data.repository.BatteryRepository
    public Integer acy() {
        Object object0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryKey.createBatteryAggregationKey("Overviews"), null);
        return (object0 instanceof BatteryOverview[]) ? ((int)((BatteryOverview[])object0).length) : ((int)1);
    }

    @Override  // com.dji.industry.pilot.data.repository.BatteryRepository
    public Observable ku(int v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.BatteryRepository
    public Observable kv(int v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.BatteryRepository
    public Observable kw(int v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.BatteryRepository
    public Observable kx(int v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.BatteryRepository
    public Boolean ky(int v) {
    }

    public static Boolean lambda$jyp_cGczSCCMDu7J5NCSWPXx4xw(int v, Object object0) {
    }
}

