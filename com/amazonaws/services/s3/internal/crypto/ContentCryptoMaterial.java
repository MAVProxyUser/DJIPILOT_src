package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.services.kms.AWSKMSClient;
import com.amazonaws.services.s3.KeyWrapException;
import com.amazonaws.services.s3.model.CryptoMode;
import com.amazonaws.services.s3.model.EncryptionMaterials;
import com.amazonaws.services.s3.model.EncryptionMaterialsAccessor;
import com.amazonaws.services.s3.model.ExtraMaterialsDescription;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.util.Base64;
import java.io.IOException;
import java.io.InputStream;
import java.security.Provider;
import java.security.SecureRandom;
import java.util.Map;
import javax.crypto.SecretKey;

final class ContentCryptoMaterial {
    private final CipherLite cipherLite;
    private final byte[] encryptedCEK;
    private final Map kekMaterialsDescription;
    private final String keyWrappingAlgorithm;

    ContentCryptoMaterial(Map map0, byte[] arr_b, String s, CipherLite cipherLite0) {
    }

    private static SecretKey cek(byte[] arr_b, String s, EncryptionMaterials encryptionMaterials0, Provider provider0, ContentCryptoScheme contentCryptoScheme0, AWSKMSClient aWSKMSClient0) {
    }

    private static SecretKey cekByKMS(byte[] arr_b, String s, EncryptionMaterials encryptionMaterials0, ContentCryptoScheme contentCryptoScheme0, AWSKMSClient aWSKMSClient0) {
    }

    private static String convertStreamToString(InputStream inputStream0) throws IOException {
    }

    static ContentCryptoMaterial create(SecretKey secretKey0, byte[] arr_b, EncryptionMaterials encryptionMaterials0, ContentCryptoScheme contentCryptoScheme0, S3CryptoScheme s3CryptoScheme0, Provider provider0, AWSKMSClient aWSKMSClient0, AmazonWebServiceRequest amazonWebServiceRequest0) {
        return ContentCryptoMaterial.doCreate(secretKey0, arr_b, encryptionMaterials0, contentCryptoScheme0, s3CryptoScheme0, provider0, aWSKMSClient0, amazonWebServiceRequest0);
    }

