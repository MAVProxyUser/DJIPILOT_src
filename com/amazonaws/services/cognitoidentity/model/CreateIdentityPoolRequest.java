package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class CreateIdentityPoolRequest extends AmazonWebServiceRequest implements Serializable {
    private Boolean allowClassicFlow;
    private Boolean allowUnauthenticatedIdentities;
    private List cognitoIdentityProviders;
    private String developerProviderName;
    private String identityPoolName;
    private Map identityPoolTags;
    private List openIdConnectProviderARNs;
    private List samlProviderARNs;
    private Map supportedLoginProviders;

    public CreateIdentityPoolRequest addIdentityPoolTagsEntry(String s, String s1) {
    }

    public CreateIdentityPoolRequest addSupportedLoginProvidersEntry(String s, String s1) {
    }

    public CreateIdentityPoolRequest clearIdentityPoolTagsEntries() {
    }

    public CreateIdentityPoolRequest clearSupportedLoginProvidersEntries() {
        this.supportedLoginProviders = null;
        return this;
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
    }

    public String getDeveloperProviderName() {
    }

    public String getIdentityPoolName() {
        return this.identityPoolName;
    }

    public Map getIdentityPoolTags() {
    }

    public List getOpenIdConnectProviderARNs() {
    }

    public List getSamlProviderARNs() {
        return this.samlProviderARNs;
    }

    public Map getSupportedLoginProviders() {
        return this.supportedLoginProviders;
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
    }

    public void setDeveloperProviderName(String s) {
        this.developerProviderName = s;
    }

    public void setIdentityPoolName(String s) {
    }

    public void setIdentityPoolTags(Map map0) {
        this.identityPoolTags = map0;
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

    public CreateIdentityPoolRequest withAllowClassicFlow(Boolean boolean0) {
    }

    public CreateIdentityPoolRequest withAllowUnauthenticatedIdentities(Boolean boolean0) {
    }

    public CreateIdentityPoolRequest withCognitoIdentityProviders(Collection collection0) {
    }

    public CreateIdentityPoolRequest withCognitoIdentityProviders(CognitoIdentityProvider[] arr_cognitoIdentityProvider) {
    }

    public CreateIdentityPoolRequest withDeveloperProviderName(String s) {
    }

    public CreateIdentityPoolRequest withIdentityPoolName(String s) {
    }

    public CreateIdentityPoolRequest withIdentityPoolTags(Map map0) {
    }

    public CreateIdentityPoolRequest withOpenIdConnectProviderARNs(Collection collection0) {
        this.setOpenIdConnectProviderARNs(collection0);
        return this;
    }

    public CreateIdentityPoolRequest withOpenIdConnectProviderARNs(String[] arr_s) {
    }

    public CreateIdentityPoolRequest withSamlProviderARNs(Collection collection0) {
    }

    public CreateIdentityPoolRequest withSamlProviderARNs(String[] arr_s) {
    }

    public CreateIdentityPoolRequest withSupportedLoginProviders(Map map0) {
    }
}

