package com.amazonaws.mobileconnectors.s3.transferutility;

import com.amazonaws.services.s3.AmazonS3;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class S3ClientReference {
    private static Map map;

    static {
        S3ClientReference.map = new ConcurrentHashMap();
    }

    public static void clear() {
    }

    public static AmazonS3 get(Integer integer0) {
    }

    public static void put(Integer integer0, AmazonS3 amazonS30) {
    }

    public static void remove(Integer integer0) {
    }
}