    static ContentCryptoMaterial create(SecretKey secretKey0, byte[] arr_b, EncryptionMaterials encryptionMaterials0, S3CryptoScheme s3CryptoScheme0, Provider provider0, AWSKMSClient aWSKMSClient0, AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    private static ContentCryptoMaterial doCreate(SecretKey secretKey0, byte[] arr_b, EncryptionMaterials encryptionMaterials0, ContentCryptoScheme contentCryptoScheme0, S3CryptoScheme s3CryptoScheme0, Provider provider0, AWSKMSClient aWSKMSClient0, AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    static ContentCryptoMaterial fromInstructionFile(Map map0, EncryptionMaterialsAccessor encryptionMaterialsAccessor0, Provider provider0, boolean z, AWSKMSClient aWSKMSClient0) {
    }

    static ContentCryptoMaterial fromInstructionFile(Map map0, EncryptionMaterialsAccessor encryptionMaterialsAccessor0, Provider provider0, long[] arr_v, ExtraMaterialsDescription extraMaterialsDescription0, boolean z, AWSKMSClient aWSKMSClient0) {
        return ContentCryptoMaterial.fromInstructionFile0(map0, encryptionMaterialsAccessor0, provider0, arr_v, extraMaterialsDescription0, z, aWSKMSClient0);
    }

    private static ContentCryptoMaterial fromInstructionFile0(Map map0, EncryptionMaterialsAccessor encryptionMaterialsAccessor0, Provider provider0, long[] arr_v, ExtraMaterialsDescription extraMaterialsDescription0, boolean z, AWSKMSClient aWSKMSClient0) {
    }

    static ContentCryptoMaterial fromObjectMetadata(ObjectMetadata objectMetadata0, EncryptionMaterialsAccessor encryptionMaterialsAccessor0, Provider provider0, boolean z, AWSKMSClient aWSKMSClient0) {
        return ContentCryptoMaterial.fromObjectMetadata0(objectMetadata0, encryptionMaterialsAccessor0, provider0, null, ExtraMaterialsDescription.NONE, z, aWSKMSClient0);
    }

    static ContentCryptoMaterial fromObjectMetadata(ObjectMetadata objectMetadata0, EncryptionMaterialsAccessor encryptionMaterialsAccessor0, Provider provider0, long[] arr_v, ExtraMaterialsDescription extraMaterialsDescription0, boolean z, AWSKMSClient aWSKMSClient0) {
    }

    private static ContentCryptoMaterial fromObjectMetadata0(ObjectMetadata objectMetadata0, EncryptionMaterialsAccessor encryptionMaterialsAccessor0, Provider provider0, long[] arr_v, ExtraMaterialsDescription extraMaterialsDescription0, boolean z, AWSKMSClient aWSKMSClient0) {
    }

    CipherLite getCipherLite() {
    }

    ContentCryptoScheme getContentCryptoScheme() {
    }

    byte[] getEncryptedCEK() {
    }

    Map getKEKMaterialsDescription() {
    }

    String getKeyWrappingAlgorithm() {
        return this.keyWrappingAlgorithm;
    }

    private String kekMaterialDescAsJson() {
    }

    private static Map matdescFromJson(String s) {
    }

    static Map mergeMaterialDescriptions(EncryptionMaterials encryptionMaterials0, AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    private static KeyWrapException newKeyWrapException() {
    }

    static String parseInstructionFile(S3Object s3Object0) {
        try {
            return ContentCryptoMaterial.convertStreamToString(s3Object0.getObjectContent());
        }
        catch(Exception exception0) {
            throw new AmazonClientException("Error parsing JSON instruction file", exception0);
        }
    }

    ContentCryptoMaterial recreate(EncryptionMaterials encryptionMaterials0, EncryptionMaterialsAccessor encryptionMaterialsAccessor0, S3CryptoScheme s3CryptoScheme0, Provider provider0, AWSKMSClient aWSKMSClient0, AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    ContentCryptoMaterial recreate(Map map0, EncryptionMaterialsAccessor encryptionMaterialsAccessor0, S3CryptoScheme s3CryptoScheme0, Provider provider0, AWSKMSClient aWSKMSClient0, AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    private static SecuredCEK secureCEK(SecretKey secretKey0, EncryptionMaterials encryptionMaterials0, S3KeyWrapScheme s3KeyWrapScheme0, SecureRandom secureRandom0, Provider provider0, AWSKMSClient aWSKMSClient0, AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    String toJsonString() {
    }

    String toJsonString(CryptoMode cryptoMode0) {
    }

    private String toJsonStringEO() {
    }

    private ObjectMetadata toObjectMetadata(ObjectMetadata objectMetadata0) {
        objectMetadata0.addUserMetadata("x-amz-key-v2", Base64.encodeAsString(this.getEncryptedCEK()));
        objectMetadata0.addUserMetadata("x-amz-iv", Base64.encodeAsString(this.cipherLite.getIV()));
        objectMetadata0.addUserMetadata("x-amz-matdesc", this.kekMaterialDescAsJson());
        ContentCryptoScheme contentCryptoScheme0 = this.getContentCryptoScheme();
        objectMetadata0.addUserMetadata("x-amz-cek-alg", contentCryptoScheme0.getCipherAlgorithm());
        int v = contentCryptoScheme0.getTagLengthInBits();
        if(v > 0) {
            objectMetadata0.addUserMetadata("x-amz-tag-len", String.valueOf(v));
        }
        String s = this.getKeyWrappingAlgorithm();
        if(s != null) {
            objectMetadata0.addUserMetadata("x-amz-wrap-alg", s);
        }
        return objectMetadata0;
    }

    ObjectMetadata toObjectMetadata(ObjectMetadata objectMetadata0, CryptoMode cryptoMode0) {
    }

    private ObjectMetadata toObjectMetadataEO(ObjectMetadata objectMetadata0) {
    }

    private boolean usesKMSKey() {
    }

    public static ContentCryptoMaterial wrap(SecretKey secretKey0, byte[] arr_b, ContentCryptoScheme contentCryptoScheme0, Provider provider0, SecuredCEK securedCEK0) {
    }
}

