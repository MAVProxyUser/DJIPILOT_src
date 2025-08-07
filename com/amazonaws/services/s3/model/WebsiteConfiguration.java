package com.amazonaws.services.s3.model;

import java.util.List;

public class WebsiteConfiguration {
    private String errorDocument;
    private String indexDocumentSuffix;
    private String redirectAllRequestsTo;
    private List routingRules;

    public String getErrorDocument() {
    }

    public String getIndexDocumentSuffix() {
    }

    public String getRedirectAllRequestsTo() {
    }

    public List getRoutingRule() {
    }

    public void setErrorDocument(String s) {
    }

    public void setIndexDocumentSuffix(String s) {
    }

    public void setRedirectAllRequestsTo(String s) {
    }

    public void setRoutingRules(List list0) {
    }

    public WebsiteConfiguration withIndexDocumentSuffix(String s) {
        this.indexDocumentSuffix = s;
        return this;
    }

    public WebsiteConfiguration withRedirectAllRequestsTo(String s) {
        this.redirectAllRequestsTo = s;
        return this;
    }

    public WebsiteConfiguration withRoutingRule(List list0) {
        this.routingRules = list0;
        return this;
    }

    public WebsiteConfiguration witherrorDocument(String s) {
    }
}

