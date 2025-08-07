package com.amazonaws.services.s3.model;

public class PartETag {
    private String eTag;
    private int partNumber;

    public PartETag(int v, String s) {
    }

    public String getETag() {
        return this.eTag;
    }

    public int getPartNumber() {
    }

    public void setETag(String s) {
    }

    public void setPartNumber(int v) {
    }

    public PartETag withETag(String s) {
    }

    public PartETag withPartNumber(int v) {
        this.partNumber = v;
        return this;
    }
}

