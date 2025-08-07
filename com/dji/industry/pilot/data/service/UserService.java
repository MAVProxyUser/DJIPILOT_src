package com.dji.industry.pilot.data.service;

import io.reactivex.Single;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

public interface UserService {
    @FormUrlEncoded
    @POST("apis/apprest/v1/check_code")
    Single checkSmsCode(@Field("areaCode") String arg1, @Field("phone") String arg2, @Field("smsCode") String arg3, @Field("smsType") String arg4);

    @FormUrlEncoded
    @POST("apis/apprest/v1/check_weak_password")
    Single checkWeakPassword(@Field("password") String arg1);

    Single getUserByToken(String arg1);

    Single login(String arg1, String arg2, String arg3, String arg4, String arg5);

    Single loginByEmail(String arg1, String arg2, String arg3, String arg4);

    Single loginByMobile(String arg1, String arg2, String arg3, String arg4, String arg5);

    Single logout(String arg1, String arg2);

    Single registerByEmail(String arg1, String arg2, String arg3, boolean arg4, String arg5, String arg6);

    Single registerByMobile(String arg1, String arg2, String arg3, String arg4);

    Single resetPasswordByMobile(String arg1, String arg2, String arg3, String arg4, String arg5);

    Single sendSmsCode(String arg1, String arg2, String arg3, String arg4);

    Single validateToken(String arg1);
}

