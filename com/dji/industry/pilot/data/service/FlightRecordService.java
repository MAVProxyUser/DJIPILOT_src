package com.dji.industry.pilot.data.service;

import com.dji.industry.pilot.data.service.dto.FlightRecordDeleteObject;
import io.reactivex.Single;
import okhttp3.MultipartBody.Part;
import okhttp3.RequestBody;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.Streaming;

public interface FlightRecordService {
    Single checkUploadArea(String arg1, double arg2, double arg3);

    Single delete(FlightRecordDeleteObject arg1);

    @GET("flight/zipdownload")
    @Streaming
    Single download(@Query("token") String arg1, @Query("filename") String arg2);

    @FormUrlEncoded
    @POST("flight/overview")
    Single getOverview(@Field("token") String arg1);

    Single getOverviewRange(String arg1);

    Single getRecordList(String arg1, int arg2, int arg3);

    Single getUserLevelProfile(String arg1);

    Single uploadInfo(RequestBody arg1, RequestBody arg2, Part arg3);

    Single uploadZip(RequestBody arg1, RequestBody arg2, Part arg3);
}

