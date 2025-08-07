package com.amazonaws.services.s3.model;

import com.amazonaws.services.s3.internal.S3RequesterChargedResult;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class PartListing implements S3RequesterChargedResult {
    private Date abortDate;
    private String abortRuleId;
    private String bucketName;
    private String encodingType;
    private Owner initiator;
    private boolean isRequesterCharged;
    private boolean isTruncated;
    private String key;
    private Integer maxParts;
    private Integer nextPartNumberMarker;
    private Owner owner;
    private Integer partNumberMarker;
    private List parts;
    private String storageClass;
    private String uploadId;

    public Date getAbortDate() {
    }

    public String getAbortRuleId() {
        return this.abortRuleId;
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String getEncodingType() {
        return this.encodingType;
    }

    public Owner getInitiator() {
    }

    public String getKey() {
    }

    public Integer getMaxParts() {
    }

    public Integer getNextPartNumberMarker() {
    }

    public Owner getOwner() {
    }

    public Integer getPartNumberMarker() {
    }

    public List getParts() {
        if(this.parts == null) {
            this.parts = new ArrayList();
        }
        return this.parts;
    }

    public String getStorageClass() {
    }

    public String getUploadId() {
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public boolean isRequesterCharged() {
    }

    public boolean isTruncated() {
    }

    public void setAbortDate(Date date0) {
    }

    public void setAbortRuleId(String s) {
    }

    public void setBucketName(String s) {
    }

    public void setEncodingType(String s) {
    }

    public void setInitiator(Owner owner0) {
    }

    public void setKey(String s) {
    }

    public void setMaxParts(int v) {
    }

    public void setNextPartNumberMarker(int v) {
        this.nextPartNumberMarker = v;
    }

    public void setOwner(Owner owner0) {
    }

    public void setPartNumberMarker(int v) {
        this.partNumberMarker = v;
    }

    public void setParts(List list0) {
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
    }

    public void setStorageClass(String s) {
    }

    public void setTruncated(boolean z) {
    }

    public void setUploadId(String s) {
    }
}

