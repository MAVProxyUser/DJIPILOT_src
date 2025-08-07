package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class CreateCustomKeyStoreRequest extends AmazonWebServiceRequest implements Serializable {
    private String cloudHsmClusterId;
    private String customKeyStoreName;
    private String keyStorePassword;
    private String trustAnchorCertificate;

    @Override
    public boolean equals(Object object0) {
    }

    public String getCloudHsmClusterId() {
        return this.cloudHsmClusterId;
    }

    public String getCustomKeyStoreName() {
    }

    public String getKeyStorePassword() {
    }

    public String getTrustAnchorCertificate() {
    }

    @Override
    public int hashCode() {
    }

    public void setCloudHsmClusterId(String s) {
    }

    public void setCustomKeyStoreName(String s) {
    }

    public void setKeyStorePassword(String s) {
    }

    public void setTrustAnchorCertificate(String s) {
    }

    @Override
    public String toString() {
    }

    public CreateCustomKeyStoreRequest withCloudHsmClusterId(String s) {
    }

    public CreateCustomKeyStoreRequest withCustomKeyStoreName(String s) {
    }

    public CreateCustomKeyStoreRequest withKeyStorePassword(String s) {
    }

    public CreateCustomKeyStoreRequest withTrustAnchorCertificate(String s) {
    }
}

