package dji.fscore.jni.http;

import android.content.Context;
import com.dji.api.FlyForbidHttpApi;
import dji.midware.broadcastReceivers.DJINetWorkReceiver;
import dji.midware.data.forbid.util.FlyforbidUtils;
import dji.midware.util.ContextUtil;
import dji.midware.util.NetworkUtils;
import dji.pilot.flyunlimit.util.FlyfrbHttpHelper;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.HttpUrl;
import dji.thirdparty.okhttp3.Request.Builder;
import dji.thirdparty.okhttp3.RequestBody;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
import java.util.Map.Entry;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class JNIHttpHelper {
    public static void callHttpMethod(String s, String s1, String s2, String s3, boolean z, JNIHttpCommonCallback jNIHttpCommonCallback0) {
        String s4 = "";
        if(!NetworkUtils.isOnline()) {
            jNIHttpCommonCallback0.onResult("", "", JNIHttpErrorCode.NO_NETWORKING);
            return;
        }
        Context context0 = ContextUtil.getContext();
        if(!DJINetWorkReceiver.cR(context0)) {
            jNIHttpCommonCallback0.onResult("", "", JNIHttpErrorCode.NO_NETWORKING);
            return;
        }
        String s5 = FlyForbidHttpApi.Wwwwwwwwwwwwwwwwwwwwwwwww(new String[]{s});
        Map map0 = JNIHttpHelper.generateParamsMap(s2, s3);
        Builder request$Builder0 = new Builder();
        HttpUrl httpUrl0 = HttpUrl.parse(s5);
        if(s1.equals("GET")) {
            dji.thirdparty.okhttp3.HttpUrl.Builder httpUrl$Builder0 = HttpUrl.parse(s5).newBuilder();
            for(Object object0: map0.entrySet()) {
                httpUrl$Builder0.addQueryParameter(((String)((Map.Entry)object0).getKey()), ((String)((Map.Entry)object0).getValue()));
            }
            httpUrl0 = httpUrl$Builder0.build();
        }
        else if(s1.equals("POST")) {
            JSONObject jSONObject0 = new JSONObject();
            try {
                for(Object object1: map0.entrySet()) {
                    jSONObject0.put(((String)((Map.Entry)object1).getKey()), ((Map.Entry)object1).getValue());
                }
            }
            catch(JSONException jSONException0) {
                jSONException0.printStackTrace();
            }
            if(jSONObject0.length() != 0) {
                s2 = "" + jSONObject0.toString();
            }
            s4 = s2;
            request$Builder0.post(RequestBody.create(FlyfrbHttpHelper.lzE, s4));
        }
        FlyfrbHttpHelper.PH().newCall(FlyfrbHttpHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(request$Builder0, httpUrl0, s1, FlyforbidUtils.getCurTimeStamp(context0), s4).build()).enqueue(new Callback(jNIHttpCommonCallback0, z) {
            final JNIHttpCommonCallback val$callback;
            final boolean val$checkResponseSign;

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
            }
        });
    }

    private static Map generateParamsMap(String s, String s1) {
    }

    public static native void native_HttpCallback(long arg0, String arg1, String arg2, JNIHttpErrorCode arg3) {
    }

    public static native void native_testHttpCallback() {
    }
}

