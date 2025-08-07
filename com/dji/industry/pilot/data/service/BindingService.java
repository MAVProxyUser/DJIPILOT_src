package com.dji.industry.pilot.data.service;

import com.dji.industry.pilot.data.service.converter.ResponseCode;
import com.dji.industry.pilot.data.service.converter.ResponseData;
import com.dji.industry.pilot.data.service.converter.ResponseMessage;
import io.reactivex.Single;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface BindingService {
    @ResponseCode("status")
    @ResponseData("result")
    @ResponseMessage("msg")
    @FormUrlEncoded
    @POST("bind_service/authentication")
    Single authentication(@Field("mobile_phone_number") String arg1, @Field("code") String arg2);

    Single directBind(String arg1, String arg2, String arg3);

    Single getCountryCode();

    @ResponseCode("status")
    @ResponseData("result")
    @ResponseMessage("msg")
    @GET("bind_service/verification")
    Single sendSmsCode(@Query("mobile_phone_number") String arg1, @Query("time") String arg2, @Query("signature") String arg3);

    Single verification(String arg1, String arg2, String arg3, String arg4, String arg5);
}

