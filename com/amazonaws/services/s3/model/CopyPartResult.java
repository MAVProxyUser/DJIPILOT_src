package com.amazonaws.services.s3.model;

import com.amazonaws.services.s3.internal.SSEResultBase;
import java.io.Serializable;
import java.util.Date;

public class CopyPartResult extends SSEResultBase implements Serializable {
    private String etag;
    private Date lastModifiedDate;
    private int partNumber;
    private String versionId;

    public String getETag() {
    }

    public Date getLastModifiedDate() {
    }

    public PartETag getPartETag() {
    }

    public int getPartNumber() {
    }

    public String getVersionId() {
    }

    public void setETag(String s) {
        this.etag = s;
    }

    public void setLastModifiedDate(Date date0) {
    }

    public void setPartNumber(int v) {
    }

    public void setVersionId(String s) {
    }
}

