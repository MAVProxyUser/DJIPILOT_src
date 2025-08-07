package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonServiceException;

public class MalformedPolicyDocumentException extends AmazonServiceException {
    private static final long serialVersionUID;

    public MalformedPolicyDocumentException(String s) {
        super(s);
    }
}

