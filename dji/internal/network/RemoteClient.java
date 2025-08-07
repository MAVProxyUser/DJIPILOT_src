package dji.internal.network;

import dji.thirdparty.retrofit2.Call;
import dji.thirdparty.retrofit2.http.Body;
import dji.thirdparty.retrofit2.http.Multipart;
import dji.thirdparty.retrofit2.http.POST;
import dji.thirdparty.retrofit2.http.Part;
import dji.thirdparty.retrofit2.http.Query;
import java.util.List;

public interface RemoteClient {
    public static final String jGB;
    public static final String jGC;
    public static final String jGD;
    public static final String jGE;
    public static final String jGF;

    Call Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, int arg2, String arg3);

    Call Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, String arg2, String arg3, String arg4, String arg5, String arg6);

    @Multipart
    @POST("upload")
    Call Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(@Part dji.thirdparty.okhttp3.MultipartBody.Part arg1, @Query("type") String arg2, @Query("installId") String arg3, @Query("hash") String arg4);

    @POST("events")
    Call fN(@Body List arg1);

    Call wg(String arg1);
}

