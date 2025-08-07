package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.HttpMethod;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class GeneratePresignedUrlRequest extends AmazonWebServiceRequest implements SSECustomerKeyProvider, Serializable {
    private String bucketName;
    private String contentMd5;
    private String contentType;
    private Map customQueryParameters;
    private Date expiration;
    private String key;
    private String kmsCmkId;
    private HttpMethod method;
    private final Map requestParameters;
    private ResponseHeaderOverrides responseHeaders;
    private String sseAlgorithm;
    private SSECustomerKey sseCustomerKey;
    private String versionId;
    private boolean zeroByteContent;

    public GeneratePresignedUrlRequest(String s, String s1) {
    }

    public GeneratePresignedUrlRequest(String s, String s1, HttpMethod httpMethod0) {
        this.requestParameters = new HashMap();
        this.bucketName = s;
        this.key = s1;
        this.method = httpMethod0;
    }

    public void addCustomQueryParameter(String s, String s1) {
    }

    public void addRequestParameter(String s, String s1) {
    }

    public String getBucketName() {
    }

    public String getContentMd5() {
    }

    public String getContentType() {
    }

    public Map getCustomQueryParameters() {
    }

    public Date getExpiration() {
        return this.expiration;
    }

    public String getKey() {
    }

    public String getKmsCmkId() {
    }

    public HttpMethod getMethod() {
    }

    public Map getRequestParameters() {
    }

    public ResponseHeaderOverrides getResponseHeaders() {
    }

    public String getSSEAlgorithm() {
    }

    @Override  // com.amazonaws.services.s3.model.SSECustomerKeyProvider
    public SSECustomerKey getSSECustomerKey() {
    }

    public String getVersionId() {
    }

    public boolean isZeroByteContent() {
    }

    public void rejectIllegalArguments() {
    }

    public void setBucketName(String s) {
    }

    public void setContentMd5(String s) {
    }

    public void setContentType(String s) {
    }

    public void setExpiration(Date date0) {
    }

    public void setKey(String s) {
    }

    public void setKmsCmkId(String s) {
    }

    public void setMethod(HttpMethod httpMethod0) {
    }

    public void setResponseHeaders(ResponseHeaderOverrides responseHeaderOverrides0) {
    }

    public void setSSEAlgorithm(SSEAlgorithm sSEAlgorithm0) {
    }

    public void setSSEAlgorithm(String s) {
    }

    public void setSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public void setSSECustomerKeyAlgorithm(SSEAlgorithm sSEAlgorithm0) {
    }

    public void setVersionId(String s) {
        this.versionId = s;
    }

    public void setZeroByteContent(boolean z) {
    }

    public GeneratePresignedUrlRequest withBucketName(String s) {
        this.setBucketName(s);
        return this;
    }

    public GeneratePresignedUrlRequest withContentMd5(String s) {
    }

    public GeneratePresignedUrlRequest withContentType(String s) {
        this.setContentType(s);
        return this;
    }

    public GeneratePresignedUrlRequest withExpiration(Date date0) {
    }

    public GeneratePresignedUrlRequest withKey(String s) {
    }

    public GeneratePresignedUrlRequest withKmsCmkId(String s) {
    }

    public GeneratePresignedUrlRequest withMethod(HttpMethod httpMethod0) {
    }

    public GeneratePresignedUrlRequest withResponseHeaders(ResponseHeaderOverrides responseHeaderOverrides0) {
        this.setResponseHeaders(responseHeaderOverrides0);
        return this;
    }

    public GeneratePresignedUrlRequest withSSEAlgorithm(SSEAlgorithm sSEAlgorithm0) {
    }

    public GeneratePresignedUrlRequest withSSEAlgorithm(String s) {
    }

    public GeneratePresignedUrlRequest withSSECustomerKey(SSECustomerKey sSECustomerKey0) {
    }

    public GeneratePresignedUrlRequest withSSECustomerKeyAlgorithm(SSEAlgorithm sSEAlgorithm0) {
    }

    public GeneratePresignedUrlRequest withVersionId(String s) {
    }

    public GeneratePresignedUrlRequest withZeroByteContent(boolean z) {
        this.setZeroByteContent(z);
        return this;
    }
}

