package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListNextBatchOfObjectsRequest extends AmazonWebServiceRequest implements Serializable {
    private ObjectListing previousObjectListing;

    public ListNextBatchOfObjectsRequest(ObjectListing objectListing0) {
    }

    public ObjectListing getPreviousObjectListing() {
    }

    public void setPreviousObjectListing(ObjectListing objectListing0) {
    }

    public ListObjectsRequest toListObjectsRequest() {
    }

    public ListNextBatchOfObjectsRequest withPreviousObjectListing(ObjectListing objectListing0) {
    }
}

