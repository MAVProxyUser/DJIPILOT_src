package com.drew.metadata;

import com.drew.lang.CompoundException;

public class MetadataException extends CompoundException {
    private static final long serialVersionUID;

    public MetadataException(String s) {
    }

    public MetadataException(String s, Throwable throwable0) {
        super(s, throwable0);
    }

    public MetadataException(Throwable throwable0) {
    }
}

