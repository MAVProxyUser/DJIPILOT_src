package com.amazonaws.services.s3.model;

import java.util.Collection;
import java.util.List;

public class MultiObjectDeleteException extends AmazonS3Exception {
    public static class DeleteError {
        private String code;
        private String key;
        private String message;
        private String versionId;

        public String getCode() {
        }

        public String getKey() {
        }

        public String getMessage() {
        }

        public String getVersionId() {
        }

        public void setCode(String s) {
        }

        public void setKey(String s) {
        }

        public void setMessage(String s) {
            this.message = s;
        }

        public void setVersionId(String s) {
            this.versionId = s;
        }
    }

    private final List deletedObjects;
    private final List errors;
    private static final long serialVersionUID;

    public MultiObjectDeleteException(Collection collection0, Collection collection1) {
    }

    public List getDeletedObjects() {
        return this.deletedObjects;
    }

    @Override  // com.amazonaws.AmazonServiceException
    public String getErrorCode() {
    }

    public List getErrors() {
    }
}

