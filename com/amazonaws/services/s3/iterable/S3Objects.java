package com.amazonaws.services.s3.iterable;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.ObjectListing;
import com.amazonaws.services.s3.model.S3ObjectSummary;
import java.util.Iterator;

public final class S3Objects implements Iterable {
    class S3ObjectIterator implements Iterator {
        private Iterator currentIterator;
        private ObjectListing currentListing;

        private S3ObjectIterator(S3Objects s3Objects0) {
        }

        S3ObjectIterator(S3Objects s3Objects0, com.amazonaws.services.s3.iterable.S3Objects.1 s3Objects$10) {
        }

        @Override
        public boolean hasNext() {
        }

        public S3ObjectSummary next() {
            this.prepareCurrentListing();
            Object object0 = this.currentIterator.next();
            return (S3ObjectSummary)object0;
        }

        @Override
        public Object next() {
        }

        private void prepareCurrentListing() {
        }

        @Override
        public void remove() {
        }
    }

    private Integer batchSize;
    private String bucketName;
    private String prefix;
    private AmazonS3 s3;

    private S3Objects(AmazonS3 amazonS30, String s) {
        this.prefix = null;
        this.batchSize = null;
        this.s3 = amazonS30;
        this.bucketName = s;
    }

    public Integer getBatchSize() {
        return this.batchSize;
    }

    public String getBucketName() {
    }

    public String getPrefix() {
    }

    public AmazonS3 getS3() {
    }

    public static S3Objects inBucket(AmazonS3 amazonS30, String s) {
    }

    @Override
    public Iterator iterator() {
    }

    public S3Objects withBatchSize(int v) {
    }

    public static S3Objects withPrefix(AmazonS3 amazonS30, String s, String s1) {
    }

    class com.amazonaws.services.s3.iterable.S3Objects.1 {
    }

}

