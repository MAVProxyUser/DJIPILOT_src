package com.amazonaws.services.cognitoidentity.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class UpdateIdentityPoolRequest extends AmazonWebServiceRequest implements Serializable {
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

    public UpdateIdentityPoolRequest addIdentityPoolTagsEntry(String s, String s1) {
    }

    public UpdateIdentityPoolRequest addSupportedLoginProvidersEntry(String s, String s1) {
    }

    public UpdateIdentityPoolRequest clearIdentityPoolTagsEntries() {
        this.identityPoolTags = null;
        return this;
    }

    public UpdateIdentityPoolRequest clearSupportedLoginProvidersEntries() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Boolean getAllowClassicFlow() {
    }

    public Boolean getAllowUnauthenticatedIdentities() {
    }

    public List getCognitoIdentityProviders() {
    }

    public String getDeveloperProviderName() {
    }

    public String getIdentityPoolId() {
        return this.identityPoolId;
    }

    public String getIdentityPoolName() {
    }

    public Map getIdentityPoolTags() {
    }

    public List getOpenIdConnectProviderARNs() {
        return this.openIdConnectProviderARNs;
    }

    public List getSamlProviderARNs() {
    }

    public Map getSupportedLoginProviders() {
    }

    @Override
    public int hashCode() {
    }

    public Boolean isAllowClassicFlow() {
        return this.allowClassicFlow;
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

    public UpdateIdentityPoolRequest withAllowClassicFlow(Boolean boolean0) {
    }

    public UpdateIdentityPoolRequest withAllowUnauthenticatedIdentities(Boolean boolean0) {
    }

    public UpdateIdentityPoolRequest withCognitoIdentityProviders(Collection collection0) {
    }

    public UpdateIdentityPoolRequest withCognitoIdentityProviders(CognitoIdentityProvider[] arr_cognitoIdentityProvider) {
    }

    public UpdateIdentityPoolRequest withDeveloperProviderName(String s) {
    }

    public UpdateIdentityPoolRequest withIdentityPoolId(String s) {
    }

    public UpdateIdentityPoolRequest withIdentityPoolName(String s) {
        this.identityPoolName = s;
        return this;
    }

    public UpdateIdentityPoolRequest withIdentityPoolTags(Map map0) {
    }

    public UpdateIdentityPoolRequest withOpenIdConnectProviderARNs(Collection collection0) {
    }

    public UpdateIdentityPoolRequest withOpenIdConnectProviderARNs(String[] arr_s) {
    }

    public UpdateIdentityPoolRequest withSamlProviderARNs(Collection collection0) {
    }

    public UpdateIdentityPoolRequest withSamlProviderARNs(String[] arr_s) {
    }

    public UpdateIdentityPoolRequest withSupportedLoginProviders(Map map0) {
    }
}

