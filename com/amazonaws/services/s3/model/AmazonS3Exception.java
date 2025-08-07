package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonServiceException;
import java.io.Serializable;
import java.util.Map;

public class AmazonS3Exception extends AmazonServiceException implements Serializable {
    private Map additionalDetails;
    private String cloudFrontId;
    private final String errorResponseXml;
    private String extendedRequestId;
    private static final long serialVersionUID;

    public AmazonS3Exception(String s) {
    }

    public AmazonS3Exception(String s, Exception exception0) {
    }

    public AmazonS3Exception(String s, String s1) {
    }

    public Map getAdditionalDetails() {
    }

    public String getCloudFrontId() {
    }

    public String getErrorResponseXml() {
    }

    public String getExtendedRequestId() {
    }

    public void setAdditionalDetails(Map map0) {
    }

    public void setCloudFrontId(String s) {
    }

    public void setExtendedRequestId(String s) {
    }

    @Override
    public String toString() {
    }
}

