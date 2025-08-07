package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.Map;

public class BucketReplicationConfiguration implements Serializable {
    private String roleARN;
    private Map rules;

    public BucketReplicationConfiguration addRule(String s, ReplicationRule replicationRule0) {
    }

    public String getRoleARN() {
        return this.roleARN;
    }

    public ReplicationRule getRule(String s) {
    }

    public Map getRules() {
        return this.rules;
    }

    public BucketReplicationConfiguration removeRule(String s) {
        this.rules.remove(s);
        return this;
    }

    public void setRoleARN(String s) {
    }

    public void setRules(Map map0) {
    }

    public BucketReplicationConfiguration withRoleARN(String s) {
    }

    public BucketReplicationConfiguration withRules(Map map0) {
    }
}

