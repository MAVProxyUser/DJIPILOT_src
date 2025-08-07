package com.amazonaws.services.s3.iterable;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.S3VersionSummary;
import com.amazonaws.services.s3.model.VersionListing;
import java.util.Iterator;

public final class S3Versions implements Iterable {
    class VersionIterator implements Iterator {
        private Iterator currentIterator;
        private VersionListing currentListing;
        private S3VersionSummary nextSummary;

        private VersionIterator(S3Versions s3Versions0) {
        }

        VersionIterator(S3Versions s3Versions0, com.amazonaws.services.s3.iterable.S3Versions.1 s3Versions$10) {
        }

        @Override
        public boolean hasNext() {
        }

        public S3VersionSummary next() {
        }

        @Override
        public Object next() {
        }

        private S3VersionSummary nextMatchingSummary() {
        }

        private void prepareCurrentListing() {
        }

        @Override
        public void remove() {
        }
    }

    private Integer batchSize;
    private String bucketName;
    private String key;
    private String prefix;
    private AmazonS3 s3;

    private S3Versions(AmazonS3 amazonS30, String s) {
    }

    public static S3Versions forKey(AmazonS3 amazonS30, String s, String s1) {
        S3Versions s3Versions0 = new S3Versions(amazonS30, s);
        s3Versions0.key = s1;
        return s3Versions0;
    }

    public Integer getBatchSize() {
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String getKey() {
    }

    public String getPrefix() {
        return this.prefix;
    }

    public AmazonS3 getS3() {
    }

    public static S3Versions inBucket(AmazonS3 amazonS30, String s) {
    }

    @Override
    public Iterator iterator() {
    }

    public S3Versions withBatchSize(int v) {
    }

    public static S3Versions withPrefix(AmazonS3 amazonS30, String s, String s1) {
    }

    class com.amazonaws.services.s3.iterable.S3Versions.1 {
    }

}

