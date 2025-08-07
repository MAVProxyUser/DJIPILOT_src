package dji.internal.rtk.networkservice;

import dji.internal.rtk.networkservice.cache.model.RtkRequestModel;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.retrofit2.http.Body;
import dji.thirdparty.retrofit2.http.POST;

public interface RtkService {
    Single activatedRtkPlanA(RtkRequestModel arg1);

    Single activatedRtkPlanB(RtkRequestModel arg1);

    Single checkRtkOrder(String arg1);

    Single fetchDssInfo(String arg1, int arg2, String arg3);

    Single newOrder(RtkRequestModel arg1);

    Single paymentNotification(String arg1);

    @POST("api/web/v2/rtk/orders/renew")
    Single renewOrder(@Body RtkRequestModel arg1);
}

