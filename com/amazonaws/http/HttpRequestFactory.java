package com.amazonaws.http;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.Request;
import com.amazonaws.util.HttpUtils;
import com.amazonaws.util.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;

public class HttpRequestFactory {
    private static final String DEFAULT_ENCODING;

    private void configureHeaders(Map map0, Request request0, ExecutionContext executionContext0, ClientConfiguration clientConfiguration0) {
    }

    public HttpRequest createHttpRequest(Request request0, ClientConfiguration clientConfiguration0, ExecutionContext executionContext0) {
        int v = 1;
        String s = HttpUtils.appendUri(request0.getEndpoint().toString(), request0.getResourcePath(), true);
        String s1 = HttpUtils.encodeParameters(request0);
        HttpMethodName httpMethodName0 = request0.getHttpMethod();
        int v1 = request0.getContent() == null ? 0 : 1;
        if(httpMethodName0 == HttpMethodName.POST && v1 == 0) {
            v = 0;
        }
        if(s1 != null && v != 0) {
            s = s + "?" + s1;
        }
        HashMap hashMap0 = new HashMap();
        this.configureHeaders(hashMap0, request0, executionContext0, clientConfiguration0);
        InputStream inputStream0 = request0.getContent();
        if(httpMethodName0 == HttpMethodName.PATCH) {
            httpMethodName0 = HttpMethodName.POST;
            hashMap0.put("X-HTTP-Method-Override", HttpMethodName.PATCH.toString());
        }
        if(httpMethodName0 == HttpMethodName.POST && request0.getContent() == null && s1 != null) {
            byte[] arr_b = s1.getBytes(StringUtils.UTF8);
            ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b);
            hashMap0.put("Content-Length", String.valueOf(arr_b.length));
            inputStream0 = byteArrayInputStream0;
        }
        if((clientConfiguration0.isEnableGzip()) && hashMap0.get("Accept-Encoding") == null) {
            hashMap0.put("Accept-Encoding", "gzip");
        }
        else {
            hashMap0.put("Accept-Encoding", "identity");
        }
        HttpRequest httpRequest0 = new HttpRequest(httpMethodName0.toString(), URI.create(s), hashMap0, inputStream0);
        httpRequest0.setStreaming(request0.isStreaming());
        return httpRequest0;
    }

    private String createUserAgentString(ClientConfiguration clientConfiguration0, String s) {
    }
}

