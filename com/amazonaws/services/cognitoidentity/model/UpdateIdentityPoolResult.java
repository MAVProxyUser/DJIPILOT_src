package com.amazonaws.services.cognitoidentity.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class UpdateIdentityPoolResult implements Serializable {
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

    public UpdateIdentityPoolResult addIdentityPoolTagsEntry(String s, String s1) {
    }

    public UpdateIdentityPoolResult addSupportedLoginProvidersEntry(String s, String s1) {
    }

    public UpdateIdentityPoolResult clearIdentityPoolTagsEntries() {
    }

    public UpdateIdentityPoolResult clearSupportedLoginProvidersEntries() {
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

    public String getIdentityPoolId() {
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
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getIdentityPoolId() != null) {
            stringBuilder0.append("IdentityPoolId: " + this.getIdentityPoolId() + ",");
        }
        if(this.getIdentityPoolName() != null) {
            stringBuilder0.append("IdentityPoolName: " + this.getIdentityPoolName() + ",");
        }
        if(this.getAllowUnauthenticatedIdentities() != null) {
            stringBuilder0.append("AllowUnauthenticatedIdentities: " + this.getAllowUnauthenticatedIdentities() + ",");
        }
        if(this.getAllowClassicFlow() != null) {
            stringBuilder0.append("AllowClassicFlow: " + this.getAllowClassicFlow() + ",");
        }
        if(this.getSupportedLoginProviders() != null) {
            stringBuilder0.append("SupportedLoginProviders: " + this.getSupportedLoginProviders() + ",");
        }
        if(this.getDeveloperProviderName() != null) {
            stringBuilder0.append("DeveloperProviderName: " + this.getDeveloperProviderName() + ",");
        }
        if(this.getOpenIdConnectProviderARNs() != null) {
            stringBuilder0.append("OpenIdConnectProviderARNs: " + this.getOpenIdConnectProviderARNs() + ",");
        }
        if(this.getCognitoIdentityProviders() != null) {
            stringBuilder0.append("CognitoIdentityProviders: " + this.getCognitoIdentityProviders() + ",");
        }
        if(this.getSamlProviderARNs() != null) {
            stringBuilder0.append("SamlProviderARNs: " + this.getSamlProviderARNs() + ",");
        }
        if(this.getIdentityPoolTags() != null) {
            stringBuilder0.append("IdentityPoolTags: " + this.getIdentityPoolTags());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public UpdateIdentityPoolResult withAllowClassicFlow(Boolean boolean0) {
        this.allowClassicFlow = boolean0;
        return this;
    }

    public UpdateIdentityPoolResult withAllowUnauthenticatedIdentities(Boolean boolean0) {
    }

    public UpdateIdentityPoolResult withCognitoIdentityProviders(Collection collection0) {
    }

    public UpdateIdentityPoolResult withCognitoIdentityProviders(CognitoIdentityProvider[] arr_cognitoIdentityProvider) {
        if(this.getCognitoIdentityProviders() == null) {
            this.cognitoIdentityProviders = new ArrayList(arr_cognitoIdentityProvider.length);
        }
        for(int v = 0; v < arr_cognitoIdentityProvider.length; ++v) {
            this.cognitoIdentityProviders.add(arr_cognitoIdentityProvider[v]);
        }
        return this;
    }

    public UpdateIdentityPoolResult withDeveloperProviderName(String s) {
    }

    public UpdateIdentityPoolResult withIdentityPoolId(String s) {
    }

    public UpdateIdentityPoolResult withIdentityPoolName(String s) {
    }

    public UpdateIdentityPoolResult withIdentityPoolTags(Map map0) {
        this.identityPoolTags = map0;
        return this;
    }

    public UpdateIdentityPoolResult withOpenIdConnectProviderARNs(Collection collection0) {
    }

    public UpdateIdentityPoolResult withOpenIdConnectProviderARNs(String[] arr_s) {
        if(this.getOpenIdConnectProviderARNs() == null) {
            this.openIdConnectProviderARNs = new ArrayList(arr_s.length);
        }
        for(int v = 0; v < arr_s.length; ++v) {
            this.openIdConnectProviderARNs.add(arr_s[v]);
        }
        return this;
    }

    public UpdateIdentityPoolResult withSamlProviderARNs(Collection collection0) {
        this.setSamlProviderARNs(collection0);
        return this;
    }

    public UpdateIdentityPoolResult withSamlProviderARNs(String[] arr_s) {
    }

    public UpdateIdentityPoolResult withSupportedLoginProviders(Map map0) {
        this.supportedLoginProviders = map0;
        return this;
    }
}

