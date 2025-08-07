package com.amazonaws.mobileconnectors.s3.transfermanager;

import java.util.Collection;

public interface MultipleFileUpload extends Transfer {
    String getBucketName();

    String getKeyPrefix();

    Collection getSubTransfers();
}

