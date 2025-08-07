package dji.internal.rtk.networkservice;

import dji.internal.rtk.networkservice.cache.model.RtkRequestModelV1;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.retrofit2.http.Body;
import dji.thirdparty.retrofit2.http.POST;

public interface RtkServiceV1 {
    public static final String URL_PATH;

    Single activateRtk(String arg1, String arg2);

    Single checkRtkOrder(String arg1);

    @POST("api/web/v1/rtk/orders")
    Single newOrder(@Body RtkRequestModelV1 arg1);

    Single paymentNotification(String arg1);
}

