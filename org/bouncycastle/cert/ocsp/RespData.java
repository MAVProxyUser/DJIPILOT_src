package org.bouncycastle.cert.ocsp;

import java.util.Date;
import org.bouncycastle.asn1.ocsp.ResponseData;
import org.bouncycastle.asn1.x509.Extensions;

public class RespData {
    private ResponseData data;

    public RespData(ResponseData responseData0) {
        this.data = responseData0;
    }

    public Date getProducedAt() {
    }

    public RespID getResponderId() {
    }

    public Extensions getResponseExtensions() {
    }

    public SingleResp[] getResponses() {
    }

    public int getVersion() {
    }
}

