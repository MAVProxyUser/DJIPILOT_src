package com.amazonaws.services.s3;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceClient;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.HttpMethod;
import com.amazonaws.Request;
import com.amazonaws.Response;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.Signer;
import com.amazonaws.auth.SignerFactory;
import com.amazonaws.event.ProgressListenerCallbackExecutor;
import com.amazonaws.http.ExecutionContext;
import com.amazonaws.http.HttpClient;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.http.HttpResponseHandler;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.AwsSdkMetrics;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.regions.Region;
import com.amazonaws.services.s3.internal.AWSS3V4Signer;
import com.amazonaws.services.s3.internal.CompleteMultipartUploadRetryCondition;
import com.amazonaws.services.s3.internal.HeaderHandler;
import com.amazonaws.services.s3.internal.ResponseHeaderHandlerChain;
import com.amazonaws.services.s3.internal.S3ErrorResponseHandler;
import com.amazonaws.services.s3.internal.S3Signer;
import com.amazonaws.services.s3.internal.S3XmlResponseHandler;
import com.amazonaws.services.s3.internal.ServiceUtils.RetryableS3DownloadTask;
import com.amazonaws.services.s3.internal.ServiceUtils;
import com.amazonaws.services.s3.internal.SetObjectTaggingResponseHeaderHandler;
import com.amazonaws.services.s3.metrics.S3ServiceMetric;
import com.amazonaws.services.s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.s3.model.AccessControlList;
import com.amazonaws.services.s3.model.AmazonS3Exception;
import com.amazonaws.services.s3.model.Bucket;
import com.amazonaws.services.s3.model.BucketAccelerateConfiguration;
import com.amazonaws.services.s3.model.BucketCrossOriginConfiguration;
import com.amazonaws.services.s3.model.BucketLifecycleConfiguration;
import com.amazonaws.services.s3.model.BucketLoggingConfiguration;
import com.amazonaws.services.s3.model.BucketNotificationConfiguration;
import com.amazonaws.services.s3.model.BucketPolicy;
import com.amazonaws.services.s3.model.BucketReplicationConfiguration;
import com.amazonaws.services.s3.model.BucketTaggingConfiguration;
import com.amazonaws.services.s3.model.BucketVersioningConfiguration;
import com.amazonaws.services.s3.model.BucketWebsiteConfiguration;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.s3.model.CopyObjectRequest;
import com.amazonaws.services.s3.model.CopyObjectResult;
import com.amazonaws.services.s3.model.CopyPartRequest;
import com.amazonaws.services.s3.model.CopyPartResult;
import com.amazonaws.services.s3.model.CreateBucketRequest;
import com.amazonaws.services.s3.model.DeleteBucketAnalyticsConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteBucketAnalyticsConfigurationResult;
import com.amazonaws.services.s3.model.DeleteBucketCrossOriginConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteBucketInventoryConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteBucketInventoryConfigurationResult;
import com.amazonaws.services.s3.model.DeleteBucketLifecycleConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteBucketMetricsConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteBucketMetricsConfigurationResult;
import com.amazonaws.services.s3.model.DeleteBucketPolicyRequest;
import com.amazonaws.services.s3.model.DeleteBucketReplicationConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteBucketRequest;
import com.amazonaws.services.s3.model.DeleteBucketTaggingConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteBucketWebsiteConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteObjectRequest;
import com.amazonaws.services.s3.model.DeleteObjectTaggingRequest;
import com.amazonaws.services.s3.model.DeleteObjectTaggingResult;
import com.amazonaws.services.s3.model.DeleteObjectsRequest;
import com.amazonaws.services.s3.model.DeleteObjectsResult;
import com.amazonaws.services.s3.model.DeleteVersionRequest;
import com.amazonaws.services.s3.model.GeneratePresignedUrlRequest;
import com.amazonaws.services.s3.model.GenericBucketRequest;
import com.amazonaws.services.s3.model.GetBucketAccelerateConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketAclRequest;
import com.amazonaws.services.s3.model.GetBucketAnalyticsConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketAnalyticsConfigurationResult;
import com.amazonaws.services.s3.model.GetBucketCrossOriginConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketInventoryConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketInventoryConfigurationResult;
import com.amazonaws.services.s3.model.GetBucketLifecycleConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketLocationRequest;
import com.amazonaws.services.s3.model.GetBucketLoggingConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketMetricsConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketMetricsConfigurationResult;
import com.amazonaws.services.s3.model.GetBucketNotificationConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketPolicyRequest;
import com.amazonaws.services.s3.model.GetBucketReplicationConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketTaggingConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketVersioningConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketWebsiteConfigurationRequest;
import com.amazonaws.services.s3.model.GetObjectAclRequest;
import com.amazonaws.services.s3.model.GetObjectMetadataRequest;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.GetObjectTaggingRequest;
import com.amazonaws.services.s3.model.GetObjectTaggingResult;
import com.amazonaws.services.s3.model.GetRequestPaymentConfigurationRequest;
import com.amazonaws.services.s3.model.GetS3AccountOwnerRequest;
import com.amazonaws.services.s3.model.HeadBucketRequest;
import com.amazonaws.services.s3.model.HeadBucketResult;
import com.amazonaws.services.s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.s3.model.ListBucketAnalyticsConfigurationsRequest;
import com.amazonaws.services.s3.model.ListBucketAnalyticsConfigurationsResult;
import com.amazonaws.services.s3.model.ListBucketInventoryConfigurationsRequest;
import com.amazonaws.services.s3.model.ListBucketInventoryConfigurationsResult;
import com.amazonaws.services.s3.model.ListBucketMetricsConfigurationsRequest;
import com.amazonaws.services.s3.model.ListBucketMetricsConfigurationsResult;
import com.amazonaws.services.s3.model.ListBucketsRequest;
import com.amazonaws.services.s3.model.ListMultipartUploadsRequest;
import com.amazonaws.services.s3.model.ListNextBatchOfObjectsRequest;
import com.amazonaws.services.s3.model.ListNextBatchOfVersionsRequest;
import com.amazonaws.services.s3.model.ListObjectsRequest;
import com.amazonaws.services.s3.model.ListObjectsV2Request;
import com.amazonaws.services.s3.model.ListObjectsV2Result;
import com.amazonaws.services.s3.model.ListPartsRequest;
import com.amazonaws.services.s3.model.ListVersionsRequest;
import com.amazonaws.services.s3.model.MultiFactorAuthentication;
import com.amazonaws.services.s3.model.MultipartUploadListing;
import com.amazonaws.services.s3.model.ObjectListing;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.ObjectTagging;
import com.amazonaws.services.s3.model.Owner;
import com.amazonaws.services.s3.model.PartListing;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;
import com.amazonaws.services.s3.model.RequestPaymentConfiguration.Payer;
import com.amazonaws.services.s3.model.RequestPaymentConfiguration;
import com.amazonaws.services.s3.model.ResponseHeaderOverrides;
import com.amazonaws.services.s3.model.RestoreObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.SSEAwsKeyManagementParams;
import com.amazonaws.services.s3.model.SSECustomerKey;
import com.amazonaws.services.s3.model.SetBucketAccelerateConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketAclRequest;
import com.amazonaws.services.s3.model.SetBucketAnalyticsConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketAnalyticsConfigurationResult;
import com.amazonaws.services.s3.model.SetBucketCrossOriginConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketInventoryConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketInventoryConfigurationResult;
import com.amazonaws.services.s3.model.SetBucketLifecycleConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketLoggingConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketMetricsConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketMetricsConfigurationResult;
import com.amazonaws.services.s3.model.SetBucketNotificationConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketPolicyRequest;
import com.amazonaws.services.s3.model.SetBucketReplicationConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketTaggingConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketVersioningConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketWebsiteConfigurationRequest;
import com.amazonaws.services.s3.model.SetObjectAclRequest;
import com.amazonaws.services.s3.model.SetObjectTaggingRequest;
import com.amazonaws.services.s3.model.SetObjectTaggingResult;
import com.amazonaws.services.s3.model.SetRequestPaymentConfigurationRequest;
import com.amazonaws.services.s3.model.StorageClass;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.amazonaws.services.s3.model.UploadPartResult;
import com.amazonaws.services.s3.model.VersionListing;
import com.amazonaws.services.s3.model.analytics.AnalyticsConfiguration;
import com.amazonaws.services.s3.model.inventory.InventoryConfiguration;
import com.amazonaws.services.s3.model.metrics.MetricsConfiguration;
import com.amazonaws.services.s3.model.transform.AclXmlFactory;
import com.amazonaws.services.s3.model.transform.BucketConfigurationXmlFactory;
import com.amazonaws.services.s3.model.transform.HeadBucketResultHandler;
import com.amazonaws.services.s3.model.transform.ObjectTaggingXmlFactory;
import com.amazonaws.services.s3.model.transform.RequestPaymentConfigurationXmlFactory;
import com.amazonaws.services.s3.model.transform.Unmarshallers.BucketLifecycleConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.DeleteBucketAnalyticsConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.GetBucketAnalyticsConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.GetBucketInventoryConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.ListBucketAnalyticsConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.ListObjectsUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.ListObjectsV2Unmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.SetBucketMetricsConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.SetObjectTaggingResponseUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.AWSRequestMetrics.Field;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.AwsHostNameUtils;
import com.amazonaws.util.Base64;
import com.amazonaws.util.BinaryUtils;
import com.amazonaws.util.Md5Utils;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.ValidationUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public class AmazonS3Client extends AmazonWebServiceClient implements AmazonS3 {
    private static final int BUCKET_REGION_CACHE_SIZE;
    public static final String S3_SERVICE_NAME;
    private static final String S3_SIGNER;
    private static final String S3_V4_SIGNER;
    private final AWSCredentialsProvider awsCredentialsProvider;
    private static final BucketConfigurationXmlFactory bucketConfigurationXmlFactory;
    private static final Map bucketRegionCache;
    protected S3ClientOptions clientOptions;
    volatile String clientRegion;
    private final CompleteMultipartUploadRetryCondition completeMultipartUploadRetryCondition;
    private final S3ErrorResponseHandler errorResponseHandler;
    private static Log log;
    private int notificationThreshold;
    private static final RequestPaymentConfigurationXmlFactory requestPaymentConfigurationXmlFactory;
    private final S3XmlResponseHandler voidResponseHandler;

    static {
        AmazonS3Client.log = LogFactory.getLog(AmazonS3Client.class);
        AwsSdkMetrics.addAll(Arrays.asList(S3ServiceMetric.values()));
        SignerFactory.registerSigner("S3SignerType", S3Signer.class);
        SignerFactory.registerSigner("AWSS3V4SignerType", AWSS3V4Signer.class);
        AmazonS3Client.bucketConfigurationXmlFactory = new BucketConfigurationXmlFactory();
        AmazonS3Client.requestPaymentConfigurationXmlFactory = new RequestPaymentConfigurationXmlFactory();
        AmazonS3Client.bucketRegionCache = Collections.synchronizedMap(new LinkedHashMap(300, 1.1f, true) {
            private static final long serialVersionUID;

            @Override
            protected boolean removeEldestEntry(Map.Entry map$Entry0) {
            }
        });
    }

    public AmazonS3Client() {
    }

    public AmazonS3Client(ClientConfiguration clientConfiguration0) {
    }

    public AmazonS3Client(ClientConfiguration clientConfiguration0, Region region0) {
    }

    @Deprecated
    public AmazonS3Client(AWSCredentials aWSCredentials0) {
        this(aWSCredentials0, new ClientConfiguration());
    }

    public AmazonS3Client(AWSCredentials aWSCredentials0, ClientConfiguration clientConfiguration0) {
    }

    public AmazonS3Client(AWSCredentials aWSCredentials0, Region region0) {
    }

    public AmazonS3Client(AWSCredentials aWSCredentials0, Region region0, ClientConfiguration clientConfiguration0) {
    }

    public AmazonS3Client(AWSCredentials aWSCredentials0, Region region0, ClientConfiguration clientConfiguration0, HttpClient httpClient0) {
    }

    public AmazonS3Client(AWSCredentialsProvider aWSCredentialsProvider0) {
    }

    public AmazonS3Client(AWSCredentialsProvider aWSCredentialsProvider0, ClientConfiguration clientConfiguration0) {
    }

    public AmazonS3Client(AWSCredentialsProvider aWSCredentialsProvider0, ClientConfiguration clientConfiguration0, HttpClient httpClient0) {
    }

    public AmazonS3Client(AWSCredentialsProvider aWSCredentialsProvider0, ClientConfiguration clientConfiguration0, RequestMetricCollector requestMetricCollector0) {
    }

    public AmazonS3Client(AWSCredentialsProvider aWSCredentialsProvider0, Region region0) {
    }

    public AmazonS3Client(AWSCredentialsProvider aWSCredentialsProvider0, Region region0, ClientConfiguration clientConfiguration0) {
    }

    public AmazonS3Client(AWSCredentialsProvider aWSCredentialsProvider0, Region region0, ClientConfiguration clientConfiguration0, HttpClient httpClient0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void abortMultipartUpload(AbortMultipartUploadRequest abortMultipartUploadRequest0) throws AmazonClientException, AmazonServiceException {
    }

    private static void addAclHeaders(Request request0, AccessControlList accessControlList0) {
    }

    private static void addDateHeader(Request request0, String s, Date date0) {
    }

    private static void addHeaderIfNotNull(Request request0, String s, String s1) {
    }

    private static void addParameterIfNotNull(Request request0, String s, Integer integer0) {
    }

    private static void addParameterIfNotNull(Request request0, String s, String s1) {
    }

    private void addPartNumberIfNotNull(Request request0, Integer integer0) {
        if(integer0 != null) {
            request0.addParameter("partNumber", integer0.toString());
        }
    }

    private static void addResponseHeaderParameters(Request request0, ResponseHeaderOverrides responseHeaderOverrides0) {
        if(responseHeaderOverrides0 != null) {
            if(responseHeaderOverrides0.getCacheControl() != null) {
                request0.addParameter("response-cache-control", responseHeaderOverrides0.getCacheControl());
            }
            if(responseHeaderOverrides0.getContentDisposition() != null) {
                request0.addParameter("response-content-disposition", responseHeaderOverrides0.getContentDisposition());
            }
            if(responseHeaderOverrides0.getContentEncoding() != null) {
                request0.addParameter("response-content-encoding", responseHeaderOverrides0.getContentEncoding());
            }
            if(responseHeaderOverrides0.getContentLanguage() != null) {
                request0.addParameter("response-content-language", responseHeaderOverrides0.getContentLanguage());
            }
            if(responseHeaderOverrides0.getContentType() != null) {
                request0.addParameter("response-content-type", responseHeaderOverrides0.getContentType());
            }
            if(responseHeaderOverrides0.getExpires() != null) {
                request0.addParameter("response-expires", responseHeaderOverrides0.getExpires());
            }
        }
    }

    private static void addStringListHeader(Request request0, String s, List list0) {
    }

    private void beforeRequest(Request request0) {
    }

    private long calculateContentLength(InputStream inputStream0) {
        inputStream0.mark(-1);
        long v = 0L;
        try {
            while(true) {
                int v1 = inputStream0.read(new byte[0x2000]);
                if(v1 == -1) {
                    break;
                }
                v += (long)v1;
            }
            inputStream0.reset();
            return v;
        }
        catch(IOException iOException0) {
            throw new AmazonClientException("Could not calculate content length.", iOException0);
        }
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void changeObjectStorageClass(String s, String s1, StorageClass storageClass0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public CompleteMultipartUploadResult completeMultipartUpload(CompleteMultipartUploadRequest completeMultipartUploadRequest0) throws AmazonClientException, AmazonServiceException {
    }

    private URI convertToVirtualHostEndpoint(URI uRI0, String s) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public CopyObjectResult copyObject(CopyObjectRequest copyObjectRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public CopyObjectResult copyObject(String s, String s1, String s2, String s3) throws AmazonClientException, AmazonServiceException {
        return this.copyObject(new CopyObjectRequest(s, s1, s2, s3));
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public CopyPartResult copyPart(CopyPartRequest copyPartRequest0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public Bucket createBucket(CreateBucketRequest createBucketRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public Bucket createBucket(String s) throws AmazonClientException, AmazonServiceException {
        return this.createBucket(new CreateBucketRequest(s));
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public Bucket createBucket(String s, com.amazonaws.services.s3.model.Region region0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public Bucket createBucket(String s, String s1) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.AmazonWebServiceClient
    public final ExecutionContext createExecutionContext(AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    protected Request createRequest(String s, String s1, AmazonWebServiceRequest amazonWebServiceRequest0, HttpMethodName httpMethodName0) {
    }

    protected Request createRequest(String s, String s1, AmazonWebServiceRequest amazonWebServiceRequest0, HttpMethodName httpMethodName0, URI uRI0) {
    }

    private S3Signer createSigV2Signer(Request request0, String s, String s1) {
    }

    protected Signer createSigner(Request request0, String s, String s1) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteBucket(DeleteBucketRequest deleteBucketRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteBucket(String s) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public DeleteBucketAnalyticsConfigurationResult deleteBucketAnalyticsConfiguration(DeleteBucketAnalyticsConfigurationRequest deleteBucketAnalyticsConfigurationRequest0) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(deleteBucketAnalyticsConfigurationRequest0, "The request cannot be null");
        String s = ValidationUtils.assertStringNotEmpty(deleteBucketAnalyticsConfigurationRequest0.getBucketName(), "BucketName");
        String s1 = ValidationUtils.assertStringNotEmpty(deleteBucketAnalyticsConfigurationRequest0.getId(), "Analytics Id");
        Request request0 = this.createRequest(s, null, deleteBucketAnalyticsConfigurationRequest0, HttpMethodName.DELETE);
        request0.addParameter("analytics", null);
        request0.addParameter("id", s1);
        return (DeleteBucketAnalyticsConfigurationResult)this.invoke(request0, new DeleteBucketAnalyticsConfigurationUnmarshaller(), s, null);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public DeleteBucketAnalyticsConfigurationResult deleteBucketAnalyticsConfiguration(String s, String s1) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteBucketCrossOriginConfiguration(DeleteBucketCrossOriginConfigurationRequest deleteBucketCrossOriginConfigurationRequest0) {
        ValidationUtils.assertParameterNotNull(deleteBucketCrossOriginConfigurationRequest0, "The delete bucket cross origin configuration request object must be specified.");
        String s = deleteBucketCrossOriginConfigurationRequest0.getBucketName();
        ValidationUtils.assertParameterNotNull(s, "The bucket name parameter must be specified when deleting bucket cross origin configuration.");
        Request request0 = this.createRequest(s, null, deleteBucketCrossOriginConfigurationRequest0, HttpMethodName.DELETE);
        request0.addParameter("cors", null);
        this.invoke(request0, this.voidResponseHandler, s, null);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteBucketCrossOriginConfiguration(String s) {
        this.deleteBucketCrossOriginConfiguration(new DeleteBucketCrossOriginConfigurationRequest(s));
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public DeleteBucketInventoryConfigurationResult deleteBucketInventoryConfiguration(DeleteBucketInventoryConfigurationRequest deleteBucketInventoryConfigurationRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public DeleteBucketInventoryConfigurationResult deleteBucketInventoryConfiguration(String s, String s1) throws AmazonServiceException, AmazonClientException {
        return this.deleteBucketInventoryConfiguration(new DeleteBucketInventoryConfigurationRequest(s, s1));
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteBucketLifecycleConfiguration(DeleteBucketLifecycleConfigurationRequest deleteBucketLifecycleConfigurationRequest0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteBucketLifecycleConfiguration(String s) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public DeleteBucketMetricsConfigurationResult deleteBucketMetricsConfiguration(DeleteBucketMetricsConfigurationRequest deleteBucketMetricsConfigurationRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public DeleteBucketMetricsConfigurationResult deleteBucketMetricsConfiguration(String s, String s1) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteBucketPolicy(DeleteBucketPolicyRequest deleteBucketPolicyRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteBucketPolicy(String s) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteBucketReplicationConfiguration(DeleteBucketReplicationConfigurationRequest deleteBucketReplicationConfigurationRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteBucketReplicationConfiguration(String s) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteBucketTaggingConfiguration(DeleteBucketTaggingConfigurationRequest deleteBucketTaggingConfigurationRequest0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteBucketTaggingConfiguration(String s) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteBucketWebsiteConfiguration(DeleteBucketWebsiteConfigurationRequest deleteBucketWebsiteConfigurationRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteBucketWebsiteConfiguration(String s) throws AmazonClientException, AmazonServiceException {
        this.deleteBucketWebsiteConfiguration(new DeleteBucketWebsiteConfigurationRequest(s));
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteObject(DeleteObjectRequest deleteObjectRequest0) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(deleteObjectRequest0, "The delete object request must be specified when deleting an object");
        ValidationUtils.assertParameterNotNull(deleteObjectRequest0.getBucketName(), "The bucket name must be specified when deleting an object");
        ValidationUtils.assertParameterNotNull(deleteObjectRequest0.getKey(), "The key must be specified when deleting an object");
        Request request0 = this.createRequest(deleteObjectRequest0.getBucketName(), deleteObjectRequest0.getKey(), deleteObjectRequest0, HttpMethodName.DELETE);
        String s = deleteObjectRequest0.getBucketName();
        String s1 = deleteObjectRequest0.getKey();
        this.invoke(request0, this.voidResponseHandler, s, s1);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteObject(String s, String s1) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public DeleteObjectTaggingResult deleteObjectTagging(DeleteObjectTaggingRequest deleteObjectTaggingRequest0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public DeleteObjectsResult deleteObjects(DeleteObjectsRequest deleteObjectsRequest0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteVersion(DeleteVersionRequest deleteVersionRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void deleteVersion(String s, String s1, String s2) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void disableRequesterPays(String s) {
        this.setBucketRequestPayment(new SetRequestPaymentConfigurationRequest(s, new RequestPaymentConfiguration(Payer.BucketOwner)));
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public boolean doesBucketExist(String s) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public boolean doesObjectExist(String s, String s1) throws AmazonServiceException, AmazonClientException {
        try {
            this.getObjectMetadata(s, s1);
            return true;
        }
        catch(AmazonS3Exception amazonS3Exception0) {
            if(amazonS3Exception0.getStatusCode() == 404) {
                return false;
            }
            throw amazonS3Exception0;
        }
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void enableRequesterPays(String s) {
        this.setBucketRequestPayment(new SetRequestPaymentConfigurationRequest(s, new RequestPaymentConfiguration(Payer.Requester)));
    }

    private String fetchRegionFromCache(String s) {
    }

    private void fireProgressEvent(ProgressListenerCallbackExecutor progressListenerCallbackExecutor0, int v) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public URL generatePresignedUrl(GeneratePresignedUrlRequest generatePresignedUrlRequest0) throws AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public URL generatePresignedUrl(String s, String s1, Date date0) throws AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public URL generatePresignedUrl(String s, String s1, Date date0, HttpMethod httpMethod0) throws AmazonClientException {
    }

    private AccessControlList getAcl(String s, String s1, String s2, boolean z, AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketAccelerateConfiguration getBucketAccelerateConfiguration(GetBucketAccelerateConfigurationRequest getBucketAccelerateConfigurationRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketAccelerateConfiguration getBucketAccelerateConfiguration(String s) throws AmazonServiceException, AmazonClientException {
        return this.getBucketAccelerateConfiguration(new GetBucketAccelerateConfigurationRequest(s));
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public AccessControlList getBucketAcl(GetBucketAclRequest getBucketAclRequest0) throws AmazonClientException, AmazonServiceException {
        String s = getBucketAclRequest0.getBucketName();
        ValidationUtils.assertParameterNotNull(s, "The bucket name parameter must be specified when requesting a bucket\'s ACL");
        return this.getAcl(s, null, null, false, getBucketAclRequest0);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public AccessControlList getBucketAcl(String s) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public GetBucketAnalyticsConfigurationResult getBucketAnalyticsConfiguration(GetBucketAnalyticsConfigurationRequest getBucketAnalyticsConfigurationRequest0) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(getBucketAnalyticsConfigurationRequest0, "The request cannot be null");
        String s = ValidationUtils.assertStringNotEmpty(getBucketAnalyticsConfigurationRequest0.getBucketName(), "BucketName");
        String s1 = ValidationUtils.assertStringNotEmpty(getBucketAnalyticsConfigurationRequest0.getId(), "Analytics Id");
        Request request0 = this.createRequest(s, null, getBucketAnalyticsConfigurationRequest0, HttpMethodName.GET);
        request0.addParameter("analytics", null);
        request0.addParameter("id", s1);
        return (GetBucketAnalyticsConfigurationResult)this.invoke(request0, new GetBucketAnalyticsConfigurationUnmarshaller(), s, null);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public GetBucketAnalyticsConfigurationResult getBucketAnalyticsConfiguration(String s, String s1) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketCrossOriginConfiguration getBucketCrossOriginConfiguration(GetBucketCrossOriginConfigurationRequest getBucketCrossOriginConfigurationRequest0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketCrossOriginConfiguration getBucketCrossOriginConfiguration(String s) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public GetBucketInventoryConfigurationResult getBucketInventoryConfiguration(GetBucketInventoryConfigurationRequest getBucketInventoryConfigurationRequest0) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(getBucketInventoryConfigurationRequest0, "The request cannot be null");
        String s = ValidationUtils.assertStringNotEmpty(getBucketInventoryConfigurationRequest0.getBucketName(), "BucketName");
        String s1 = ValidationUtils.assertStringNotEmpty(getBucketInventoryConfigurationRequest0.getId(), "Inventory id");
        Request request0 = this.createRequest(s, null, getBucketInventoryConfigurationRequest0, HttpMethodName.GET);
        request0.addParameter("inventory", null);
        request0.addParameter("id", s1);
        return (GetBucketInventoryConfigurationResult)this.invoke(request0, new GetBucketInventoryConfigurationUnmarshaller(), s, null);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public GetBucketInventoryConfigurationResult getBucketInventoryConfiguration(String s, String s1) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketLifecycleConfiguration getBucketLifecycleConfiguration(GetBucketLifecycleConfigurationRequest getBucketLifecycleConfigurationRequest0) {
        ValidationUtils.assertParameterNotNull(getBucketLifecycleConfigurationRequest0, "The request object pamameter getBucketLifecycleConfigurationRequest must be specified.");
        String s = getBucketLifecycleConfigurationRequest0.getBucketName();
        ValidationUtils.assertParameterNotNull(s, "The bucket name must be specifed when retrieving the bucket lifecycle configuration.");
        Request request0 = this.createRequest(s, null, getBucketLifecycleConfigurationRequest0, HttpMethodName.GET);
        request0.addParameter("lifecycle", null);
        try {
            return (BucketLifecycleConfiguration)this.invoke(request0, new BucketLifecycleConfigurationUnmarshaller(), s, null);
        }
        catch(AmazonServiceException amazonServiceException0) {
            if(amazonServiceException0.getStatusCode() == 404) {
                return null;
            }
            throw amazonServiceException0;
        }
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketLifecycleConfiguration getBucketLifecycleConfiguration(String s) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public String getBucketLocation(GetBucketLocationRequest getBucketLocationRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public String getBucketLocation(String s) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketLoggingConfiguration getBucketLoggingConfiguration(GetBucketLoggingConfigurationRequest getBucketLoggingConfigurationRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketLoggingConfiguration getBucketLoggingConfiguration(String s) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public GetBucketMetricsConfigurationResult getBucketMetricsConfiguration(GetBucketMetricsConfigurationRequest getBucketMetricsConfigurationRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public GetBucketMetricsConfigurationResult getBucketMetricsConfiguration(String s, String s1) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketNotificationConfiguration getBucketNotificationConfiguration(GetBucketNotificationConfigurationRequest getBucketNotificationConfigurationRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketNotificationConfiguration getBucketNotificationConfiguration(String s) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketPolicy getBucketPolicy(GetBucketPolicyRequest getBucketPolicyRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketPolicy getBucketPolicy(String s) throws AmazonClientException, AmazonServiceException {
        return this.getBucketPolicy(new GetBucketPolicyRequest(s));
    }

    static Map getBucketRegionCache() {
    }

    private String getBucketRegionViaHeadRequest(String s) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketReplicationConfiguration getBucketReplicationConfiguration(GetBucketReplicationConfigurationRequest getBucketReplicationConfigurationRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketReplicationConfiguration getBucketReplicationConfiguration(String s) throws AmazonServiceException, AmazonClientException {
    }

    private RequestPaymentConfiguration getBucketRequestPayment(GetRequestPaymentConfigurationRequest getRequestPaymentConfigurationRequest0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketTaggingConfiguration getBucketTaggingConfiguration(GetBucketTaggingConfigurationRequest getBucketTaggingConfigurationRequest0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketTaggingConfiguration getBucketTaggingConfiguration(String s) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketVersioningConfiguration getBucketVersioningConfiguration(GetBucketVersioningConfigurationRequest getBucketVersioningConfigurationRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketVersioningConfiguration getBucketVersioningConfiguration(String s) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketWebsiteConfiguration getBucketWebsiteConfiguration(GetBucketWebsiteConfigurationRequest getBucketWebsiteConfigurationRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public BucketWebsiteConfiguration getBucketWebsiteConfiguration(String s) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public S3ResponseMetadata getCachedResponseMetadata(AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    private String getHostStyleResourcePath(String s) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public ObjectMetadata getObject(GetObjectRequest getObjectRequest0, File file0) throws AmazonClientException, AmazonServiceException {

        class com.amazonaws.services.s3.AmazonS3Client.2 implements RetryableS3DownloadTask {
            final GetObjectRequest val$getObjectRequest;

            com.amazonaws.services.s3.AmazonS3Client.2(AmazonS3Client amazonS3Client0, GetObjectRequest getObjectRequest0) {
            }

            @Override  // com.amazonaws.services.s3.internal.ServiceUtils$RetryableS3DownloadTask
            public S3Object getS3ObjectStream() {
                return AmazonS3Client.this.getObject(this.val$getObjectRequest);
            }

            @Override  // com.amazonaws.services.s3.internal.ServiceUtils$RetryableS3DownloadTask
            public boolean needIntegrityCheck() {
            }
        }

    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public S3Object getObject(GetObjectRequest getObjectRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public S3Object getObject(String s, String s1) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public AccessControlList getObjectAcl(GetObjectAclRequest getObjectAclRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public AccessControlList getObjectAcl(String s, String s1) throws AmazonClientException, AmazonServiceException {
        return this.getObjectAcl(new GetObjectAclRequest(s, s1));
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public AccessControlList getObjectAcl(String s, String s1, String s2) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public String getObjectAsString(String s, String s1) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public ObjectMetadata getObjectMetadata(GetObjectMetadataRequest getObjectMetadataRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public ObjectMetadata getObjectMetadata(String s, String s1) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public GetObjectTaggingResult getObjectTagging(GetObjectTaggingRequest getObjectTaggingRequest0) {
    }

    private String getPathStyleResourcePath(String s, String s1) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public com.amazonaws.services.s3.model.Region getRegion() {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public String getRegionName() {
    }

    public String getResourceUrl(String s, String s1) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public Owner getS3AccountOwner() throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public Owner getS3AccountOwner(GetS3AccountOwnerRequest getS3AccountOwnerRequest0) throws AmazonClientException, AmazonServiceException {
    }

    private String getSignerRegion() {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public URL getUrl(String s, String s1) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public HeadBucketResult headBucket(HeadBucketRequest headBucketRequest0) throws AmazonClientException, AmazonServiceException {
        String s = headBucketRequest0.getBucketName();
        ValidationUtils.assertParameterNotNull(s, "The bucketName parameter must be specified.");
        return (HeadBucketResult)this.invoke(this.createRequest(s, null, headBucketRequest0, HttpMethodName.HEAD), new HeadBucketResultHandler(), s, null);
    }

    private void init() {
    }

    private void init(Region region0, ClientConfiguration clientConfiguration0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public InitiateMultipartUploadResult initiateMultipartUpload(InitiateMultipartUploadRequest initiateMultipartUploadRequest0) throws AmazonClientException, AmazonServiceException {
    }

    private Object invoke(Request request0, HttpResponseHandler httpResponseHandler0, String s, String s1) {
        Response response0;
        AmazonWebServiceRequest amazonWebServiceRequest0 = request0.getOriginalRequest();
        ExecutionContext executionContext0 = this.createExecutionContext(amazonWebServiceRequest0);
        AWSRequestMetrics aWSRequestMetrics0 = executionContext0.getAwsRequestMetrics();
        request0.setAWSRequestMetrics(aWSRequestMetrics0);
        aWSRequestMetrics0.startEvent(Field.ClientExecuteTime);
        try {
            request0.setTimeOffset(this.timeOffset);
            if(!request0.getHeaders().containsKey("Content-Type")) {
                request0.addHeader("Content-Type", "application/octet-stream");
            }
            if(s != null && !(request0.getOriginalRequest() instanceof CreateBucketRequest) && (this.noExplicitRegionProvided(request0))) {
                this.fetchRegionFromCache(s);
            }
            AWSCredentials aWSCredentials0 = this.awsCredentialsProvider.getCredentials();
            if(amazonWebServiceRequest0.getRequestCredentials() != null) {
                aWSCredentials0 = amazonWebServiceRequest0.getRequestCredentials();
            }
            executionContext0.setSigner(this.createSigner(request0, s, s1));
            executionContext0.setCredentials(aWSCredentials0);
            response0 = this.client.execute(request0, httpResponseHandler0, this.errorResponseHandler, executionContext0);
        }
        catch(AmazonS3Exception amazonS3Exception0) {
            try {
                if(amazonS3Exception0.getStatusCode() == 301 && amazonS3Exception0.getAdditionalDetails() != null) {
                    String s2 = (String)amazonS3Exception0.getAdditionalDetails().get("x-amz-bucket-region");
                    AmazonS3Client.bucketRegionCache.put(s, s2);
                    amazonS3Exception0.setErrorMessage("The bucket is in this region: " + s2 + ". Please use this region to retry the request");
                }
                throw amazonS3Exception0;
            }
            catch(Throwable throwable0) {
                this.endClientExecution(aWSRequestMetrics0, request0, null);
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            this.endClientExecution(aWSRequestMetrics0, request0, null);
            throw throwable0;
        }
        this.endClientExecution(aWSRequestMetrics0, request0, response0);
        return response0.getAwsResponse();
    }

    private Object invoke(Request request0, Unmarshaller unmarshaller0, String s, String s1) {
        return this.invoke(request0, new S3XmlResponseHandler(unmarshaller0), s, s1);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public boolean isRequesterPaysEnabled(String s) {
    }

    private boolean isSignerOverridden() {
        return this.clientConfiguration != null && this.clientConfiguration.getSignerOverride() != null;
    }

    private boolean isStandardEndpoint(URI uRI0) {
    }

    static boolean isValidIpV4Address(String s) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public ListBucketAnalyticsConfigurationsResult listBucketAnalyticsConfigurations(ListBucketAnalyticsConfigurationsRequest listBucketAnalyticsConfigurationsRequest0) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(listBucketAnalyticsConfigurationsRequest0, "The request cannot be null");
        String s = ValidationUtils.assertStringNotEmpty(listBucketAnalyticsConfigurationsRequest0.getBucketName(), "BucketName");
        Request request0 = this.createRequest(s, null, listBucketAnalyticsConfigurationsRequest0, HttpMethodName.GET);
        request0.addParameter("analytics", null);
        AmazonS3Client.addParameterIfNotNull(request0, "continuation-token", listBucketAnalyticsConfigurationsRequest0.getContinuationToken());
        return (ListBucketAnalyticsConfigurationsResult)this.invoke(request0, new ListBucketAnalyticsConfigurationUnmarshaller(), s, null);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public ListBucketInventoryConfigurationsResult listBucketInventoryConfigurations(ListBucketInventoryConfigurationsRequest listBucketInventoryConfigurationsRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public ListBucketMetricsConfigurationsResult listBucketMetricsConfigurations(ListBucketMetricsConfigurationsRequest listBucketMetricsConfigurationsRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public List listBuckets() throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public List listBuckets(ListBucketsRequest listBucketsRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public MultipartUploadListing listMultipartUploads(ListMultipartUploadsRequest listMultipartUploadsRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public ObjectListing listNextBatchOfObjects(ListNextBatchOfObjectsRequest listNextBatchOfObjectsRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public ObjectListing listNextBatchOfObjects(ObjectListing objectListing0) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(objectListing0, "The previous object listing parameter must be specified when listing the next batch of objects in a bucket");
        return this.listNextBatchOfObjects(new ListNextBatchOfObjectsRequest(objectListing0));
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public VersionListing listNextBatchOfVersions(ListNextBatchOfVersionsRequest listNextBatchOfVersionsRequest0) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(listNextBatchOfVersionsRequest0, "The request object parameter must be specified when listing the next batch of versions in a bucket");
        VersionListing versionListing0 = listNextBatchOfVersionsRequest0.getPreviousVersionListing();
        if(!versionListing0.isTruncated()) {
            VersionListing versionListing1 = new VersionListing();
            versionListing1.setBucketName(versionListing0.getBucketName());
            versionListing1.setDelimiter(versionListing0.getDelimiter());
            versionListing1.setKeyMarker(versionListing0.getNextKeyMarker());
            versionListing1.setVersionIdMarker(versionListing0.getNextVersionIdMarker());
            versionListing1.setMaxKeys(versionListing0.getMaxKeys());
            versionListing1.setPrefix(versionListing0.getPrefix());
            versionListing1.setEncodingType(versionListing0.getEncodingType());
            versionListing1.setTruncated(false);
            return versionListing1;
        }
        return this.listVersions(listNextBatchOfVersionsRequest0.toListVersionsRequest());
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public VersionListing listNextBatchOfVersions(VersionListing versionListing0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public ObjectListing listObjects(ListObjectsRequest listObjectsRequest0) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(listObjectsRequest0.getBucketName(), "The bucket name parameter must be specified when listing objects in a bucket");
        boolean z = "url".equals(listObjectsRequest0.getEncodingType());
        Request request0 = this.createRequest(listObjectsRequest0.getBucketName(), null, listObjectsRequest0, HttpMethodName.GET);
        AmazonS3Client.addParameterIfNotNull(request0, "prefix", listObjectsRequest0.getPrefix());
        AmazonS3Client.addParameterIfNotNull(request0, "delimiter", listObjectsRequest0.getDelimiter());
        AmazonS3Client.addParameterIfNotNull(request0, "marker", listObjectsRequest0.getMarker());
        AmazonS3Client.addParameterIfNotNull(request0, "encoding-type", listObjectsRequest0.getEncodingType());
        AmazonS3Client.populateRequesterPaysHeader(request0, listObjectsRequest0.isRequesterPays());
        if(listObjectsRequest0.getMaxKeys() != null && ((int)listObjectsRequest0.getMaxKeys()) >= 0) {
            request0.addParameter("max-keys", listObjectsRequest0.getMaxKeys().toString());
        }
        return (ObjectListing)this.invoke(request0, new ListObjectsUnmarshaller(z), listObjectsRequest0.getBucketName(), null);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public ObjectListing listObjects(String s) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public ObjectListing listObjects(String s, String s1) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public ListObjectsV2Result listObjectsV2(ListObjectsV2Request listObjectsV2Request0) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(listObjectsV2Request0.getBucketName(), "The bucket name parameter must be specified when listing objects in a bucket");
        Request request0 = this.createRequest(listObjectsV2Request0.getBucketName(), null, listObjectsV2Request0, HttpMethodName.GET);
        request0.addParameter("list-type", "2");
        AmazonS3Client.addParameterIfNotNull(request0, "start-after", listObjectsV2Request0.getStartAfter());
        AmazonS3Client.addParameterIfNotNull(request0, "continuation-token", listObjectsV2Request0.getContinuationToken());
        AmazonS3Client.addParameterIfNotNull(request0, "delimiter", listObjectsV2Request0.getDelimiter());
        AmazonS3Client.addParameterIfNotNull(request0, "max-keys", listObjectsV2Request0.getMaxKeys());
        AmazonS3Client.addParameterIfNotNull(request0, "prefix", listObjectsV2Request0.getPrefix());
        AmazonS3Client.addParameterIfNotNull(request0, "encoding-type", listObjectsV2Request0.getEncodingType());
        request0.addParameter("fetch-owner", Boolean.toString(listObjectsV2Request0.isFetchOwner()));
        AmazonS3Client.populateRequesterPaysHeader(request0, listObjectsV2Request0.isRequesterPays());
        return (ListObjectsV2Result)this.invoke(request0, new ListObjectsV2Unmarshaller("url".equals(listObjectsV2Request0.getEncodingType())), listObjectsV2Request0.getBucketName(), null);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public ListObjectsV2Result listObjectsV2(String s) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public ListObjectsV2Result listObjectsV2(String s, String s1) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public PartListing listParts(ListPartsRequest listPartsRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public VersionListing listVersions(ListVersionsRequest listVersionsRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public VersionListing listVersions(String s, String s1) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public VersionListing listVersions(String s, String s1, String s2, String s3, String s4, Integer integer0) throws AmazonClientException, AmazonServiceException {
    }

    private boolean noExplicitRegionProvided(Request request0) {
    }

    protected static void populateRequestMetadata(Request request0, ObjectMetadata objectMetadata0) {
    }

    private void populateRequestWithCopyObjectParameters(Request request0, CopyObjectRequest copyObjectRequest0) {
    }

    private void populateRequestWithCopyPartParameters(Request request0, CopyPartRequest copyPartRequest0) {
        request0.addHeader("x-amz-copy-source", (copyPartRequest0.getSourceVersionId() == null ? "/" + copyPartRequest0.getSourceBucketName() + "/" + copyPartRequest0.getSourceKey() : "/" + copyPartRequest0.getSourceBucketName() + "/" + copyPartRequest0.getSourceKey() + "?versionId=" + copyPartRequest0.getSourceVersionId()));
        AmazonS3Client.addDateHeader(request0, "x-amz-copy-source-if-modified-since", copyPartRequest0.getModifiedSinceConstraint());
        AmazonS3Client.addDateHeader(request0, "x-amz-copy-source-if-unmodified-since", copyPartRequest0.getUnmodifiedSinceConstraint());
        AmazonS3Client.addStringListHeader(request0, "x-amz-copy-source-if-match", copyPartRequest0.getMatchingETagConstraints());
        AmazonS3Client.addStringListHeader(request0, "x-amz-copy-source-if-none-match", copyPartRequest0.getNonmatchingETagConstraints());
        if(copyPartRequest0.getFirstByte() != null && copyPartRequest0.getLastByte() != null) {
            request0.addHeader("x-amz-copy-source-range", "bytes=" + copyPartRequest0.getFirstByte() + "-" + copyPartRequest0.getLastByte());
        }
        AmazonS3Client.populateSourceSSE_C(request0, copyPartRequest0.getSourceSSECustomerKey());
        AmazonS3Client.populateSSE_C(request0, copyPartRequest0.getDestinationSSECustomerKey());
    }

    private void populateRequestWithMfaDetails(Request request0, MultiFactorAuthentication multiFactorAuthentication0) {
    }

    protected static void populateRequesterPaysHeader(Request request0, boolean z) {
    }

    private static void populateSSE_C(Request request0, SSECustomerKey sSECustomerKey0) {
    }

    private static void populateSSE_KMS(Request request0, SSEAwsKeyManagementParams sSEAwsKeyManagementParams0) {
        if(sSEAwsKeyManagementParams0 != null) {
            AmazonS3Client.addHeaderIfNotNull(request0, "x-amz-server-side-encryption", "aws:kms");
            AmazonS3Client.addHeaderIfNotNull(request0, "x-amz-server-side-encryption-aws-kms-key-id", sSEAwsKeyManagementParams0.getAwsKmsKeyId());
        }
    }

    private static void populateSourceSSE_C(Request request0, SSECustomerKey sSECustomerKey0) {
        if(sSECustomerKey0 == null) {
            return;
        }
        AmazonS3Client.addHeaderIfNotNull(request0, "x-amz-copy-source-server-side-encryption-customer-algorithm", sSECustomerKey0.getAlgorithm());
        AmazonS3Client.addHeaderIfNotNull(request0, "x-amz-copy-source-server-side-encryption-customer-key", sSECustomerKey0.getKey());
        AmazonS3Client.addHeaderIfNotNull(request0, "x-amz-copy-source-server-side-encryption-customer-key-MD5", sSECustomerKey0.getMd5());
        if(sSECustomerKey0.getKey() != null && sSECustomerKey0.getMd5() == null) {
            request0.addHeader("x-amz-copy-source-server-side-encryption-customer-key-MD5", Md5Utils.md5AsBase64(Base64.decode(sSECustomerKey0.getKey())));
        }
    }

    protected void presignRequest(Request request0, HttpMethod httpMethod0, String s, String s1, Date date0, String s2) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public PutObjectResult putObject(PutObjectRequest putObjectRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public PutObjectResult putObject(String s, String s1, File file0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public PutObjectResult putObject(String s, String s1, InputStream inputStream0, ObjectMetadata objectMetadata0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public PutObjectResult putObject(String s, String s1, String s2) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(s, "Bucket name must be provided");
        ValidationUtils.assertParameterNotNull(s1, "Object key must be provided");
        ValidationUtils.assertParameterNotNull(s2, "String content must be provided");
        byte[] arr_b = s2.getBytes(StringUtils.UTF8);
        ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b);
        ObjectMetadata objectMetadata0 = new ObjectMetadata();
        objectMetadata0.setContentType("text/plain");
        objectMetadata0.setContentLength(((long)arr_b.length));
        return this.putObject(new PutObjectRequest(s, s1, byteArrayInputStream0, objectMetadata0));
    }

    public void resolveRequestEndpoint(Request request0, String s, String s1) {
        this.resolveRequestEndpoint(request0, s, s1, null);
    }

    public void resolveRequestEndpoint(Request request0, String s, String s1, URI uRI0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void restoreObject(RestoreObjectRequest restoreObjectRequest0) throws AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void restoreObject(String s, String s1, int v) throws AmazonServiceException {
        this.restoreObject(new RestoreObjectRequest(s, s1, v));
    }

    private void setAWSS3V4SignerWithServiceNameAndRegion(AWSS3V4Signer aWSS3V4Signer0, String s) {
    }

    private void setAcl(String s, String s1, String s2, AccessControlList accessControlList0, boolean z, AmazonWebServiceRequest amazonWebServiceRequest0) {
        if(amazonWebServiceRequest0 == null) {
            amazonWebServiceRequest0 = new GenericBucketRequest(s);
        }
        Request request0 = this.createRequest(s, s1, amazonWebServiceRequest0, HttpMethodName.PUT);
        request0.addParameter("acl", null);
        if(s2 != null) {
            request0.addParameter("versionId", s2);
        }
        AmazonS3Client.populateRequesterPaysHeader(request0, z);
        byte[] arr_b = new AclXmlFactory().convertToXmlByteArray(accessControlList0);
        request0.addHeader("Content-Type", "application/xml");
        request0.addHeader("Content-Length", String.valueOf(arr_b.length));
        request0.setContent(new ByteArrayInputStream(arr_b));
        this.invoke(request0, this.voidResponseHandler, s, s1);
    }

    private void setAcl(String s, String s1, String s2, CannedAccessControlList cannedAccessControlList0, boolean z, AmazonWebServiceRequest amazonWebServiceRequest0) {
        if(amazonWebServiceRequest0 == null) {
            amazonWebServiceRequest0 = new GenericBucketRequest(s);
        }
        Request request0 = this.createRequest(s, s1, amazonWebServiceRequest0, HttpMethodName.PUT);
        request0.addParameter("acl", null);
        request0.addHeader("x-amz-acl", cannedAccessControlList0.toString());
        if(s2 != null) {
            request0.addParameter("versionId", s2);
        }
        AmazonS3Client.populateRequesterPaysHeader(request0, z);
        this.invoke(request0, this.voidResponseHandler, s, s1);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketAccelerateConfiguration(SetBucketAccelerateConfigurationRequest setBucketAccelerateConfigurationRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketAccelerateConfiguration(String s, BucketAccelerateConfiguration bucketAccelerateConfiguration0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketAcl(SetBucketAclRequest setBucketAclRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketAcl(String s, AccessControlList accessControlList0) throws AmazonClientException, AmazonServiceException {
    }

    public void setBucketAcl(String s, AccessControlList accessControlList0, RequestMetricCollector requestMetricCollector0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketAcl(String s, CannedAccessControlList cannedAccessControlList0) throws AmazonClientException, AmazonServiceException {
    }

    public void setBucketAcl(String s, CannedAccessControlList cannedAccessControlList0, RequestMetricCollector requestMetricCollector0) throws AmazonClientException, AmazonServiceException {
    }

    private void setBucketAcl0(String s, AccessControlList accessControlList0, RequestMetricCollector requestMetricCollector0) {
        ValidationUtils.assertParameterNotNull(s, "The bucket name parameter must be specified when setting a bucket\'s ACL");
        ValidationUtils.assertParameterNotNull(accessControlList0, "The ACL parameter must be specified when setting a bucket\'s ACL");
        this.setAcl(s, null, null, accessControlList0, false, new GenericBucketRequest(s).withRequestMetricCollector(requestMetricCollector0));
    }

    private void setBucketAcl0(String s, CannedAccessControlList cannedAccessControlList0, RequestMetricCollector requestMetricCollector0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public SetBucketAnalyticsConfigurationResult setBucketAnalyticsConfiguration(SetBucketAnalyticsConfigurationRequest setBucketAnalyticsConfigurationRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public SetBucketAnalyticsConfigurationResult setBucketAnalyticsConfiguration(String s, AnalyticsConfiguration analyticsConfiguration0) throws AmazonServiceException, AmazonClientException {
        return this.setBucketAnalyticsConfiguration(new SetBucketAnalyticsConfigurationRequest(s, analyticsConfiguration0));
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketCrossOriginConfiguration(SetBucketCrossOriginConfigurationRequest setBucketCrossOriginConfigurationRequest0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketCrossOriginConfiguration(String s, BucketCrossOriginConfiguration bucketCrossOriginConfiguration0) {
        this.setBucketCrossOriginConfiguration(new SetBucketCrossOriginConfigurationRequest(s, bucketCrossOriginConfiguration0));
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public SetBucketInventoryConfigurationResult setBucketInventoryConfiguration(SetBucketInventoryConfigurationRequest setBucketInventoryConfigurationRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public SetBucketInventoryConfigurationResult setBucketInventoryConfiguration(String s, InventoryConfiguration inventoryConfiguration0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketLifecycleConfiguration(SetBucketLifecycleConfigurationRequest setBucketLifecycleConfigurationRequest0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketLifecycleConfiguration(String s, BucketLifecycleConfiguration bucketLifecycleConfiguration0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketLoggingConfiguration(SetBucketLoggingConfigurationRequest setBucketLoggingConfigurationRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public SetBucketMetricsConfigurationResult setBucketMetricsConfiguration(SetBucketMetricsConfigurationRequest setBucketMetricsConfigurationRequest0) throws AmazonServiceException, AmazonClientException {
        new SetBucketMetricsConfigurationRequest();
        ValidationUtils.assertParameterNotNull(setBucketMetricsConfigurationRequest0, "The request cannot be null");
        String s = ValidationUtils.assertStringNotEmpty(setBucketMetricsConfigurationRequest0.getBucketName(), "BucketName");
        MetricsConfiguration metricsConfiguration0 = (MetricsConfiguration)ValidationUtils.assertNotNull(setBucketMetricsConfigurationRequest0.getMetricsConfiguration(), "Metrics Configuration");
        String s1 = (String)ValidationUtils.assertNotNull(metricsConfiguration0.getId(), "Metrics Id");
        Request request0 = this.createRequest(s, null, setBucketMetricsConfigurationRequest0, HttpMethodName.PUT);
        request0.addParameter("metrics", null);
        request0.addParameter("id", s1);
        byte[] arr_b = AmazonS3Client.bucketConfigurationXmlFactory.convertToXmlByteArray(metricsConfiguration0);
        request0.addHeader("Content-Length", String.valueOf(arr_b.length));
        request0.addHeader("Content-Type", "application/xml");
        request0.setContent(new ByteArrayInputStream(arr_b));
        return (SetBucketMetricsConfigurationResult)this.invoke(request0, new SetBucketMetricsConfigurationUnmarshaller(), s, null);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public SetBucketMetricsConfigurationResult setBucketMetricsConfiguration(String s, MetricsConfiguration metricsConfiguration0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketNotificationConfiguration(SetBucketNotificationConfigurationRequest setBucketNotificationConfigurationRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketNotificationConfiguration(String s, BucketNotificationConfiguration bucketNotificationConfiguration0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketPolicy(SetBucketPolicyRequest setBucketPolicyRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketPolicy(String s, String s1) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(s, "The bucket name must be specified when setting a bucket policy");
        ValidationUtils.assertParameterNotNull(s1, "The policy text must be specified when setting a bucket policy");
        Request request0 = this.createRequest(s, null, new GenericBucketRequest(s), HttpMethodName.PUT);
        request0.addParameter("policy", null);
        byte[] arr_b = ServiceUtils.toByteArray(s1);
        request0.addHeader("Content-Length", String.valueOf(arr_b.length));
        request0.setContent(new ByteArrayInputStream(arr_b));
        this.invoke(request0, this.voidResponseHandler, s, null);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketReplicationConfiguration(SetBucketReplicationConfigurationRequest setBucketReplicationConfigurationRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketReplicationConfiguration(String s, BucketReplicationConfiguration bucketReplicationConfiguration0) throws AmazonServiceException, AmazonClientException {
        this.setBucketReplicationConfiguration(new SetBucketReplicationConfigurationRequest(s, bucketReplicationConfiguration0));
    }

    private void setBucketRequestPayment(SetRequestPaymentConfigurationRequest setRequestPaymentConfigurationRequest0) {
        String s = setRequestPaymentConfigurationRequest0.getBucketName();
        RequestPaymentConfiguration requestPaymentConfiguration0 = setRequestPaymentConfigurationRequest0.getConfiguration();
        ValidationUtils.assertParameterNotNull(s, "The bucket name parameter must be specified while setting the Requester Pays.");
        ValidationUtils.assertParameterNotNull(requestPaymentConfiguration0, "The request payment configuration parameter must be specified when setting the Requester Pays.");
        Request request0 = this.createRequest(s, null, setRequestPaymentConfigurationRequest0, HttpMethodName.PUT);
        request0.addParameter("requestPayment", null);
        request0.addHeader("Content-Type", "application/xml");
        byte[] arr_b = AmazonS3Client.requestPaymentConfigurationXmlFactory.convertToXmlByteArray(requestPaymentConfiguration0);
        request0.addHeader("Content-Length", String.valueOf(arr_b.length));
        request0.setContent(new ByteArrayInputStream(arr_b));
        this.invoke(request0, this.voidResponseHandler, s, null);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketTaggingConfiguration(SetBucketTaggingConfigurationRequest setBucketTaggingConfigurationRequest0) {
        ValidationUtils.assertParameterNotNull(setBucketTaggingConfigurationRequest0, "The set bucket tagging configuration request object must be specified.");
        String s = setBucketTaggingConfigurationRequest0.getBucketName();
        BucketTaggingConfiguration bucketTaggingConfiguration0 = setBucketTaggingConfigurationRequest0.getTaggingConfiguration();
        ValidationUtils.assertParameterNotNull(s, "The bucket name parameter must be specified when setting bucket tagging configuration.");
        ValidationUtils.assertParameterNotNull(bucketTaggingConfiguration0, "The tagging configuration parameter must be specified when setting bucket tagging configuration.");
        Request request0 = this.createRequest(s, null, setBucketTaggingConfigurationRequest0, HttpMethodName.PUT);
        request0.addParameter("tagging", null);
        byte[] arr_b = new BucketConfigurationXmlFactory().convertToXmlByteArray(bucketTaggingConfiguration0);
        request0.addHeader("Content-Length", String.valueOf(arr_b.length));
        request0.addHeader("Content-Type", "application/xml");
        request0.setContent(new ByteArrayInputStream(arr_b));
        try {
            request0.addHeader("Content-MD5", BinaryUtils.toBase64(Md5Utils.computeMD5Hash(arr_b)));
        }
        catch(Exception exception0) {
            throw new AmazonClientException("Couldn\'t compute md5 sum", exception0);
        }
        this.invoke(request0, this.voidResponseHandler, s, null);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketTaggingConfiguration(String s, BucketTaggingConfiguration bucketTaggingConfiguration0) {
        this.setBucketTaggingConfiguration(new SetBucketTaggingConfigurationRequest(s, bucketTaggingConfiguration0));
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketVersioningConfiguration(SetBucketVersioningConfigurationRequest setBucketVersioningConfigurationRequest0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketWebsiteConfiguration(SetBucketWebsiteConfigurationRequest setBucketWebsiteConfigurationRequest0) throws AmazonClientException, AmazonServiceException {
        String s = setBucketWebsiteConfigurationRequest0.getBucketName();
        BucketWebsiteConfiguration bucketWebsiteConfiguration0 = setBucketWebsiteConfigurationRequest0.getConfiguration();
        ValidationUtils.assertParameterNotNull(s, "The bucket name parameter must be specified when setting a bucket\'s website configuration");
        ValidationUtils.assertParameterNotNull(bucketWebsiteConfiguration0, "The bucket website configuration parameter must be specified when setting a bucket\'s website configuration");
        if(bucketWebsiteConfiguration0.getRedirectAllRequestsTo() == null) {
            ValidationUtils.assertParameterNotNull(bucketWebsiteConfiguration0.getIndexDocumentSuffix(), "The bucket website configuration parameter must specify the index document suffix when setting a bucket\'s website configuration");
        }
        Request request0 = this.createRequest(s, null, setBucketWebsiteConfigurationRequest0, HttpMethodName.PUT);
        request0.addParameter("website", null);
        request0.addHeader("Content-Type", "application/xml");
        byte[] arr_b = AmazonS3Client.bucketConfigurationXmlFactory.convertToXmlByteArray(bucketWebsiteConfiguration0);
        request0.addHeader("Content-Length", String.valueOf(arr_b.length));
        request0.setContent(new ByteArrayInputStream(arr_b));
        this.invoke(request0, this.voidResponseHandler, s, null);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setBucketWebsiteConfiguration(String s, BucketWebsiteConfiguration bucketWebsiteConfiguration0) throws AmazonClientException, AmazonServiceException {
    }

    private void setContent(Request request0, byte[] arr_b, String s, boolean z) {
    }

    @Override  // com.amazonaws.AmazonWebServiceClient, com.amazonaws.services.s3.AmazonS3
    public void setEndpoint(String s) {
        if(!s.endsWith("s3-accelerate.amazonaws.com")) {
            super.setEndpoint(s);
            if(!s.endsWith("s3.amazonaws.com")) {
                this.clientRegion = AwsHostNameUtils.parseRegionName(this.endpoint.getHost(), "s3");
            }
            return;
        }
        throw new IllegalStateException("To enable accelerate mode, please use AmazonS3Client.setS3ClientOptions(S3ClientOptions.builder().setAccelerateModeEnabled(true).build());");
    }

    public void setNotificationThreshold(int v) {
        this.notificationThreshold = v;
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setObjectAcl(SetObjectAclRequest setObjectAclRequest0) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(setObjectAclRequest0, "The request must not be null.");
        ValidationUtils.assertParameterNotNull(setObjectAclRequest0.getBucketName(), "The bucket name parameter must be specified when setting an object\'s ACL");
        ValidationUtils.assertParameterNotNull(setObjectAclRequest0.getKey(), "The key parameter must be specified when setting an object\'s ACL");
        if(setObjectAclRequest0.getAcl() != null && setObjectAclRequest0.getCannedAcl() != null) {
            throw new IllegalArgumentException("Only one of the ACL and CannedACL parameters can be specified, not both.");
        }
        if(setObjectAclRequest0.getAcl() != null) {
            this.setAcl(setObjectAclRequest0.getBucketName(), setObjectAclRequest0.getKey(), setObjectAclRequest0.getVersionId(), setObjectAclRequest0.getAcl(), setObjectAclRequest0.isRequesterPays(), setObjectAclRequest0);
            return;
        }
        if(setObjectAclRequest0.getCannedAcl() != null) {
            this.setAcl(setObjectAclRequest0.getBucketName(), setObjectAclRequest0.getKey(), setObjectAclRequest0.getVersionId(), setObjectAclRequest0.getCannedAcl(), setObjectAclRequest0.isRequesterPays(), setObjectAclRequest0);
            return;
        }
        throw new IllegalArgumentException("At least one of the ACL and CannedACL parameters should be specified");
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setObjectAcl(String s, String s1, AccessControlList accessControlList0) throws AmazonClientException, AmazonServiceException {
        this.setObjectAcl(s, s1, null, accessControlList0);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setObjectAcl(String s, String s1, CannedAccessControlList cannedAccessControlList0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setObjectAcl(String s, String s1, String s2, AccessControlList accessControlList0) throws AmazonClientException, AmazonServiceException {
    }

    public void setObjectAcl(String s, String s1, String s2, AccessControlList accessControlList0, RequestMetricCollector requestMetricCollector0) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setObjectAcl(String s, String s1, String s2, CannedAccessControlList cannedAccessControlList0) throws AmazonClientException, AmazonServiceException {
    }

    public void setObjectAcl(String s, String s1, String s2, CannedAccessControlList cannedAccessControlList0, RequestMetricCollector requestMetricCollector0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setObjectRedirectLocation(String s, String s1, String s2) throws AmazonClientException, AmazonServiceException {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public SetObjectTaggingResult setObjectTagging(SetObjectTaggingRequest setObjectTaggingRequest0) {
        ValidationUtils.assertParameterNotNull(setObjectTaggingRequest0, "The request parameter must be specified setting the object tags");
        String s = ValidationUtils.assertStringNotEmpty(setObjectTaggingRequest0.getBucketName(), "BucketName");
        String s1 = (String)ValidationUtils.assertNotNull(setObjectTaggingRequest0.getKey(), "Key");
        ObjectTagging objectTagging0 = (ObjectTagging)ValidationUtils.assertNotNull(setObjectTaggingRequest0.getTagging(), "ObjectTagging");
        Request request0 = this.createRequest(s, s1, setObjectTaggingRequest0, HttpMethodName.PUT);
        request0.addParameter("tagging", null);
        AmazonS3Client.addParameterIfNotNull(request0, "versionId", setObjectTaggingRequest0.getVersionId());
        this.setContent(request0, new ObjectTaggingXmlFactory().convertToXmlByteArray(objectTagging0), "application/xml", true);
        return (SetObjectTaggingResult)this.invoke(request0, new ResponseHeaderHandlerChain(new SetObjectTaggingResponseUnmarshaller(), new HeaderHandler[]{new SetObjectTaggingResponseHeaderHandler()}), s, s1);
    }

    @Override  // com.amazonaws.AmazonWebServiceClient, com.amazonaws.services.s3.AmazonS3
    public void setRegion(Region region0) {
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public void setS3ClientOptions(S3ClientOptions s3ClientOptions0) {
    }

    private void setZeroContentLength(Request request0) {
    }

    private boolean shouldRetryCompleteMultipartUpload(AmazonWebServiceRequest amazonWebServiceRequest0, AmazonS3Exception amazonS3Exception0, int v) {
    }

    private boolean shouldUseVirtualAddressing(URI uRI0, String s) {
    }

    private ByteArrayInputStream toByteArray(InputStream inputStream0) {
        byte[] arr_b = new byte[0x40000];
        int v = 0;
        int v1 = 0x40000;
        while(true) {
        label_3:
            if(v1 <= 0) {
                goto label_9;
            }
            try {
                int v2 = inputStream0.read(arr_b, v, v1);
                if(v2 != -1) {
                    v += v2;
                    v1 -= v2;
                    goto label_3;
                }
            label_9:
                if(inputStream0.read() != -1) {
                    throw new AmazonClientException("Input stream exceeds 256k buffer.");
                }
                inputStream0.close();
                break;
            }
            catch(IOException iOException0) {
                throw new AmazonClientException("Failed to read from inputstream", iOException0);
            }
        }
        return new ByteArrayInputStream(arr_b, 0, v);
    }

    @Override  // com.amazonaws.services.s3.AmazonS3
    public UploadPartResult uploadPart(UploadPartRequest uploadPartRequest0) throws AmazonClientException, AmazonServiceException {
    }

    private String urlEncodeTags(ObjectTagging objectTagging0) {
    }
}

