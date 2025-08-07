package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import com.amazonaws.Request;
import com.amazonaws.logging.Log;
import com.amazonaws.util.StringUtils;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;
import java.util.TreeMap;

public class AWS3Signer extends AbstractAWSSigner {
    private static final String AUTHORIZATION_HEADER;
    private static final String HTTPS_SCHEME;
    private static final String HTTP_SCHEME;
    private static final String NONCE_HEADER;
    private static final Log log;
    private String overriddenDate;

    static {
    }

    @Override  // com.amazonaws.auth.AbstractAWSSigner
    protected void addSessionCredentials(Request request0, AWSSessionCredentials aWSSessionCredentials0) {
    }

    protected String getCanonicalizedHeadersForStringToSign(Request request0) {
        List list0 = this.getHeadersForStringToSign(request0);
        for(int v = 0; v < list0.size(); ++v) {
            list0.set(v, StringUtils.lowerCase(((String)list0.get(v))));
        }
        TreeMap treeMap0 = new TreeMap();
        for(Object object0: request0.getHeaders().entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(!list0.contains(StringUtils.lowerCase(((String)map$Entry0.getKey())))) {
                continue;
            }
            treeMap0.put(StringUtils.lowerCase(((String)map$Entry0.getKey())), map$Entry0.getValue());
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        for(Object object1: treeMap0.entrySet()) {
            stringBuilder0.append(StringUtils.lowerCase(((String)((Map.Entry)object1).getKey())));
            stringBuilder0.append(":");
            stringBuilder0.append(((String)((Map.Entry)object1).getValue()));
            stringBuilder0.append("\n");
        }
        return stringBuilder0.toString();
    }

    protected List getHeadersForStringToSign(Request request0) {
        List list0 = new ArrayList();
        for(Object object0: request0.getHeaders().entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            String s1 = StringUtils.lowerCase(s);
            if(!s1.startsWith("x-amz") && !"host".equals(s1)) {
                continue;
            }
            list0.add(s);
        }
        Collections.sort(list0);
        return list0;
    }

    private String getSignedHeadersComponent(Request request0) {
    }

    void overrideDate(String s) {
    }

    boolean shouldUseHttpsScheme(Request request0) {
        try {
            String s = StringUtils.lowerCase(request0.getEndpoint().toURL().getProtocol());
            if("http".equals(s)) {
                return false;
            }
            if("https".equals(s)) {
                return true;
            }
            throw new AmazonClientException("Unknown request endpoint protocol encountered while signing request: " + s);
        }
        catch(MalformedURLException malformedURLException0) {
            throw new AmazonClientException("Unable to parse request endpoint during signing", malformedURLException0);
        }
    }

    @Override  // com.amazonaws.auth.Signer
    public void sign(Request request0, AWSCredentials aWSCredentials0) {
    }
}

