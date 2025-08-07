package com.amazonaws.services.s3.model.inventory;

import java.io.Serializable;

public class InventoryDestination implements Serializable {
    private InventoryS3BucketDestination s3BucketDestination;

    public InventoryS3BucketDestination getS3BucketDestination() {
    }

    public void setS3BucketDestination(InventoryS3BucketDestination inventoryS3BucketDestination0) {
        this.s3BucketDestination = inventoryS3BucketDestination0;
    }

    public InventoryDestination withS3BucketDestination(InventoryS3BucketDestination inventoryS3BucketDestination0) {
    }
}

