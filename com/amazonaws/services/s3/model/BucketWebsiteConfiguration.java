package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.List;

public class BucketWebsiteConfiguration implements Serializable {
    private String errorDocument;
    private String indexDocumentSuffix;
    private RedirectRule redirectAllRequestsTo;
    private List routingRules;

    public BucketWebsiteConfiguration() {
    }

    public BucketWebsiteConfiguration(String s) {
    }

    public BucketWebsiteConfiguration(String s, String s1) {
    }

    public String getErrorDocument() {
        return this.errorDocument;
    }

    public String getIndexDocumentSuffix() {
    }

    public RedirectRule getRedirectAllRequestsTo() {
        return this.redirectAllRequestsTo;
    }

    public List getRoutingRules() {
    }

    public void setErrorDocument(String s) {
    }

    public void setIndexDocumentSuffix(String s) {
    }

    public void setRedirectAllRequestsTo(RedirectRule redirectRule0) {
    }

    public void setRoutingRules(List list0) {
    }

    public BucketWebsiteConfiguration withRedirectAllRequestsTo(RedirectRule redirectRule0) {
    }

    public BucketWebsiteConfiguration withRoutingRules(List list0) {
    }
}

