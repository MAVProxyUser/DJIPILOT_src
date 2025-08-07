package com.amazonaws.services.kms.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReEncryptRequest extends AmazonWebServiceRequest implements Serializable {
    private ByteBuffer ciphertextBlob;
    private String destinationEncryptionAlgorithm;
    private Map destinationEncryptionContext;
    private String destinationKeyId;
    private List grantTokens;
    private String sourceEncryptionAlgorithm;
    private Map sourceEncryptionContext;
    private String sourceKeyId;

    public ReEncryptRequest addDestinationEncryptionContextEntry(String s, String s1) {
    }

    public ReEncryptRequest addSourceEncryptionContextEntry(String s, String s1) {
        if(this.sourceEncryptionContext == null) {
            this.sourceEncryptionContext = new HashMap();
        }
        if(!this.sourceEncryptionContext.containsKey(s)) {
            this.sourceEncryptionContext.put(s, s1);
            return this;
        }
        throw new IllegalArgumentException("Duplicated keys (" + s.toString() + ") are provided.");
    }

    public ReEncryptRequest clearDestinationEncryptionContextEntries() {
        this.destinationEncryptionContext = null;
        return this;
    }

    public ReEncryptRequest clearSourceEncryptionContextEntries() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public ByteBuffer getCiphertextBlob() {
        return this.ciphertextBlob;
    }

    public String getDestinationEncryptionAlgorithm() {
    }

    public Map getDestinationEncryptionContext() {
    }

    public String getDestinationKeyId() {
    }

    public List getGrantTokens() {
    }

    public String getSourceEncryptionAlgorithm() {
    }

    public Map getSourceEncryptionContext() {
    }

    public String getSourceKeyId() {
    }

    @Override
    public int hashCode() {
    }

    public void setCiphertextBlob(ByteBuffer byteBuffer0) {
    }

    public void setDestinationEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
        this.destinationEncryptionAlgorithm = encryptionAlgorithmSpec0.toString();
    }

    public void setDestinationEncryptionAlgorithm(String s) {
    }

    public void setDestinationEncryptionContext(Map map0) {
    }

    public void setDestinationKeyId(String s) {
    }

    public void setGrantTokens(Collection collection0) {
    }

    public void setSourceEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
    }

    public void setSourceEncryptionAlgorithm(String s) {
    }

    public void setSourceEncryptionContext(Map map0) {
    }

    public void setSourceKeyId(String s) {
    }

    @Override
    public String toString() {
    }

    public ReEncryptRequest withCiphertextBlob(ByteBuffer byteBuffer0) {
    }

    public ReEncryptRequest withDestinationEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
    }

    public ReEncryptRequest withDestinationEncryptionAlgorithm(String s) {
    }

    public ReEncryptRequest withDestinationEncryptionContext(Map map0) {
    }

    public ReEncryptRequest withDestinationKeyId(String s) {
    }

    public ReEncryptRequest withGrantTokens(Collection collection0) {
        this.setGrantTokens(collection0);
        return this;
    }

    public ReEncryptRequest withGrantTokens(String[] arr_s) {
    }

    public ReEncryptRequest withSourceEncryptionAlgorithm(EncryptionAlgorithmSpec encryptionAlgorithmSpec0) {
    }

    public ReEncryptRequest withSourceEncryptionAlgorithm(String s) {
    }

    public ReEncryptRequest withSourceEncryptionContext(Map map0) {
        this.sourceEncryptionContext = map0;
        return this;
    }

    public ReEncryptRequest withSourceKeyId(String s) {
    }
}

