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
import java.util.Map;

class S3CryptoModuleAE extends S3CryptoModuleBase {
    private static final int BIT_SIZE;
    private static final int DEFAULT_BYTE_SIZE;

    static {
    }

    S3CryptoModuleAE(AWSKMSClient aWSKMSClient0, S3Direct s3Direct0, AWSCredentialsProvider aWSCredentialsProvider0, EncryptionMaterialsProvider encryptionMaterialsProvider0, CryptoConfiguration cryptoConfiguration0) {
    }

    S3CryptoModuleAE(AWSKMSClient aWSKMSClient0, S3Direct s3Direct0, EncryptionMaterialsProvider encryptionMaterialsProvider0, CryptoConfiguration cryptoConfiguration0) {
    }

    S3CryptoModuleAE(S3Direct s3Direct0, EncryptionMaterialsProvider encryptionMaterialsProvider0, CryptoConfiguration cryptoConfiguration0) {
    }

    protected final S3ObjectWrapper adjustToDesiredRange(S3ObjectWrapper s3ObjectWrapper0, long[] arr_v, Map map0) {
    }

    private void assertParameterNotNull(Object object0, String s) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModuleBase
    final CipherLite cipherLiteForNextPart(MultipartUploadCryptoContext multipartUploadCryptoContext0) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModuleBase
    protected final long ciphertextLength(long v) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModuleBase
    final long computeLastPartSize(UploadPartRequest uploadPartRequest0) {
    }

    private S3Object decipher(GetObjectRequest getObjectRequest0, long[] arr_v, long[] arr_v1, S3Object s3Object0) {
    }

    private S3Object decipherWithInstFileSuffix(GetObjectRequest getObjectRequest0, long[] arr_v, long[] arr_v1, S3Object s3Object0, String s) {
    }

    private S3Object decipherWithInstructionFile(GetObjectRequest getObjectRequest0, long[] arr_v, long[] arr_v1, S3ObjectWrapper s3ObjectWrapper0, S3ObjectWrapper s3ObjectWrapper1) {
    }

    private S3Object decipherWithMetadata(GetObjectRequest getObjectRequest0, long[] arr_v, long[] arr_v1, S3ObjectWrapper s3ObjectWrapper0) {
    }

    private S3ObjectWrapper decrypt(S3ObjectWrapper s3ObjectWrapper0, ContentCryptoMaterial contentCryptoMaterial0, long[] arr_v) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModule
    public ObjectMetadata getObjectSecurely(GetObjectRequest getObjectRequest0, File file0) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModule
    public S3Object getObjectSecurely(GetObjectRequest getObjectRequest0) {
    }

    protected boolean isStrict() {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModuleBase
    final MultipartUploadCryptoContext newUploadContext(InitiateMultipartUploadRequest initiateMultipartUploadRequest0, ContentCryptoMaterial contentCryptoMaterial0) {
        return new MultipartUploadCryptoContext(initiateMultipartUploadRequest0.getBucketName(), initiateMultipartUploadRequest0.getKey(), contentCryptoMaterial0);
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModuleBase
    final void updateUploadContext(MultipartUploadCryptoContext multipartUploadCryptoContext0, SdkFilterInputStream sdkFilterInputStream0) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModuleBase
    final SdkFilterInputStream wrapForMultipart(CipherLiteInputStream cipherLiteInputStream0, long v) {
        return cipherLiteInputStream0;
    }
}

