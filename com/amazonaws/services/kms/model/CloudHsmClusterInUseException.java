package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonServiceException;

public class CloudHsmClusterInUseException extends AmazonServiceException {
    private static final long serialVersionUID;

    public CloudHsmClusterInUseException(String s) {
        super(s);
    }
}

