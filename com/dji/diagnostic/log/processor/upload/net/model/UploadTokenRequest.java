package com.dji.diagnostic.log.processor.upload.net.model;

import com.dji.service.SignatureUtil;
import java.security.SignatureException;

public class UploadTokenRequest {
    private final String bZW;
    public String bZX;
    public String signature;
    public String token;

    public UploadTokenRequest(String s) {
        this.bZW = "OZR5M6mB28x&88hGId2$JiEIhhfKlqVC";
        this.bZX = "hmsLog";
        this.token = s;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.token);
        stringBuilder0.append(this.bZX);
        try {
            this.signature = SignatureUtil.Kkkkkkkkkkkkkkkkkk(stringBuilder0.toString(), "OZR5M6mB28x&88hGId2$JiEIhhfKlqVC");
        }
        catch(SignatureException signatureException0) {
            signatureException0.printStackTrace();
        }
    }
}

