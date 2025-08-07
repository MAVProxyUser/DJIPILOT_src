package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CreateIdentityPoolResult implements Serializable {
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

    public CreateIdentityPoolResult addIdentityPoolTagsEntry(String s, String s1) {
        if(this.identityPoolTags == null) {
            this.identityPoolTags = new HashMap();
        }
        if(!this.identityPoolTags.containsKey(s)) {
            this.identityPoolTags.put(s, s1);
            return this;
        }
        throw new IllegalArgumentException("Duplicated keys (" + s.toString() + ") are provided.");
    }

    public CreateIdentityPoolResult addSupportedLoginProvidersEntry(String s, String s1) {
    }

    public CreateIdentityPoolResult clearIdentityPoolTagsEntries() {
    }

    public CreateIdentityPoolResult clearSupportedLoginProvidersEntries() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Boolean getAllowClassicFlow() {
    }

    public Boolean getAllowUnauthenticatedIdentities() {
        return this.allowUnauthenticatedIdentities;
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
        return this.identityPoolTags;
    }

    public List getOpenIdConnectProviderARNs() {
        return this.openIdConnectProviderARNs;
    }

    public List getSamlProviderARNs() {
    }

    public Map getSupportedLoginProviders() {
        return this.supportedLoginProviders;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getIdentityPoolId() == null ? 0 : this.getIdentityPoolId().hashCode();
        int v2 = this.getIdentityPoolName() == null ? 0 : this.getIdentityPoolName().hashCode();
        int v3 = this.getAllowUnauthenticatedIdentities() == null ? 0 : this.getAllowUnauthenticatedIdentities().hashCode();
        int v4 = this.getAllowClassicFlow() == null ? 0 : this.getAllowClassicFlow().hashCode();
        int v5 = this.getSupportedLoginProviders() == null ? 0 : this.getSupportedLoginProviders().hashCode();
        int v6 = this.getDeveloperProviderName() == null ? 0 : this.getDeveloperProviderName().hashCode();
        int v7 = this.getOpenIdConnectProviderARNs() == null ? 0 : this.getOpenIdConnectProviderARNs().hashCode();
        int v8 = this.getCognitoIdentityProviders() == null ? 0 : this.getCognitoIdentityProviders().hashCode();
        int v9 = this.getSamlProviderARNs() == null ? 0 : this.getSamlProviderARNs().hashCode();
        if(this.getIdentityPoolTags() != null) {
            v = this.getIdentityPoolTags().hashCode();
        }
        return (((((((((v1 + 0x1F) * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v7) * 0x1F + v8) * 0x1F + v9) * 0x1F + v;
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
    }

    public void setDeveloperProviderName(String s) {
    }

    public void setIdentityPoolId(String s) {
    }

    public void setIdentityPoolName(String s) {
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

    public CreateIdentityPoolResult withAllowClassicFlow(Boolean boolean0) {
        this.allowClassicFlow = boolean0;
        return this;
    }

    public CreateIdentityPoolResult withAllowUnauthenticatedIdentities(Boolean boolean0) {
    }

    public CreateIdentityPoolResult withCognitoIdentityProviders(Collection collection0) {
    }

    public CreateIdentityPoolResult withCognitoIdentityProviders(CognitoIdentityProvider[] arr_cognitoIdentityProvider) {
    }

    public CreateIdentityPoolResult withDeveloperProviderName(String s) {
    }

    public CreateIdentityPoolResult withIdentityPoolId(String s) {
    }

    public CreateIdentityPoolResult withIdentityPoolName(String s) {
    }

    public CreateIdentityPoolResult withIdentityPoolTags(Map map0) {
    }

    public CreateIdentityPoolResult withOpenIdConnectProviderARNs(Collection collection0) {
    }

    public CreateIdentityPoolResult withOpenIdConnectProviderARNs(String[] arr_s) {
    }

    public CreateIdentityPoolResult withSamlProviderARNs(Collection collection0) {
    }

    public CreateIdentityPoolResult withSamlProviderARNs(String[] arr_s) {
        if(this.getSamlProviderARNs() == null) {
            this.samlProviderARNs = new ArrayList(arr_s.length);
        }
        for(int v = 0; v < arr_s.length; ++v) {
            this.samlProviderARNs.add(arr_s[v]);
        }
        return this;
    }

    public CreateIdentityPoolResult withSupportedLoginProviders(Map map0) {
        this.supportedLoginProviders = map0;
        return this;
    }
}

