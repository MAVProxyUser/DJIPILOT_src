package com.dji.industry.pilot.data.service;

import com.dji.industry.pilot.data.entity.UpgradeRequestModel;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface UpgradeService {
    @POST("app/upgrade/public/check")
    Observable getUpgradeInfo(@Body UpgradeRequestModel arg1, @Header("adhoc-sign") String arg2);
}

