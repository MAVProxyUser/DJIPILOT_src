package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ScheduleKeyDeletionRequest extends AmazonWebServiceRequest implements Serializable {
    private String keyId;
    private Integer pendingWindowInDays;

    @Override
    public boolean equals(Object object0) {
    }

    public String getKeyId() {
    }

    public Integer getPendingWindowInDays() {
        return this.pendingWindowInDays;
    }

    @Override
    public int hashCode() {
    }

    public void setKeyId(String s) {
    }

    public void setPendingWindowInDays(Integer integer0) {
        this.pendingWindowInDays = integer0;
    }

    @Override
    public String toString() {
    }

    public ScheduleKeyDeletionRequest withKeyId(String s) {
    }

    public ScheduleKeyDeletionRequest withPendingWindowInDays(Integer integer0) {
    }
}

