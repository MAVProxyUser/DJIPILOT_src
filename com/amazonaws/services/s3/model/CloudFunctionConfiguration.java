package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.EnumSet;

public class CloudFunctionConfiguration extends NotificationConfiguration implements Serializable {
    private final String cloudFunctionARN;
    private final String invocationRoleARN;

    public CloudFunctionConfiguration(String s, String s1, EnumSet enumSet0) {
    }

    public CloudFunctionConfiguration(String s, String s1, String[] arr_s) {
    }

    public String getCloudFunctionARN() {
    }

    public String getInvocationRoleARN() {
    }
}

