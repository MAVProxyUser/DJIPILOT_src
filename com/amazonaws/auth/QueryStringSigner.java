package com.amazonaws.auth;

import com.amazonaws.Request;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map.Entry;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;

public class QueryStringSigner extends AbstractAWSSigner implements Signer {
    private Date overriddenDate;

    @Override  // com.amazonaws.auth.AbstractAWSSigner
    protected void addSessionCredentials(Request request0, AWSSessionCredentials aWSSessionCredentials0) {
        request0.addParameter("SecurityToken", aWSSessionCredentials0.getSessionToken());
    }

    private String calculateStringToSignV1(Map map0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        TreeMap treeMap0 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        treeMap0.putAll(map0);
        for(Object object0: treeMap0.entrySet()) {
            stringBuilder0.append(((String)((Map.Entry)object0).getKey()));
            stringBuilder0.append(((String)((Map.Entry)object0).getValue()));
        }
        return stringBuilder0.toString();
    }

    private String calculateStringToSignV2(Request request0) {
    }

    private String getCanonicalizedResourcePath(Request request0) {
        String s = request0.getEndpoint().getPath() == null ? "" : "" + request0.getEndpoint().getPath();
        if(request0.getResourcePath() != null) {
            if(s.length() > 0 && !s.endsWith("/") && !request0.getResourcePath().startsWith("/")) {
                s = s + "/";
            }
            s = s + request0.getResourcePath();
        }
        else if(!s.endsWith("/")) {
            s = s + "/";
        }
        if(!s.startsWith("/")) {
            s = "/" + s;
        }
        return s.startsWith("//") ? s.substring(1) : s;
    }

    private String getFormattedTimestamp(int v) {
        SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss.SSS\'Z\'");
        simpleDateFormat0.setTimeZone(TimeZone.getTimeZone("UTC"));
        Date date0 = this.overriddenDate;
        return date0 == null ? simpleDateFormat0.format(this.getSignatureDate(v)) : simpleDateFormat0.format(date0);
    }

    void overrideDate(Date date0) {
        this.overriddenDate = date0;
    }

    @Override  // com.amazonaws.auth.Signer
    public void sign(Request request0, AWSCredentials aWSCredentials0) {
    }

    public void sign(Request request0, SignatureVersion signatureVersion0, SigningAlgorithm signingAlgorithm0, AWSCredentials aWSCredentials0) {
    }
}

