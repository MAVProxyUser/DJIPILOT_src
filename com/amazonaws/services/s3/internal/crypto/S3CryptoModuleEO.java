package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.internal.SdkFilterInputStream;
import com.amazonaws.services.kms.AWSKMSClient;
import com.amazonaws.services.s3.internal.S3Direct;
import com.amazonaws.services.s3.model.CryptoConfiguration;
import com.amazonaws.services.s3.model.EncryptionMaterialsProvider;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.UploadPartRequest;
import java.io.File;

class S3CryptoModuleEO extends S3CryptoModuleBase {
    S3CryptoModuleEO(AWSKMSClient aWSKMSClient0, S3Direct s3Direct0, AWSCredentialsProvider aWSCredentialsProvider0, EncryptionMaterialsProvider encryptionMaterialsProvider0, CryptoConfiguration cryptoConfiguration0) {
    }

    S3CryptoModuleEO(AWSKMSClient aWSKMSClient0, S3Direct s3Direct0, EncryptionMaterialsProvider encryptionMaterialsProvider0, CryptoConfiguration cryptoConfiguration0) {
    }

    S3CryptoModuleEO(S3Direct s3Direct0, EncryptionMaterialsProvider encryptionMaterialsProvider0, CryptoConfiguration cryptoConfiguration0) {
    }

    final CipherLite cipherLiteForNextPart(MultipartUploadCbcContext multipartUploadCbcContext0) {
        return multipartUploadCbcContext0.getCipherLite().createUsingIV(multipartUploadCbcContext0.getNextInitializationVector());
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModuleBase
    CipherLite cipherLiteForNextPart(MultipartUploadCryptoContext multipartUploadCryptoContext0) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModuleBase
    protected final long ciphertextLength(long v) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModuleBase
    final long computeLastPartSize(UploadPartRequest uploadPartRequest0) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModule
    public ObjectMetadata getObjectSecurely(GetObjectRequest getObjectRequest0, File file0) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModule
    public S3Object getObjectSecurely(GetObjectRequest getObjectRequest0) {
    }

    final MultipartUploadCbcContext newUploadContext(InitiateMultipartUploadRequest initiateMultipartUploadRequest0, ContentCryptoMaterial contentCryptoMaterial0) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModuleBase
    MultipartUploadCryptoContext newUploadContext(InitiateMultipartUploadRequest initiateMultipartUploadRequest0, ContentCryptoMaterial contentCryptoMaterial0) {
    }

    final void updateUploadContext(MultipartUploadCbcContext multipartUploadCbcContext0, SdkFilterInputStream sdkFilterInputStream0) {
        multipartUploadCbcContext0.setNextInitializationVector(((ByteRangeCapturingInputStream)sdkFilterInputStream0).getBlock());
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModuleBase
    void updateUploadContext(MultipartUploadCryptoContext multipartUploadCryptoContext0, SdkFilterInputStream sdkFilterInputStream0) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModuleBase
    SdkFilterInputStream wrapForMultipart(CipherLiteInputStream cipherLiteInputStream0, long v) {
        return this.wrapForMultipart(cipherLiteInputStream0, v);
    }

    final ByteRangeCapturingInputStream wrapForMultipart(CipherLiteInputStream cipherLiteInputStream0, long v) {
    }
}

