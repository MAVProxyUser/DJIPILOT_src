package com.amazonaws.services.s3;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.services.kms.AWSKMSClient;
import com.amazonaws.services.s3.internal.S3Direct;
import com.amazonaws.services.s3.internal.crypto.S3CryptoModule;
import com.amazonaws.services.s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.s3.model.CopyPartRequest;
import com.amazonaws.services.s3.model.CopyPartResult;
import com.amazonaws.services.s3.model.CryptoConfiguration;
import com.amazonaws.services.s3.model.DeleteObjectRequest;
import com.amazonaws.services.s3.model.EncryptionMaterials;
import com.amazonaws.services.s3.model.EncryptionMaterialsProvider;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutInstructionFileRequest;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.StaticEncryptionMaterialsProvider;
import com.amazonaws.services.s3.model.UploadObjectRequest;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.amazonaws.services.s3.model.UploadPartResult;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class AmazonS3EncryptionClient extends AmazonS3Client implements AmazonS3Encryption {
    final class S3DirectImpl extends S3Direct {
        private S3DirectImpl(AmazonS3EncryptionClient amazonS3EncryptionClient0) {
        }

        S3DirectImpl(AmazonS3EncryptionClient amazonS3EncryptionClient0, com.amazonaws.services.s3.AmazonS3EncryptionClient.1 amazonS3EncryptionClient$10) {
        }

        @Override  // com.amazonaws.services.s3.internal.S3Direct
        public void abortMultipartUpload(AbortMultipartUploadRequest abortMultipartUploadRequest0) {
        }

        @Override  // com.amazonaws.services.s3.internal.S3Direct
        public CompleteMultipartUploadResult completeMultipartUpload(CompleteMultipartUploadRequest completeMultipartUploadRequest0) {
            return AmazonS3EncryptionClient.access$401(AmazonS3EncryptionClient.this, completeMultipartUploadRequest0);
        }

        @Override  // com.amazonaws.services.s3.internal.S3Direct
        public CopyPartResult copyPart(CopyPartRequest copyPartRequest0) {
        }

        @Override  // com.amazonaws.services.s3.internal.S3Direct
        public ObjectMetadata getObject(GetObjectRequest getObjectRequest0, File file0) {
        }

        @Override  // com.amazonaws.services.s3.internal.S3Direct
        public S3Object getObject(GetObjectRequest getObjectRequest0) {
        }

        @Override  // com.amazonaws.services.s3.internal.S3Direct
        public InitiateMultipartUploadResult initiateMultipartUpload(InitiateMultipartUploadRequest initiateMultipartUploadRequest0) {
            return AmazonS3EncryptionClient.access$501(AmazonS3EncryptionClient.this, initiateMultipartUploadRequest0);
        }

        @Override  // com.amazonaws.services.s3.internal.S3Direct
        public PutObjectResult putObject(PutObjectRequest putObjectRequest0) {
        }

        @Override  // com.amazonaws.services.s3.internal.S3Direct
        public UploadPartResult uploadPart(UploadPartRequest uploadPartRequest0) throws AmazonClientException, AmazonServiceException {
        }
    }

    public static final String USER_AGENT;
    private final S3CryptoModule crypto;
    private final boolean isKMSClientInternal;
    private final AWSKMSClient kms;

    static {
    }

    public AmazonS3EncryptionClient(AWSCredentials aWSCredentials0, EncryptionMaterials encryptionMaterials0) {
    }

    public AmazonS3EncryptionClient(AWSCredentials aWSCredentials0, EncryptionMaterials encryptionMaterials0, ClientConfiguration clientConfiguration0, CryptoConfiguration cryptoConfiguration0) {
        this(aWSCredentials0, new StaticEncryptionMaterialsProvider(encryptionMaterials0), clientConfiguration0, cryptoConfiguration0);
    }

    public AmazonS3EncryptionClient(AWSCredentials aWSCredentials0, EncryptionMaterials encryptionMaterials0, CryptoConfiguration cryptoConfiguration0) {
    }

    public AmazonS3EncryptionClient(AWSCredentials aWSCredentials0, EncryptionMaterialsProvider encryptionMaterialsProvider0) {
    }

    public AmazonS3EncryptionClient(AWSCredentials aWSCredentials0, EncryptionMaterialsProvider encryptionMaterialsProvider0, ClientConfiguration clientConfiguration0, CryptoConfiguration cryptoConfiguration0) {
    }

    public AmazonS3EncryptionClient(AWSCredentials aWSCredentials0, EncryptionMaterialsProvider encryptionMaterialsProvider0, CryptoConfiguration cryptoConfiguration0) {
    }

    public AmazonS3EncryptionClient(AWSCredentialsProvider aWSCredentialsProvider0, EncryptionMaterialsProvider encryptionMaterialsProvider0) {
    }

    public AmazonS3EncryptionClient(AWSCredentialsProvider aWSCredentialsProvider0, EncryptionMaterialsProvider encryptionMaterialsProvider0, ClientConfiguration clientConfiguration0, CryptoConfiguration cryptoConfiguration0) {
        this(aWSCredentialsProvider0, encryptionMaterialsProvider0, clientConfiguration0, cryptoConfiguration0, null);
    }

    public AmazonS3EncryptionClient(AWSCredentialsProvider aWSCredentialsProvider0, EncryptionMaterialsProvider encryptionMaterialsProvider0, ClientConfiguration clientConfiguration0, CryptoConfiguration cryptoConfiguration0, RequestMetricCollector requestMetricCollector0) {
    }

    public AmazonS3EncryptionClient(AWSCredentialsProvider aWSCredentialsProvider0, EncryptionMaterialsProvider encryptionMaterialsProvider0, CryptoConfiguration cryptoConfiguration0) {
    }

    public AmazonS3EncryptionClient(AWSKMSClient aWSKMSClient0, AWSCredentialsProvider aWSCredentialsProvider0, EncryptionMaterialsProvider encryptionMaterialsProvider0, ClientConfiguration clientConfiguration0, CryptoConfiguration cryptoConfiguration0, RequestMetricCollector requestMetricCollector0) {
    }

    public AmazonS3EncryptionClient(EncryptionMaterials encryptionMaterials0) {
    }

    public AmazonS3EncryptionClient(EncryptionMaterials encryptionMaterials0, CryptoConfiguration cryptoConfiguration0) {
    }

    public AmazonS3EncryptionClient(EncryptionMaterialsProvider encryptionMaterialsProvider0) {
        this(((AWSCredentialsProvider)0), encryptionMaterialsProvider0, new ClientConfiguration(), new CryptoConfiguration());
    }

    public AmazonS3EncryptionClient(EncryptionMaterialsProvider encryptionMaterialsProvider0, CryptoConfiguration cryptoConfiguration0) {
        this(((AWSCredentialsProvider)0), encryptionMaterialsProvider0, new ClientConfiguration(), cryptoConfiguration0);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3Client, com.amazonaws.services.s3.AmazonS3
    public void abortMultipartUpload(AbortMultipartUploadRequest abortMultipartUploadRequest0) {
    }

    static PutObjectResult access$101(AmazonS3EncryptionClient amazonS3EncryptionClient0, PutObjectRequest putObjectRequest0) throws AmazonClientException, AmazonServiceException {
    }

    static S3Object access$201(AmazonS3EncryptionClient amazonS3EncryptionClient0, GetObjectRequest getObjectRequest0) throws AmazonClientException, AmazonServiceException {
    }

    static ObjectMetadata access$301(AmazonS3EncryptionClient amazonS3EncryptionClient0, GetObjectRequest getObjectRequest0, File file0) throws AmazonClientException, AmazonServiceException {
    }

    static CompleteMultipartUploadResult access$401(AmazonS3EncryptionClient amazonS3EncryptionClient0, CompleteMultipartUploadRequest completeMultipartUploadRequest0) throws AmazonClientException, AmazonServiceException {
    }

    static InitiateMultipartUploadResult access$501(AmazonS3EncryptionClient amazonS3EncryptionClient0, InitiateMultipartUploadRequest initiateMultipartUploadRequest0) throws AmazonClientException, AmazonServiceException {
    }

    static UploadPartResult access$601(AmazonS3EncryptionClient amazonS3EncryptionClient0, UploadPartRequest uploadPartRequest0) throws AmazonClientException, AmazonServiceException {
    }

    static CopyPartResult access$701(AmazonS3EncryptionClient amazonS3EncryptionClient0, CopyPartRequest copyPartRequest0) {
    }

    static void access$801(AmazonS3EncryptionClient amazonS3EncryptionClient0, AbortMultipartUploadRequest abortMultipartUploadRequest0) throws AmazonClientException, AmazonServiceException {
    }

    private void assertParameterNotNull(Object object0, String s) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3Client, com.amazonaws.services.s3.AmazonS3
    public CompleteMultipartUploadResult completeMultipartUpload(CompleteMultipartUploadRequest completeMultipartUploadRequest0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3Client, com.amazonaws.services.s3.AmazonS3
    public CopyPartResult copyPart(CopyPartRequest copyPartRequest0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3Client, com.amazonaws.services.s3.AmazonS3
    public void deleteObject(DeleteObjectRequest deleteObjectRequest0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3Client, com.amazonaws.services.s3.AmazonS3
    public ObjectMetadata getObject(GetObjectRequest getObjectRequest0, File file0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3Client, com.amazonaws.services.s3.AmazonS3
    public S3Object getObject(GetObjectRequest getObjectRequest0) {
        return this.crypto.getObjectSecurely(getObjectRequest0);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3Client, com.amazonaws.services.s3.AmazonS3
    public InitiateMultipartUploadResult initiateMultipartUpload(InitiateMultipartUploadRequest initiateMultipartUploadRequest0) {
    }

    private AWSKMSClient newAWSKMSClient(AWSCredentialsProvider aWSCredentialsProvider0, ClientConfiguration clientConfiguration0, CryptoConfiguration cryptoConfiguration0, RequestMetricCollector requestMetricCollector0) {
    }

    private Throwable onAbort(UploadObjectObserver uploadObjectObserver0, Throwable throwable0) {
    }

    public PutObjectResult putInstructionFile(PutInstructionFileRequest putInstructionFileRequest0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3Client, com.amazonaws.services.s3.AmazonS3
    public PutObjectResult putObject(PutObjectRequest putObjectRequest0) {
    }

    @Override  // com.amazonaws.AmazonWebServiceClient
    public void shutdown() {
    }

    public CompleteMultipartUploadResult uploadObject(UploadObjectRequest uploadObjectRequest0) throws IOException, InterruptedException, ExecutionException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3Client, com.amazonaws.services.s3.AmazonS3
    public UploadPartResult uploadPart(UploadPartRequest uploadPartRequest0) throws AmazonClientException, AmazonServiceException {
    }

    class com.amazonaws.services.s3.AmazonS3EncryptionClient.1 {
    }

}

