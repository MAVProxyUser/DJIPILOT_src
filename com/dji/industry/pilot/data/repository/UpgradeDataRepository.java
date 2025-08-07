package com.dji.industry.pilot.data.repository;

import com.dji.industry.pilot.data.entity.UpgradeRequestModel;
import com.dji.industry.pilot.data.exception.NotSupportException;
import com.dji.industry.pilot.data.exception.ParamsException;
import com.dji.industry.pilot.data.service.ServiceFactory;
import com.dji.industry.pilot.data.service.config.UpgradeConfig;
import com.dji.industry.pilot.data.utils.EncryptUtil;
import com.dji.industry.pilot.domain.model.AppUpgrade;
import com.dji.industry.pilot.domain.model.UpgradeRequest;
import com.dji.industry.pilot.domain.repository.UpgradeRepository;
import com.google.gson.Gson;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import retrofit2.Response;

public class UpgradeDataRepository implements UpgradeRepository {
    private static AppUpgrade Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Response response0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UpgradeRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeRequest upgradeRequest0) {
        if(upgradeRequest0 == null) {
            return Observable.error(new ParamsException("Param request is null"));
        }
        if(this.ahu()) {
            return Observable.error(new NotSupportException("devices not support"));
        }
        UpgradeRequestModel upgradeRequestModel0 = UpgradeRequestModel.toModel(upgradeRequest0);
        String s = new Gson().toJson(upgradeRequestModel0);
        Scheduler scheduler0 = Schedulers.ekL();
        return ServiceFactory.getInstance().aiU().getUpgradeInfo(upgradeRequestModel0, EncryptUtil.fA((s + UpgradeConfig.getInstance().aja()))).map(-..Lambda.UpgradeDataRepository.krZgFXVWZNr6oCbtc9khwIRPxvM.INSTANCE).subscribeOn(scheduler0);
    }

    private boolean ahu() {
    }
}

