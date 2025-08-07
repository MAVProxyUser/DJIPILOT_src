package dji.internal.flighthub;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.retrofit2.http.Field;
import dji.thirdparty.retrofit2.http.FieldMap;
import dji.thirdparty.retrofit2.http.FormUrlEncoded;
import dji.thirdparty.retrofit2.http.POST;
import java.util.Map;

public interface FlightHubService {
    Single Kkkkkkkkkkkkkkk(String arg1, String arg2, String arg3);

    Single Kkkkkkkkkkkkkkkk(String arg1, String arg2, String arg3);

    Single Kkkkkkkkkkkkkkkkk(String arg1, String arg2, String arg3);

    @FormUrlEncoded
    @POST("/sdk/v1/getPlayUrl")
    Single Kkkkkkkkkkkkkkkkkk(@Field("sn") String arg1, @Field("t") String arg2, @Field("sign") String arg3);

    @FormUrlEncoded
    @POST("/sdk/v1/unBindDevice")
    Single Kkkkkkkkkkkkkkkkkkk(@Field("sn") String arg1, @Field("t") String arg2, @Field("sign") String arg3);

    @FormUrlEncoded
    @POST("/sdk/v1/getFlightPath")
    Single Kkkkkkkkkkkkkkkkkkkk(@Field("orderID") String arg1, @Field("t") String arg2, @Field("sign") String arg3);

    Single Mmmmmm(String arg1, String arg2);

    Single Mmmmmmm(String arg1, String arg2);

    Single Mmmmmmmm(String arg1, String arg2);

    Single Wwwwwww(Map arg1);

    @FormUrlEncoded
    @POST("/sdk/v1/getAuthToken")
    Single Wwwwwwww(@FieldMap Map arg1);

    Single Wwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, String arg2, String arg3, String arg4, String arg5);

    Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, float arg2, double arg3, double arg4, String arg5, String arg6);

    @FormUrlEncoded
    @POST("/sdk/v1/reportAirInfo")
    Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(@Field("sn") String arg1, @Field("device") String arg2, @Field("latitude") double arg3, @Field("longitude") double arg4, @Field("height") float arg5, @Field("speed") double arg6, @Field("yaw") float arg7, @Field("orderID") String arg8, @Field("date") String arg9, @Field("t") String arg10, @Field("sign") String arg11);

    Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, String arg2, String arg3, String arg4, String arg5, String arg6);
}

