package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class DescribeIdentityPoolResult implements Serializable {
    private Boolean allowClassicFlow;
    private Boolean allowUnauthenticatedIdentities;
    private List cognitoIdentityProviders;
    private String developerProviderName;
    private String identityPoolId;
    private String identityPoolName;
    private Map identityPoolTags;
    private List openIdConnectProviderARNs;
    private List samlProviderARNs;
    private Map supportedLoginProviders;

    public DescribeIdentityPoolResult addIdentityPoolTagsEntry(String s, String s1) {
    }

    public DescribeIdentityPoolResult addSupportedLoginProvidersEntry(String s, String s1) {
    }

    public DescribeIdentityPoolResult clearIdentityPoolTagsEntries() {
    }

    public DescribeIdentityPoolResult clearSupportedLoginProvidersEntries() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Boolean getAllowClassicFlow() {
    }

    public Boolean getAllowUnauthenticatedIdentities() {
    }

    public List getCognitoIdentityProviders() {
        return this.cognitoIdentityProviders;
    }

    public String getDeveloperProviderName() {
    }

    public String getIdentityPoolId() {
    }

    public String getIdentityPoolName() {
    }

    public Map getIdentityPoolTags() {
    }

    public List getOpenIdConnectProviderARNs() {
    }

    public List getSamlProviderARNs() {
    }

    public Map getSupportedLoginProviders() {
    }

    @Override
    public int hashCode() {
    }

    public Boolean isAllowClassicFlow() {
    }

    public Boolean isAllowUnauthenticatedIdentities() {
    }

    public void setAllowClassicFlow(Boolean boolean0) {
    }

    public void setAllowUnauthenticatedIdentities(Boolean boolean0) {
    }

    public void setCognitoIdentityProviders(Collection collection0) {
        if(collection0 == null) {
            this.cognitoIdentityProviders = null;
            return;
        }
        this.cognitoIdentityProviders = new ArrayList(collection0);
    }

    public void setDeveloperProviderName(String s) {
    }

    public void setIdentityPoolId(String s) {
    }

    public void setIdentityPoolName(String s) {
        this.identityPoolName = s;
    }

    public void setIdentityPoolTags(Map map0) {
    }

    public void setOpenIdConnectProviderARNs(Collection collection0) {
    }

    public void setSamlProviderARNs(Collection collection0) {
    }

    public void setSupportedLoginProviders(Map map0) {
    }

    @Override
    public String toString() {
    }

    public DescribeIdentityPoolResult withAllowClassicFlow(Boolean boolean0) {
    }

    public DescribeIdentityPoolResult withAllowUnauthenticatedIdentities(Boolean boolean0) {
    }

    public DescribeIdentityPoolResult withCognitoIdentityProviders(Collection collection0) {
    }

    public DescribeIdentityPoolResult withCognitoIdentityProviders(CognitoIdentityProvider[] arr_cognitoIdentityProvider) {
    }

    public DescribeIdentityPoolResult withDeveloperProviderName(String s) {
    }

    public DescribeIdentityPoolResult withIdentityPoolId(String s) {
        this.identityPoolId = s;
        return this;
    }

    public DescribeIdentityPoolResult withIdentityPoolName(String s) {
    }

    public DescribeIdentityPoolResult withIdentityPoolTags(Map map0) {
    }

    public DescribeIdentityPoolResult withOpenIdConnectProviderARNs(Collection collection0) {
        this.setOpenIdConnectProviderARNs(collection0);
        return this;
    }

    public DescribeIdentityPoolResult withOpenIdConnectProviderARNs(String[] arr_s) {
    }

    public DescribeIdentityPoolResult withSamlProviderARNs(Collection collection0) {
        this.setSamlProviderARNs(collection0);
        return this;
    }

    public DescribeIdentityPoolResult withSamlProviderARNs(String[] arr_s) {
        if(this.getSamlProviderARNs() == null) {
            this.samlProviderARNs = new ArrayList(arr_s.length);
        }
        for(int v = 0; v < arr_s.length; ++v) {
            this.samlProviderARNs.add(arr_s[v]);
        }
        return this;
    }

    public DescribeIdentityPoolResult withSupportedLoginProviders(Map map0) {
        this.supportedLoginProviders = map0;
        return this;
    }
}

