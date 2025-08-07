package com.dji.industry.pilot.data.service.interceptor;

import com.dji.industry.pilot.data.service.ServiceFactory;
import com.dji.industry.pilot.data.service.config.FlightHubConfig;
import com.dji.industry.pilot.data.utils.EncryptUtil;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import okhttp3.FormBody;
import okhttp3.Interceptor.Chain;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request.Builder;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;

public class FlightHubAuthInterceptor implements Interceptor {
    private String cOB;
    private static final String cUd;
    private static final String cUe;
    private static final String cUf;
    private static final String cUg;

    public FlightHubAuthInterceptor(String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FormBody formBody0) {
    }

    @Override  // okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
        Builder request$Builder0 = interceptor$Chain0.request().newBuilder();
        Request request0 = request$Builder0.build();
        RequestBody requestBody0 = request0.body();
        if(request0.url().toString().contains("flying_record_upload/")) {
            Buffer buffer0 = new Buffer();
            requestBody0.writeTo(buffer0);
            Charset charset0 = Charset.forName("UTF-8");
            MediaType mediaType0 = requestBody0.contentType();
            if(mediaType0 != null) {
                charset0 = mediaType0.charset(charset0);
            }
            request$Builder0.addHeader("sign", EncryptUtil.OO0000000(buffer0.readString(charset0), ServiceFactory.Kkkkkkkkkkkkkkkkkkkkkkkkkk(FlightHubConfig.class)).toLowerCase());
            request$Builder0.addHeader("keyFlag", FlightHubConfig.getInstance().ajh());
            request$Builder0.addHeader("pilot-id", this.cOB);
            return interceptor$Chain0.proceed(request$Builder0.build());
        }
        if((requestBody0 instanceof FormBody)) {
            FormBody formBody0 = (FormBody)request0.body();
            okhttp3.FormBody.Builder formBody$Builder0 = new okhttp3.FormBody.Builder();
            HashMap hashMap0 = new HashMap();
            for(int v = 0; v < formBody0.size(); ++v) {
                hashMap0.put(formBody0.name(v), formBody0.value(v));
                formBody$Builder0.addEncoded(formBody0.encodedName(v), formBody0.encodedValue(v));
            }
            hashMap0.put("sign", "");
            long v1 = System.currentTimeMillis();
            hashMap0.put("t", Long.valueOf(v1));
            hashMap0.put("keyFlag", ServiceFactory.Kkkkkkkkkkkkkkkkkkkkkkkkk(FlightHubConfig.class));
            formBody$Builder0.addEncoded("sign", EncryptUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hashMap0, ServiceFactory.Www(FlightHubConfig.class)).toLowerCase());
            formBody$Builder0.addEncoded("t", String.valueOf(v1));
            formBody$Builder0.addEncoded("keyFlag", ServiceFactory.Kkkkkkkkkkkkkkkkkkkkkkkkk(FlightHubConfig.class));
            if(request0.method().toUpperCase().equals("PUT")) {
                request$Builder0.put(formBody$Builder0.build());
                return interceptor$Chain0.proceed(request$Builder0.build());
            }
            if(request0.method().toUpperCase().equals("POST")) {
                request$Builder0.post(formBody$Builder0.build());
                return interceptor$Chain0.proceed(request$Builder0.build());
            }
            if(request0.method().toUpperCase().equals("DELETE")) {
                request$Builder0.delete(formBody$Builder0.build());
                return interceptor$Chain0.proceed(request$Builder0.build());
            }
            if(request0.method().toUpperCase().equals("PATCH")) {
                request$Builder0.patch(formBody$Builder0.build());
                return interceptor$Chain0.proceed(request$Builder0.build());
            }
            request$Builder0.delete();
        }
        return interceptor$Chain0.proceed(request$Builder0.build());
    }
}

