package com.amazonaws.services.s3.model;

import java.util.Date;

public class PartSummary {
    private String eTag;
    private Date lastModified;
    private int partNumber;
    private long size;

    public String getETag() {
    }

    public Date getLastModified() {
    }

    public int getPartNumber() {
        return this.partNumber;
    }

    public long getSize() {
    }

    public void setETag(String s) {
        this.eTag = s;
    }

    public void setLastModified(Date date0) {
        this.lastModified = date0;
    }

    public void setPartNumber(int v) {
        this.partNumber = v;
    }

    public void setSize(long v) {
    }
}

