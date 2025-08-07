package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.internal.ReleasableInputStream;
import com.amazonaws.internal.ResettableInputStream;
import com.amazonaws.internal.SdkFilterInputStream;
import com.amazonaws.logging.Log;
import com.amazonaws.services.kms.AWSKMSClient;
import com.amazonaws.services.kms.model.GenerateDataKeyRequest;
import com.amazonaws.services.kms.model.GenerateDataKeyResult;
import com.amazonaws.services.s3.internal.S3Direct;
import com.amazonaws.services.s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.s3.model.AbstractPutObjectRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.s3.model.CopyPartRequest;
import com.amazonaws.services.s3.model.CopyPartResult;
import com.amazonaws.services.s3.model.CryptoConfiguration;
import com.amazonaws.services.s3.model.CryptoStorageMode;
import com.amazonaws.services.s3.model.EncryptionMaterials;
import com.amazonaws.services.s3.model.EncryptionMaterialsProvider;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutInstructionFileRequest;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;
import com.amazonaws.services.s3.model.S3DataSource.Utils;
import com.amazonaws.services.s3.model.S3ObjectId;
import com.amazonaws.services.s3.model.UploadObjectRequest;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.amazonaws.services.s3.model.UploadPartResult;
import com.amazonaws.util.BinaryUtils;
import com.amazonaws.util.LengthCheckInputStream;
import com.amazonaws.util.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Provider;
import java.util.Map;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public abstract class S3CryptoModuleBase extends S3CryptoModule {
    protected static final int DEFAULT_BUFFER_SIZE;
    private static final boolean IS_MULTI_PART;
    private static final int MAX_RETRY_COUNT;
    protected final ContentCryptoScheme contentCryptoScheme;
    protected final CryptoConfiguration cryptoConfig;
    protected final S3CryptoScheme cryptoScheme;
    protected final EncryptionMaterialsProvider kekMaterialsProvider;
    protected final AWSKMSClient kms;
    protected final Log log;
    protected final Map multipartUploadContexts;
    protected final S3Direct s3;

    protected S3CryptoModuleBase(AWSKMSClient aWSKMSClient0, S3Direct s3Direct0, AWSCredentialsProvider aWSCredentialsProvider0, EncryptionMaterialsProvider encryptionMaterialsProvider0, CryptoConfiguration cryptoConfiguration0) {
    }

    protected S3CryptoModuleBase(S3Direct s3Direct0, AWSCredentialsProvider aWSCredentialsProvider0, EncryptionMaterialsProvider encryptionMaterialsProvider0, CryptoConfiguration cryptoConfiguration0) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModule
    public final void abortMultipartUploadSecurely(AbortMultipartUploadRequest abortMultipartUploadRequest0) {
    }

    final AmazonWebServiceRequest appendUserAgent(AmazonWebServiceRequest amazonWebServiceRequest0, String s) {
        amazonWebServiceRequest0.getRequestClientOptions().appendUserAgent(s);
        return amazonWebServiceRequest0;
    }

    private ContentCryptoMaterial buildContentCryptoMaterial(EncryptionMaterials encryptionMaterials0, Provider provider0, AmazonWebServiceRequest amazonWebServiceRequest0) {
        byte[] arr_b = new byte[this.contentCryptoScheme.getIVLengthInBytes()];
        this.cryptoScheme.getSecureRandom().nextBytes(arr_b);
        if(encryptionMaterials0.isKMSEnabled()) {
            Map map0 = ContentCryptoMaterial.mergeMaterialDescriptions(encryptionMaterials0, amazonWebServiceRequest0);
            GenerateDataKeyRequest generateDataKeyRequest0 = new GenerateDataKeyRequest().withEncryptionContext(map0).withKeyId(encryptionMaterials0.getCustomerMasterKeyId()).withKeySpec(this.contentCryptoScheme.getKeySpec());
            generateDataKeyRequest0.withGeneralProgressListener(amazonWebServiceRequest0.getGeneralProgressListener()).withRequestMetricCollector(amazonWebServiceRequest0.getRequestMetricCollector());
            GenerateDataKeyResult generateDataKeyResult0 = this.kms.generateDataKey(generateDataKeyRequest0);
            return ContentCryptoMaterial.wrap(new SecretKeySpec(BinaryUtils.copyAllBytesFrom(generateDataKeyResult0.getPlaintext()), this.contentCryptoScheme.getKeyGeneratorAlgorithm()), arr_b, this.contentCryptoScheme, provider0, new KMSSecuredCEK(BinaryUtils.copyAllBytesFrom(generateDataKeyResult0.getCiphertextBlob()), map0));
        }
        return ContentCryptoMaterial.create(this.generateCEK(encryptionMaterials0, provider0), arr_b, encryptionMaterials0, this.cryptoScheme, provider0, this.kms, amazonWebServiceRequest0);
    }

    private ContentCryptoMaterial ccmFromJson(String s) {
    }

    abstract CipherLite cipherLiteForNextPart(MultipartUploadCryptoContext arg1);

    protected abstract long ciphertextLength(long arg1);

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModule
    public CompleteMultipartUploadResult completeMultipartUploadSecurely(CompleteMultipartUploadRequest completeMultipartUploadRequest0) {
    }

    abstract long computeLastPartSize(UploadPartRequest arg1);

    private ContentCryptoMaterial contentCryptoMaterialOf(S3ObjectWrapper s3ObjectWrapper0) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModule
    public final CopyPartResult copyPartSecurely(CopyPartRequest copyPartRequest0) {
    }

    protected final ContentCryptoMaterial createContentCryptoMaterial(AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    final GetObjectRequest createInstructionGetRequest(S3ObjectId s3ObjectId0) {
    }

    final GetObjectRequest createInstructionGetRequest(S3ObjectId s3ObjectId0, String s) {
    }

    protected final PutObjectRequest createInstructionPutRequest(String s, String s1, ContentCryptoMaterial contentCryptoMaterial0) {
    }

    final S3ObjectWrapper fetchInstructionFile(S3ObjectId s3ObjectId0, String s) {
    }

    protected final SecretKey generateCEK(EncryptionMaterials encryptionMaterials0, Provider provider0) {
    }

    static long[] getAdjustedCryptoRange(long[] arr_v) {
    }

    private static long getCipherBlockLowerBound(long v) {
    }

    private static long getCipherBlockUpperBound(long v) {
    }

    public final S3CryptoScheme getS3CryptoScheme() {
        return this.cryptoScheme;
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModule
    public InitiateMultipartUploadResult initiateMultipartUploadSecurely(InitiateMultipartUploadRequest initiateMultipartUploadRequest0) {
    }

    private ContentCryptoMaterial newContentCryptoMaterial(EncryptionMaterialsProvider encryptionMaterialsProvider0, Provider provider0, AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    private ContentCryptoMaterial newContentCryptoMaterial(EncryptionMaterialsProvider encryptionMaterialsProvider0, Map map0, Provider provider0, AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    protected final CipherLiteInputStream newMultipartS3CipherInputStream(UploadPartRequest uploadPartRequest0, CipherLite cipherLite0) {
    }

    private CipherLiteInputStream newS3CipherLiteInputStream(AbstractPutObjectRequest abstractPutObjectRequest0, ContentCryptoMaterial contentCryptoMaterial0, long v) {
        File file0 = abstractPutObjectRequest0.getFile();
        InputStream inputStream0 = abstractPutObjectRequest0.getInputStream();
        ReleasableInputStream releasableInputStream0 = null;
        if(file0 != null) {
            goto label_7;
        }
        else if(inputStream0 != null) {
            try {
                releasableInputStream0 = ReleasableInputStream.wrap(inputStream0);
                goto label_8;
            label_7:
                releasableInputStream0 = new ResettableInputStream(file0);
            label_8:
                if(v > -1L) {
                    releasableInputStream0 = new LengthCheckInputStream(releasableInputStream0, v, false);
                }
                CipherLite cipherLite0 = contentCryptoMaterial0.getCipherLite();
                return cipherLite0.markSupported() ? new CipherLiteInputStream(releasableInputStream0, cipherLite0, 0x800) : new RenewableCipherLiteInputStream(releasableInputStream0, cipherLite0, 0x800);
            }
            catch(Exception exception0) {
                Utils.cleanupDataSource(abstractPutObjectRequest0, file0, inputStream0, releasableInputStream0, this.log);
                throw new AmazonClientException("Unable to create cipher input stream", exception0);
            }
        }
        goto label_8;
    }

    abstract MultipartUploadCryptoContext newUploadContext(InitiateMultipartUploadRequest arg1, ContentCryptoMaterial arg2);

    protected final long plaintextLength(AbstractPutObjectRequest abstractPutObjectRequest0, ObjectMetadata objectMetadata0) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModule
    public final PutObjectResult putInstructionFileSecurely(PutInstructionFileRequest putInstructionFileRequest0) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModule
    public final void putLocalObjectSecurely(UploadObjectRequest uploadObjectRequest0, String s, OutputStream outputStream0) throws IOException {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModule
    public PutObjectResult putObjectSecurely(PutObjectRequest putObjectRequest0) {
        this.appendUserAgent(putObjectRequest0, "com.amazonaws.services.s3.AmazonS3EncryptionClient/2.16.11");
        return this.cryptoConfig.getStorageMode() == CryptoStorageMode.InstructionFile ? this.putObjectUsingInstructionFile(putObjectRequest0) : this.putObjectUsingMetadata(putObjectRequest0);
    }

    private PutObjectResult putObjectUsingInstructionFile(PutObjectRequest putObjectRequest0) {
    }

    private PutObjectResult putObjectUsingMetadata(PutObjectRequest putObjectRequest0) {
        PutObjectResult putObjectResult0;
        ContentCryptoMaterial contentCryptoMaterial0 = this.createContentCryptoMaterial(putObjectRequest0);
        File file0 = putObjectRequest0.getFile();
        InputStream inputStream0 = putObjectRequest0.getInputStream();
        PutObjectRequest putObjectRequest1 = (PutObjectRequest)this.wrapWithCipher(putObjectRequest0, contentCryptoMaterial0);
        putObjectRequest0.setMetadata(this.updateMetadataWithContentCryptoMaterial(putObjectRequest0.getMetadata(), putObjectRequest0.getFile(), contentCryptoMaterial0));
        try {
            putObjectResult0 = this.s3.putObject(putObjectRequest1);
        }
        catch(Throwable throwable0) {
            Utils.cleanupDataSource(putObjectRequest0, file0, inputStream0, putObjectRequest1.getInputStream(), this.log);
            throw throwable0;
        }
        Utils.cleanupDataSource(putObjectRequest0, file0, inputStream0, putObjectRequest1.getInputStream(), this.log);
        return putObjectResult0;
    }

    protected void securityCheck(ContentCryptoMaterial contentCryptoMaterial0, S3ObjectWrapper s3ObjectWrapper0) {
    }

    protected final PutObjectRequest updateInstructionPutRequest(PutObjectRequest putObjectRequest0, ContentCryptoMaterial contentCryptoMaterial0) {
        byte[] arr_b = contentCryptoMaterial0.toJsonString(this.cryptoConfig.getCryptoMode()).getBytes(StringUtils.UTF8);
        ObjectMetadata objectMetadata0 = putObjectRequest0.getMetadata();
        if(objectMetadata0 == null) {
            objectMetadata0 = new ObjectMetadata();
            putObjectRequest0.setMetadata(objectMetadata0);
        }
        objectMetadata0.setContentLength(((long)arr_b.length));
        objectMetadata0.addUserMetadata("x-amz-crypto-instr-file", "");
        putObjectRequest0.setMetadata(objectMetadata0);
        putObjectRequest0.setInputStream(new ByteArrayInputStream(arr_b));
        return putObjectRequest0;
    }

    protected final ObjectMetadata updateMetadataWithContentCryptoMaterial(ObjectMetadata objectMetadata0, File file0, ContentCryptoMaterial contentCryptoMaterial0) {
    }

    abstract void updateUploadContext(MultipartUploadCryptoContext arg1, SdkFilterInputStream arg2);

    @Override  // com.amazonaws.services.s3.internal.crypto.S3CryptoModule
    public UploadPartResult uploadPartSecurely(UploadPartRequest uploadPartRequest0) {
    }

    abstract SdkFilterInputStream wrapForMultipart(CipherLiteInputStream arg1, long arg2);

    protected final AbstractPutObjectRequest wrapWithCipher(AbstractPutObjectRequest abstractPutObjectRequest0, ContentCryptoMaterial contentCryptoMaterial0) {
    }
}

