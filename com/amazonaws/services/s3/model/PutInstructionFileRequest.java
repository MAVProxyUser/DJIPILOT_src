package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.util.Map;

public final class PutInstructionFileRequest extends AmazonWebServiceRequest implements EncryptionMaterialsFactory, MaterialsDescriptionProvider {
    private AccessControlList accessControlList;
    private CannedAccessControlList cannedAcl;
    private final EncryptionMaterials encryptionMaterials;
    private final Map matDesc;
    private String redirectLocation;
    private final S3ObjectId s3ObjectId;
    private String storageClass;
    private final String suffix;

    public PutInstructionFileRequest(S3ObjectId s3ObjectId0, EncryptionMaterials encryptionMaterials0, String s) {
    }

    public PutInstructionFileRequest(S3ObjectId s3ObjectId0, Map map0, String s) {
    }

    public PutObjectRequest createPutObjectRequest(S3Object s3Object0) {
    }

    public AccessControlList getAccessControlList() {
        return this.accessControlList;
    }

    public CannedAccessControlList getCannedAcl() {
    }

    @Override  // com.amazonaws.services.s3.model.EncryptionMaterialsFactory
    public EncryptionMaterials getEncryptionMaterials() {
    }

    @Override  // com.amazonaws.services.s3.model.MaterialsDescriptionProvider
    public Map getMaterialsDescription() {
    }

    public String getRedirectLocation() {
    }

    public S3ObjectId getS3ObjectId() {
    }

    public String getStorageClass() {
    }

    public String getSuffix() {
    }

    public void setAccessControlList(AccessControlList accessControlList0) {
    }

    public void setCannedAcl(CannedAccessControlList cannedAccessControlList0) {
    }

    public void setRedirectLocation(String s) {
    }

    public void setStorageClass(StorageClass storageClass0) {
    }

    public void setStorageClass(String s) {
    }

    public PutInstructionFileRequest withAccessControlList(AccessControlList accessControlList0) {
    }

    public PutInstructionFileRequest withCannedAcl(CannedAccessControlList cannedAccessControlList0) {
    }

    public PutInstructionFileRequest withRedirectLocation(String s) {
    }

    public PutInstructionFileRequest withStorageClass(StorageClass storageClass0) {
        this.setStorageClass(storageClass0);
        return this;
    }

    public PutInstructionFileRequest withStorageClass(String s) {
    }
}

