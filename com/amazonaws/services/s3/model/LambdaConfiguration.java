package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.EnumSet;

public class LambdaConfiguration extends NotificationConfiguration implements Serializable {
    private final String functionARN;

    public LambdaConfiguration(String s, EnumSet enumSet0) {
        super(enumSet0);
        this.functionARN = s;
    }

    public LambdaConfiguration(String s, String[] arr_s) {
        super(arr_s);
        this.functionARN = s;
    }

    public String getFunctionARN() {
    }
}

