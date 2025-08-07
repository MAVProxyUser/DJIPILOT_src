package org.bouncycastle.tsp;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;
import org.bouncycastle.asn1.tsp.TimeStampResp;

public class TimeStampResponse {
    TimeStampResp resp;
    TimeStampToken timeStampToken;

    public TimeStampResponse(InputStream inputStream0) throws TSPException, IOException {
    }

    public TimeStampResponse(TimeStampResp timeStampResp0) throws TSPException, IOException {
    }

    public TimeStampResponse(byte[] arr_b) throws TSPException, IOException {
    }

    public byte[] getEncoded() throws IOException {
    }

    public PKIFailureInfo getFailInfo() {
    }

    public int getStatus() {
    }

    public String getStatusString() {
    }

    public TimeStampToken getTimeStampToken() {
    }

    private static TimeStampResp readTimeStampResp(InputStream inputStream0) throws IOException, TSPException {
    }

    public void validate(TimeStampRequest timeStampRequest0) throws TSPException {
    }
}

