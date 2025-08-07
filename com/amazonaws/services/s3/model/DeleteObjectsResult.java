package com.amazonaws.services.s3.model;

import com.amazonaws.services.s3.internal.S3RequesterChargedResult;
import java.io.Serializable;
import java.util.List;

public class DeleteObjectsResult implements S3RequesterChargedResult, Serializable {
    public static class DeletedObject implements Serializable {
        private boolean deleteMarker;
        private String deleteMarkerVersionId;
        private String key;
        private String versionId;

        public String getDeleteMarkerVersionId() {
        }

        public String getKey() {
        }

        public String getVersionId() {
        }

        public boolean isDeleteMarker() {
        }

        public void setDeleteMarker(boolean z) {
        }

        public void setDeleteMarkerVersionId(String s) {
            this.deleteMarkerVersionId = s;
        }

        public void setKey(String s) {
        }

        public void setVersionId(String s) {
        }
    }

    private final List deletedObjects;
    private boolean isRequesterCharged;

    public DeleteObjectsResult(List list0) {
    }

    public DeleteObjectsResult(List list0, boolean z) {
    }

    public List getDeletedObjects() {
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public boolean isRequesterCharged() {
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
    }
}

