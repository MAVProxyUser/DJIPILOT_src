package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListNextBatchOfVersionsRequest extends AmazonWebServiceRequest implements Serializable {
    private VersionListing previousVersionListing;

    public ListNextBatchOfVersionsRequest(VersionListing versionListing0) {
    }

    public VersionListing getPreviousVersionListing() {
    }

    public void setPreviousVersionListing(VersionListing versionListing0) {
    }

    public ListVersionsRequest toListVersionsRequest() {
    }

    public ListNextBatchOfVersionsRequest withPreviousVersionListing(VersionListing versionListing0) {
    }
}

