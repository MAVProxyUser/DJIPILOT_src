package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonServiceException;

public class NotFoundException extends AmazonServiceException {
    private static final long serialVersionUID;

    public NotFoundException(String s) {
        super(s);
    }
}

