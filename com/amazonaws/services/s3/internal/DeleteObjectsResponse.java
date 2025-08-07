package com.amazonaws.services.s3.internal;

import java.util.List;

public class DeleteObjectsResponse implements S3RequesterChargedResult {
    private List deletedObjects;
    private List errors;
    private boolean isRequesterCharged;

    public DeleteObjectsResponse() {
    }

    public DeleteObjectsResponse(List list0, List list1) {
    }

    public List getDeletedObjects() {
    }

    public List getErrors() {
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public boolean isRequesterCharged() {
        return this.isRequesterCharged;
    }

    public void setDeletedObjects(List list0) {
        this.deletedObjects = list0;
    }

    public void setErrors(List list0) {
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
    }
}

