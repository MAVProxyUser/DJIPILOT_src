package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.services.s3.model.inventory.InventoryConfiguration;
import java.io.Serializable;

public class SetBucketInventoryConfigurationRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;
    private InventoryConfiguration inventoryConfiguration;

    public SetBucketInventoryConfigurationRequest() {
    }

    public SetBucketInventoryConfigurationRequest(String s, InventoryConfiguration inventoryConfiguration0) {
    }

    public String getBucketName() {
    }

    public InventoryConfiguration getInventoryConfiguration() {
    }

    public void setBucketName(String s) {
    }

    public void setInventoryConfiguration(InventoryConfiguration inventoryConfiguration0) {
        this.inventoryConfiguration = inventoryConfiguration0;
    }

    public SetBucketInventoryConfigurationRequest withBucketName(String s) {
    }

    public SetBucketInventoryConfigurationRequest withInventoryConfiguration(InventoryConfiguration inventoryConfiguration0) {
    }
}

