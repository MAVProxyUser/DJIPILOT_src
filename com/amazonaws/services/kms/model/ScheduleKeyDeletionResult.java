package com.amazonaws.services.kms.model;

import java.io.Serializable;
import java.util.Date;

public class ScheduleKeyDeletionResult implements Serializable {
    private Date deletionDate;
    private String keyId;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof ScheduleKeyDeletionResult)) {
            return false;
        }
        if(((((ScheduleKeyDeletionResult)object0).getKeyId() == null ? 1 : 0) ^ (this.getKeyId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if(((ScheduleKeyDeletionResult)object0).getKeyId() != null && !((ScheduleKeyDeletionResult)object0).getKeyId().equals(this.getKeyId())) {
            return false;
        }
        return ((((ScheduleKeyDeletionResult)object0).getDeletionDate() == null ? 1 : 0) ^ (this.getDeletionDate() == null ? 1 : 0)) != 0 ? false : ((ScheduleKeyDeletionResult)object0).getDeletionDate() == null || (((ScheduleKeyDeletionResult)object0).getDeletionDate().equals(this.getDeletionDate()));
    }

    public Date getDeletionDate() {
    }

    public String getKeyId() {
    }

    @Override
    public int hashCode() {
    }

    public void setDeletionDate(Date date0) {
    }

    public void setKeyId(String s) {
    }

    @Override
    public String toString() {
    }

    public ScheduleKeyDeletionResult withDeletionDate(Date date0) {
    }

    public ScheduleKeyDeletionResult withKeyId(String s) {
    }
}

