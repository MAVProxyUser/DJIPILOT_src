package com.amazonaws.services.s3.model;

public class ReplicationRule {
    private ReplicationDestinationConfig destinationConfig;
    private String prefix;
    private String status;

    public ReplicationDestinationConfig getDestinationConfig() {
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getStatus() {
    }

    public void setDestinationConfig(ReplicationDestinationConfig replicationDestinationConfig0) {
    }

    public void setPrefix(String s) {
        if(s != null) {
            this.prefix = s;
            return;
        }
        throw new IllegalArgumentException("Prefix cannot be null for a replication rule");
    }

    public void setStatus(ReplicationRuleStatus replicationRuleStatus0) {
    }

    public void setStatus(String s) {
    }

    public ReplicationRule withDestinationConfig(ReplicationDestinationConfig replicationDestinationConfig0) {
    }

    public ReplicationRule withPrefix(String s) {
    }

    public ReplicationRule withStatus(ReplicationRuleStatus replicationRuleStatus0) {
    }

    public ReplicationRule withStatus(String s) {
    }
}

