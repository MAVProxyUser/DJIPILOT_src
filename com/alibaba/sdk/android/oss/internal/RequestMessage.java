package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.common.HttpMethod;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.common.utils.HttpdnsMini;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RequestMessage extends HttpMessage {
    private boolean bkV;
    private boolean bkW;
    private OSSCredentialProvider bkZ;
    private boolean boA;
    private boolean boB;
    private String boC;
    private byte[] boD;
    private URI bom;
    private String boy;
    private HttpMethod boz;
    private String bucketName;
    private URI endpoint;
    private Map parameters;

    public RequestMessage() {
        this.boA = true;
        this.parameters = new LinkedHashMap();
        this.bkV = false;
        this.boB = false;
    }

    public void Uuu(String s) {
    }

    public void Uuuu(String s) {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.HttpMessage
    public void Uuuuu(String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwww(byte[] arr_b) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSCredentialProvider oSSCredentialProvider0) {
        this.bkZ = oSSCredentialProvider0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0) throws UnsupportedEncodingException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HttpMethod httpMethod0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(URI uRI0) {
    }

    public byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) throws UnsupportedEncodingException {
        StringBuffer stringBuffer0 = new StringBuffer();
        stringBuffer0.append("<Delete>");
        if(z) {
            stringBuffer0.append("<Quiet>true</Quiet>");
        }
        else {
            stringBuffer0.append("<Quiet>false</Quiet>");
        }
        for(Object object0: list0) {
            stringBuffer0.append("<Object>");
            stringBuffer0.append("<Key>");
            stringBuffer0.append(((String)object0));
            stringBuffer0.append("</Key>");
            stringBuffer0.append("</Object>");
        }
        stringBuffer0.append("</Delete>");
        byte[] arr_b = stringBuffer0.toString().getBytes("utf-8");
        this.setContent(new ByteArrayInputStream(arr_b));
        this.setContentLength(((long)arr_b.length));
        return arr_b;
    }

    public void Xxx(boolean z) {
    }

    public void Xxxx(boolean z) {
        this.boA = z;
    }

    public void Xxxxxxx(boolean z) {
    }

    public void Xxxxxxxx(boolean z) {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.HttpMessage
    public void addHeader(String s, String s1) {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.HttpMessage
    public void close() throws IOException {
    }

    public String getBucketName() {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.HttpMessage
    public InputStream getContent() {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.HttpMessage
    public long getContentLength() {
    }

    public URI getEndpoint() {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.HttpMessage
    public Map getHeaders() {
        return super.getHeaders();
    }

    public Map getParameters() {
    }

    public void setBucketName(String s) {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.HttpMessage
    public void setContent(InputStream inputStream0) {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.HttpMessage
    public void setContentLength(long v) {
    }

    public void setEndpoint(URI uRI0) {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.HttpMessage
    public void setHeaders(Map map0) {
    }

    public void setParameters(Map map0) {
    }

    public boolean xh() {
        return this.bkV;
    }

    public boolean xj() {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.HttpMessage
    public String yd() {
    }

    public HttpMethod yi() {
        return this.boz;
    }

    public OSSCredentialProvider yj() {
    }

    public URI yk() {
    }

    public String yl() {
    }

    public String ym() {
    }

    public byte[] yn() {
    }

    public boolean yo() {
    }

    public boolean yp() {
    }

    public String yq() {
        OSSUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bom != null, "Service haven\'t been set!");
        String s = this.bom.getHost();
        String s1 = this.bom.getScheme();
        String s2 = null;
        if(this.xh()) {
            s2 = HttpdnsMini.getInstance().Lllll(s);
        }
        else {
            OSSLog.Oooooooooo("[buildOSSServiceURL], disable httpdns");
        }
        if(s2 == null) {
            s2 = s;
        }
        this.getHeaders().put("Host", s);
        String s3 = s1 + "://" + s2;
        String s4 = OSSUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.parameters, "utf-8");
        return OSSUtils.isEmptyString(s4) ? s3 : s3 + "?" + s4;
    }

    public String yr() throws Exception {
    }
}

