package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class EncryptedPutObjectRequest extends PutObjectRequest implements MaterialsDescriptionProvider, Serializable {
    private Map materialsDescription;

    public EncryptedPutObjectRequest(String s, String s1, File file0) {
    }

    public EncryptedPutObjectRequest(String s, String s1, InputStream inputStream0, ObjectMetadata objectMetadata0) {
        super(s, s1, inputStream0, objectMetadata0);
    }

    public EncryptedPutObjectRequest(String s, String s1, String s2) {
    }

    @Override  // com.amazonaws.services.s3.model.PutObjectRequest
    public AmazonWebServiceRequest clone() {
    }

    @Override  // com.amazonaws.services.s3.model.PutObjectRequest
    public AbstractPutObjectRequest clone() {
    }

    public EncryptedPutObjectRequest clone() {
        EncryptedPutObjectRequest encryptedPutObjectRequest0 = new EncryptedPutObjectRequest(this.getBucketName(), this.getKey(), this.getFile());
        super.copyPutObjectBaseTo(encryptedPutObjectRequest0);
        Map map0 = this.getMaterialsDescription();
        encryptedPutObjectRequest0.withMaterialsDescription((map0 == null ? null : new HashMap(map0)));
        return encryptedPutObjectRequest0;
    }

    @Override  // com.amazonaws.services.s3.model.PutObjectRequest
    public PutObjectRequest clone() {
    }

    @Override  // com.amazonaws.services.s3.model.PutObjectRequest
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // com.amazonaws.services.s3.model.MaterialsDescriptionProvider
    public Map getMaterialsDescription() {
    }

    public void setMaterialsDescription(Map map0) {
        this.materialsDescription = map0 == null ? null : Collections.unmodifiableMap(new HashMap(map0));
    }

    public EncryptedPutObjectRequest withMaterialsDescription(Map map0) {
    }
}

