package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class SetObjectTaggingRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;
    private String key;
    private ObjectTagging tagging;
    private String versionId;

    public SetObjectTaggingRequest(String s, String s1, ObjectTagging objectTagging0) {
        this(s, s1, null, objectTagging0);
    }

    public SetObjectTaggingRequest(String s, String s1, String s2, ObjectTagging objectTagging0) {
    }

    public String getBucketName() {
    }

    public String getKey() {
    }

    public ObjectTagging getTagging() {
    }

    public String getVersionId() {
    }

    public void setBucketName(String s) {
    }

    public void setKey(String s) {
    }

    public void setTagging(ObjectTagging objectTagging0) {
        this.tagging = objectTagging0;
    }

    public void setVersionId(String s) {
    }

    public SetObjectTaggingRequest withBucketName(String s) {
        this.setBucketName(s);
        return this;
    }

    public SetObjectTaggingRequest withKey(String s) {
    }

    public SetObjectTaggingRequest withTagging(ObjectTagging objectTagging0) {
    }

    public SetObjectTaggingRequest withVersionId(String s) {
    }
}

