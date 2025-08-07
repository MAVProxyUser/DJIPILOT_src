package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.List;

public class BucketCrossOriginConfiguration implements Serializable {
    private List rules;

    public BucketCrossOriginConfiguration() {
    }

    public BucketCrossOriginConfiguration(List list0) {
    }

    public List getRules() {
    }

    public void setRules(List list0) {
        this.rules = list0;
    }

    public BucketCrossOriginConfiguration withRules(List list0) {
    }

    public BucketCrossOriginConfiguration withRules(CORSRule[] arr_cORSRule) {
    }
}

