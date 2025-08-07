package com.amazonaws.services.s3;

import com.amazonaws.ResponseMetadata;
import java.util.Map;

public class S3ResponseMetadata extends ResponseMetadata {
    public static final String CLOUD_FRONT_ID;
    public static final String HOST_ID;

    public S3ResponseMetadata(ResponseMetadata responseMetadata0) {
    }

    public S3ResponseMetadata(Map map0) {
        super(map0);
    }

    public String getCloudFrontId() {
    }

    public String getHostId() {
    }
}

