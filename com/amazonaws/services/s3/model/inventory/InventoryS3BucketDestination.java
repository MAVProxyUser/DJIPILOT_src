package com.amazonaws.services.s3.model.inventory;

import java.io.Serializable;

public class InventoryS3BucketDestination implements Serializable {
    private String accountId;
    private String bucketArn;
    private String format;
    private String prefix;

    public String getAccountId() {
    }

    public String getBucketArn() {
    }

    public String getFormat() {
    }

    public String getPrefix() {
    }

    public void setAccountId(String s) {
    }

    public void setBucketArn(String s) {
    }

    public void setFormat(InventoryFormat inventoryFormat0) {
    }

    public void setFormat(String s) {
    }

    public void setPrefix(String s) {
    }

    public InventoryS3BucketDestination withAccountId(String s) {
        this.setAccountId(s);
        return this;
    }

    public InventoryS3BucketDestination withBucketArn(String s) {
        this.setBucketArn(s);
        return this;
    }

    public InventoryS3BucketDestination withFormat(InventoryFormat inventoryFormat0) {
        this.setFormat(inventoryFormat0);
        return this;
    }

    public InventoryS3BucketDestination withFormat(String s) {
    }

    public InventoryS3BucketDestination withPrefix(String s) {
    }
}

