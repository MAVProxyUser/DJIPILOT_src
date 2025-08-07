package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class EncryptedInitiateMultipartUploadRequest extends InitiateMultipartUploadRequest implements MaterialsDescriptionProvider, Serializable {
    private boolean createEncryptionMaterial;
    private Map materialsDescription;

    public EncryptedInitiateMultipartUploadRequest(String s, String s1) {
    }

    public EncryptedInitiateMultipartUploadRequest(String s, String s1, ObjectMetadata objectMetadata0) {
    }

    @Override  // com.amazonaws.services.s3.model.MaterialsDescriptionProvider
    public Map getMaterialsDescription() {
    }

    public boolean isCreateEncryptionMaterial() {
        return this.createEncryptionMaterial;
    }

    public void setCreateEncryptionMaterial(boolean z) {
        this.createEncryptionMaterial = z;
    }

    public void setMaterialsDescription(Map map0) {
        this.materialsDescription = map0 == null ? null : Collections.unmodifiableMap(new HashMap(map0));
    }

    public EncryptedInitiateMultipartUploadRequest withCreateEncryptionMaterial(boolean z) {
    }

    public EncryptedInitiateMultipartUploadRequest withMaterialsDescription(Map map0) {
    }
}

