package com.loc;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.location.AMapLocationClientOption;
import java.util.List;
import org.json.JSONObject;

public final class ek {
    private StringBuilder a;
    private AMapLocationClientOption b;

    public ek() {
        this.a = new StringBuilder();
        this.b = new AMapLocationClientOption();
    }

    private void a(dw dw0, String s, String s1, String s2, String s3, String s4, String s5, String s6) {
    }

    public final dw a(dw dw0, byte[] arr_b, dq dq0) {
    }

    public final dw a(String s) {
    }

    public final dw a(String s, Context context0, ba ba0, dq dq0) {
        dw dw0 = new dw("");
        dw0.setErrorCode(7);
        StringBuffer stringBuffer0 = new StringBuffer();
        try {
            stringBuffer0.append("#SHA1AndPackage#");
            stringBuffer0.append(k.e(context0));
            String s1 = (String)((List)ba0.b.get("gsid")).get(0);
            if(!TextUtils.isEmpty(s1)) {
                stringBuffer0.append("#gsid#");
                stringBuffer0.append(s1);
            }
            String s2 = ba0.c;
            if(!TextUtils.isEmpty(s2)) {
                stringBuffer0.append("#csid#" + s2);
            }
        }
        catch(Throwable unused_ex) {
        }
        try {
            JSONObject jSONObject0 = new JSONObject(s);
            boolean z = jSONObject0.has("status");
            if(z) {
                if(jSONObject0.has("info")) {
                    goto label_22;
                }
                goto label_16;
            }
            else {
            label_16:
                dq0.f("#0702");
                StringBuilder stringBuilder0 = this.a;
                stringBuilder0.append("json is error:");
                stringBuilder0.append(s);
                stringBuilder0.append(stringBuffer0);
                stringBuilder0.append("#0702");
            }
        label_22:
            String s3 = jSONObject0.getString("status");
            String s4 = jSONObject0.getString("info");
            String s5 = jSONObject0.getString("infocode");
            if("0".equals(s3)) {
                dq0.f("#0701");
                StringBuilder stringBuilder1 = this.a;
                stringBuilder1.append("auth fail:");
                stringBuilder1.append(s4);
                stringBuilder1.append(stringBuffer0);
                stringBuilder1.append("#0701");
                er.a(ba0.d, s5, s4);
            }
        }
        catch(Throwable throwable0) {
            dq0.f("#0703");
            StringBuilder stringBuilder2 = this.a;
            stringBuilder2.append("json exception error:");
            stringBuilder2.append(throwable0.getMessage());
            stringBuilder2.append(stringBuffer0);
            stringBuilder2.append("#0703");
            en.a(throwable0, "parser", "paseAuthFailurJson");
        }
        dw0.setLocationDetail(this.a.toString());
        if(this.a.length() > 0) {
            this.a.delete(0, this.a.length());
        }
        return dw0;
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption0) {
    }

    private static String b(String s) {
    }
}

