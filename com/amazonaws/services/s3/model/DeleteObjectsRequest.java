package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class DeleteObjectsRequest extends AmazonWebServiceRequest {
    public static class KeyVersion implements Serializable {
        private final String key;
        private final String version;

        public KeyVersion(String s) {
        }

        public KeyVersion(String s, String s1) {
        }

        public String getKey() {
        }

        public String getVersion() {
        }
    }

    private String bucketName;
    private boolean isRequesterPays;
    private final List keys;
    private MultiFactorAuthentication mfa;
    private boolean quiet;

    public DeleteObjectsRequest(String s) {
    }

    public String getBucketName() {
    }

    public List getKeys() {
    }

    public MultiFactorAuthentication getMfa() {
    }

    public boolean getQuiet() {
        return this.quiet;
    }

    public boolean isRequesterPays() {
    }

    public void setBucketName(String s) {
    }

    public void setKeys(List list0) {
        this.keys.clear();
        this.keys.addAll(list0);
    }

    public void setMfa(MultiFactorAuthentication multiFactorAuthentication0) {
    }

    public void setQuiet(boolean z) {
        this.quiet = z;
    }

    public void setRequesterPays(boolean z) {
    }

    public DeleteObjectsRequest withBucketName(String s) {
        this.setBucketName(s);
        return this;
    }

    public DeleteObjectsRequest withKeys(List list0) {
    }

    public DeleteObjectsRequest withKeys(String[] arr_s) {
        ArrayList arrayList0 = new ArrayList(arr_s.length);
        for(int v = 0; v < arr_s.length; ++v) {
            arrayList0.add(new KeyVersion(arr_s[v]));
        }
        this.setKeys(arrayList0);
        return this;
    }

    public DeleteObjectsRequest withMfa(MultiFactorAuthentication multiFactorAuthentication0) {
        this.setMfa(multiFactorAuthentication0);
        return this;
    }

    public DeleteObjectsRequest withQuiet(boolean z) {
    }

    public DeleteObjectsRequest withRequesterPays(boolean z) {
    }
}

