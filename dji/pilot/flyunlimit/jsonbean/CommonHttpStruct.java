package dji.pilot.flyunlimit.jsonbean;

import android.text.TextUtils;
import com.dji.frame.util.V_JsonUtil;
import dji.pilot.flyunlimit.util.HttpJsonParseHelper;
import dji.thirdparty.okhttp3.Response;
import org.json.JSONObject;

public class CommonHttpStruct {
    private static final String DATA_SECTION;
    private static final String ERROR_SECTION;
    private static final String META_SECTION;
    public String data;
    public CommonHttpError error;
    public String meta;

    public static CommonHttpStruct parseFromJson(String s) {
        JSONObject jSONObject0 = HttpJsonParseHelper.zR(s);
        CommonHttpStruct commonHttpStruct0 = new CommonHttpStruct();
        commonHttpStruct0.meta = HttpJsonParseHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jSONObject0, "meta");
        commonHttpStruct0.data = HttpJsonParseHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jSONObject0, "data");
        String s1 = HttpJsonParseHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jSONObject0, "error");
        if(!TextUtils.isEmpty(s1)) {
            commonHttpStruct0.error = (CommonHttpError)V_JsonUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s1, CommonHttpError.class);
        }
        return commonHttpStruct0;
    }

    public static CommonHttpStruct parseFromResponse(Response response0) {
    }
}

