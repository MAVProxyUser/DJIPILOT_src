package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.common.utils.CaseInsensitiveHashMap;
import com.alibaba.sdk.android.oss.model.OSSResult;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.zip.CheckedInputStream;
import okhttp3.Response;

public abstract class AbstractResponseParser implements ResponseParser {
    @Override  // com.alibaba.sdk.android.oss.internal.ResponseParser
    public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0) throws IOException {
    }

    private CaseInsensitiveHashMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Response response0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0) {
    }

    abstract OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage arg1, OSSResult arg2) throws Exception;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSResult oSSResult0, ResponseMessage responseMessage0) {
        InputStream inputStream0 = responseMessage0.yt().getContent();
        if(inputStream0 != null && ((inputStream0 instanceof CheckedInputStream))) {
            oSSResult0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long.valueOf(((CheckedInputStream)inputStream0).getChecksum().getValue()));
        }
        String s = (String)responseMessage0.getHeaders().get("x-oss-hash-crc64ecma");
        if(s != null) {
            oSSResult0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long.valueOf(new BigInteger(s).longValue()));
        }
    }

    public boolean xR() {
    }
}

