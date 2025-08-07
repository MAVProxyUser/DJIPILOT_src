package dji.internal.flighthub;

import dji.log.DJILog;
import dji.thirdparty.okhttp3.FormBody;
import dji.thirdparty.okhttp3.Interceptor.Chain;
import dji.thirdparty.okhttp3.Interceptor;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;

public class FlightHubAuthInterceptor implements Interceptor {
    private static final String jwO;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FormBody formBody0) {
        if(formBody0 == null) {
            DJILog.e("fh", "Request body is null", new Object[0]);
            return;
        }
        for(int v = 0; v < formBody0.size(); ++v) {
            DJILog.e("fh", "Request body:{name:" + formBody0.name(v) + ",value:" + formBody0.value(v) + "}", new Object[0]);
        }
    }

    @Override  // dji.thirdparty.okhttp3.Interceptor
    public Response intercept(Chain interceptor$Chain0) throws IOException {
    }
}

