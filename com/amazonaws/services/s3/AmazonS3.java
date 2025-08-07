package com.amazonaws.services.s3;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.HttpMethod;
import com.amazonaws.services.s3.internal.S3DirectSpi;
import com.amazonaws.services.s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.s3.model.AccessControlList;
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
import com.amazonaws.services.s3.model.MultipartUploadListing;
import com.amazonaws.services.s3.model.ObjectListing;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.Owner;
import com.amazonaws.services.s3.model.PartListing;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;
import com.amazonaws.services.s3.model.Region;
import com.amazonaws.services.s3.model.RestoreObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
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
import com.amazonaws.services.s3.model.StorageClass;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.amazonaws.services.s3.model.UploadPartResult;
import com.amazonaws.services.s3.model.VersionListing;
import com.amazonaws.services.s3.model.analytics.AnalyticsConfiguration;
import com.amazonaws.services.s3.model.inventory.InventoryConfiguration;
import com.amazonaws.services.s3.model.metrics.MetricsConfiguration;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.util.Date;
import java.util.List;

public interface AmazonS3 extends S3DirectSpi {
    @Override  // com.amazonaws.services.s3.internal.S3DirectSpi
    void abortMultipartUpload(AbortMultipartUploadRequest arg1) throws AmazonClientException, AmazonServiceException;

    void changeObjectStorageClass(String arg1, String arg2, StorageClass arg3) throws AmazonClientException, AmazonServiceException;

    @Override  // com.amazonaws.services.s3.internal.S3DirectSpi
    CompleteMultipartUploadResult completeMultipartUpload(CompleteMultipartUploadRequest arg1) throws AmazonClientException, AmazonServiceException;

    CopyObjectResult copyObject(CopyObjectRequest arg1) throws AmazonClientException, AmazonServiceException;

    CopyObjectResult copyObject(String arg1, String arg2, String arg3, String arg4) throws AmazonClientException, AmazonServiceException;

    @Override  // com.amazonaws.services.s3.internal.S3DirectSpi
    CopyPartResult copyPart(CopyPartRequest arg1) throws AmazonClientException, AmazonServiceException;

    Bucket createBucket(CreateBucketRequest arg1) throws AmazonClientException, AmazonServiceException;

    Bucket createBucket(String arg1) throws AmazonClientException, AmazonServiceException;

    Bucket createBucket(String arg1, Region arg2) throws AmazonClientException, AmazonServiceException;

    Bucket createBucket(String arg1, String arg2) throws AmazonClientException, AmazonServiceException;

    void deleteBucket(DeleteBucketRequest arg1) throws AmazonClientException, AmazonServiceException;

    void deleteBucket(String arg1) throws AmazonClientException, AmazonServiceException;

    DeleteBucketAnalyticsConfigurationResult deleteBucketAnalyticsConfiguration(DeleteBucketAnalyticsConfigurationRequest arg1) throws AmazonServiceException, AmazonClientException;

    DeleteBucketAnalyticsConfigurationResult deleteBucketAnalyticsConfiguration(String arg1, String arg2) throws AmazonServiceException, AmazonClientException;

    void deleteBucketCrossOriginConfiguration(DeleteBucketCrossOriginConfigurationRequest arg1);

    void deleteBucketCrossOriginConfiguration(String arg1);

    DeleteBucketInventoryConfigurationResult deleteBucketInventoryConfiguration(DeleteBucketInventoryConfigurationRequest arg1) throws AmazonServiceException, AmazonClientException;

    DeleteBucketInventoryConfigurationResult deleteBucketInventoryConfiguration(String arg1, String arg2) throws AmazonServiceException, AmazonClientException;

    void deleteBucketLifecycleConfiguration(DeleteBucketLifecycleConfigurationRequest arg1);

    void deleteBucketLifecycleConfiguration(String arg1);

    DeleteBucketMetricsConfigurationResult deleteBucketMetricsConfiguration(DeleteBucketMetricsConfigurationRequest arg1) throws AmazonServiceException, AmazonClientException;

    DeleteBucketMetricsConfigurationResult deleteBucketMetricsConfiguration(String arg1, String arg2) throws AmazonServiceException, AmazonClientException;

    void deleteBucketPolicy(DeleteBucketPolicyRequest arg1) throws AmazonClientException, AmazonServiceException;

    void deleteBucketPolicy(String arg1) throws AmazonClientException, AmazonServiceException;

    void deleteBucketReplicationConfiguration(DeleteBucketReplicationConfigurationRequest arg1) throws AmazonServiceException, AmazonClientException;

    void deleteBucketReplicationConfiguration(String arg1) throws AmazonServiceException, AmazonClientException;

    void deleteBucketTaggingConfiguration(DeleteBucketTaggingConfigurationRequest arg1);

    void deleteBucketTaggingConfiguration(String arg1);

    void deleteBucketWebsiteConfiguration(DeleteBucketWebsiteConfigurationRequest arg1) throws AmazonClientException, AmazonServiceException;

    void deleteBucketWebsiteConfiguration(String arg1) throws AmazonClientException, AmazonServiceException;

    void deleteObject(DeleteObjectRequest arg1) throws AmazonClientException, AmazonServiceException;

    void deleteObject(String arg1, String arg2) throws AmazonClientException, AmazonServiceException;

    DeleteObjectTaggingResult deleteObjectTagging(DeleteObjectTaggingRequest arg1);

    DeleteObjectsResult deleteObjects(DeleteObjectsRequest arg1) throws AmazonClientException, AmazonServiceException;

    void deleteVersion(DeleteVersionRequest arg1) throws AmazonClientException, AmazonServiceException;

    void deleteVersion(String arg1, String arg2, String arg3) throws AmazonClientException, AmazonServiceException;

    void disableRequesterPays(String arg1) throws AmazonServiceException, AmazonClientException;

    boolean doesBucketExist(String arg1) throws AmazonClientException, AmazonServiceException;

    boolean doesObjectExist(String arg1, String arg2) throws AmazonServiceException, AmazonClientException;

    void enableRequesterPays(String arg1) throws AmazonServiceException, AmazonClientException;

    URL generatePresignedUrl(GeneratePresignedUrlRequest arg1) throws AmazonClientException;

    URL generatePresignedUrl(String arg1, String arg2, Date arg3) throws AmazonClientException;

    URL generatePresignedUrl(String arg1, String arg2, Date arg3, HttpMethod arg4) throws AmazonClientException;

    BucketAccelerateConfiguration getBucketAccelerateConfiguration(GetBucketAccelerateConfigurationRequest arg1) throws AmazonServiceException, AmazonClientException;

    BucketAccelerateConfiguration getBucketAccelerateConfiguration(String arg1) throws AmazonServiceException, AmazonClientException;

    AccessControlList getBucketAcl(GetBucketAclRequest arg1) throws AmazonClientException, AmazonServiceException;

    AccessControlList getBucketAcl(String arg1) throws AmazonClientException, AmazonServiceException;

    GetBucketAnalyticsConfigurationResult getBucketAnalyticsConfiguration(GetBucketAnalyticsConfigurationRequest arg1) throws AmazonServiceException, AmazonClientException;

    GetBucketAnalyticsConfigurationResult getBucketAnalyticsConfiguration(String arg1, String arg2) throws AmazonServiceException, AmazonClientException;

    BucketCrossOriginConfiguration getBucketCrossOriginConfiguration(GetBucketCrossOriginConfigurationRequest arg1);

    BucketCrossOriginConfiguration getBucketCrossOriginConfiguration(String arg1);

    GetBucketInventoryConfigurationResult getBucketInventoryConfiguration(GetBucketInventoryConfigurationRequest arg1) throws AmazonServiceException, AmazonClientException;

    GetBucketInventoryConfigurationResult getBucketInventoryConfiguration(String arg1, String arg2) throws AmazonServiceException, AmazonClientException;

    BucketLifecycleConfiguration getBucketLifecycleConfiguration(GetBucketLifecycleConfigurationRequest arg1);

    BucketLifecycleConfiguration getBucketLifecycleConfiguration(String arg1);

    String getBucketLocation(GetBucketLocationRequest arg1) throws AmazonClientException, AmazonServiceException;

    String getBucketLocation(String arg1) throws AmazonClientException, AmazonServiceException;

    BucketLoggingConfiguration getBucketLoggingConfiguration(GetBucketLoggingConfigurationRequest arg1) throws AmazonClientException, AmazonServiceException;

    BucketLoggingConfiguration getBucketLoggingConfiguration(String arg1) throws AmazonClientException, AmazonServiceException;

    GetBucketMetricsConfigurationResult getBucketMetricsConfiguration(GetBucketMetricsConfigurationRequest arg1) throws AmazonServiceException, AmazonClientException;

    GetBucketMetricsConfigurationResult getBucketMetricsConfiguration(String arg1, String arg2) throws AmazonServiceException, AmazonClientException;

    BucketNotificationConfiguration getBucketNotificationConfiguration(GetBucketNotificationConfigurationRequest arg1) throws AmazonClientException, AmazonServiceException;

    BucketNotificationConfiguration getBucketNotificationConfiguration(String arg1) throws AmazonClientException, AmazonServiceException;

    BucketPolicy getBucketPolicy(GetBucketPolicyRequest arg1) throws AmazonClientException, AmazonServiceException;

    BucketPolicy getBucketPolicy(String arg1) throws AmazonClientException, AmazonServiceException;

    BucketReplicationConfiguration getBucketReplicationConfiguration(GetBucketReplicationConfigurationRequest arg1) throws AmazonServiceException, AmazonClientException;

    BucketReplicationConfiguration getBucketReplicationConfiguration(String arg1) throws AmazonServiceException, AmazonClientException;

    BucketTaggingConfiguration getBucketTaggingConfiguration(GetBucketTaggingConfigurationRequest arg1);

    BucketTaggingConfiguration getBucketTaggingConfiguration(String arg1);

    BucketVersioningConfiguration getBucketVersioningConfiguration(GetBucketVersioningConfigurationRequest arg1) throws AmazonClientException, AmazonServiceException;

    BucketVersioningConfiguration getBucketVersioningConfiguration(String arg1) throws AmazonClientException, AmazonServiceException;

    BucketWebsiteConfiguration getBucketWebsiteConfiguration(GetBucketWebsiteConfigurationRequest arg1) throws AmazonClientException, AmazonServiceException;

    BucketWebsiteConfiguration getBucketWebsiteConfiguration(String arg1) throws AmazonClientException, AmazonServiceException;

    S3ResponseMetadata getCachedResponseMetadata(AmazonWebServiceRequest arg1);

    @Override  // com.amazonaws.services.s3.internal.S3DirectSpi
    ObjectMetadata getObject(GetObjectRequest arg1, File arg2) throws AmazonClientException, AmazonServiceException;

    @Override  // com.amazonaws.services.s3.internal.S3DirectSpi
    S3Object getObject(GetObjectRequest arg1) throws AmazonClientException, AmazonServiceException;

    S3Object getObject(String arg1, String arg2) throws AmazonClientException, AmazonServiceException;

    AccessControlList getObjectAcl(GetObjectAclRequest arg1) throws AmazonClientException, AmazonServiceException;

    AccessControlList getObjectAcl(String arg1, String arg2) throws AmazonClientException, AmazonServiceException;

    AccessControlList getObjectAcl(String arg1, String arg2, String arg3) throws AmazonClientException, AmazonServiceException;

    String getObjectAsString(String arg1, String arg2) throws AmazonServiceException, AmazonClientException;

    ObjectMetadata getObjectMetadata(GetObjectMetadataRequest arg1) throws AmazonClientException, AmazonServiceException;

    ObjectMetadata getObjectMetadata(String arg1, String arg2) throws AmazonClientException, AmazonServiceException;

    GetObjectTaggingResult getObjectTagging(GetObjectTaggingRequest arg1);

    Region getRegion();

    String getRegionName();

    Owner getS3AccountOwner() throws AmazonClientException, AmazonServiceException;

    Owner getS3AccountOwner(GetS3AccountOwnerRequest arg1) throws AmazonClientException, AmazonServiceException;

    URL getUrl(String arg1, String arg2);

    HeadBucketResult headBucket(HeadBucketRequest arg1) throws AmazonClientException, AmazonServiceException;

    @Override  // com.amazonaws.services.s3.internal.S3DirectSpi
    InitiateMultipartUploadResult initiateMultipartUpload(InitiateMultipartUploadRequest arg1) throws AmazonClientException, AmazonServiceException;

    boolean isRequesterPaysEnabled(String arg1) throws AmazonServiceException, AmazonClientException;

    ListBucketAnalyticsConfigurationsResult listBucketAnalyticsConfigurations(ListBucketAnalyticsConfigurationsRequest arg1) throws AmazonServiceException, AmazonClientException;

    ListBucketInventoryConfigurationsResult listBucketInventoryConfigurations(ListBucketInventoryConfigurationsRequest arg1) throws AmazonServiceException, AmazonClientException;

    ListBucketMetricsConfigurationsResult listBucketMetricsConfigurations(ListBucketMetricsConfigurationsRequest arg1) throws AmazonServiceException, AmazonClientException;

    List listBuckets() throws AmazonClientException, AmazonServiceException;

    List listBuckets(ListBucketsRequest arg1) throws AmazonClientException, AmazonServiceException;

    MultipartUploadListing listMultipartUploads(ListMultipartUploadsRequest arg1) throws AmazonClientException, AmazonServiceException;

    ObjectListing listNextBatchOfObjects(ListNextBatchOfObjectsRequest arg1) throws AmazonClientException, AmazonServiceException;

    ObjectListing listNextBatchOfObjects(ObjectListing arg1) throws AmazonClientException, AmazonServiceException;

    VersionListing listNextBatchOfVersions(ListNextBatchOfVersionsRequest arg1) throws AmazonClientException, AmazonServiceException;

    VersionListing listNextBatchOfVersions(VersionListing arg1) throws AmazonClientException, AmazonServiceException;

    ObjectListing listObjects(ListObjectsRequest arg1) throws AmazonClientException, AmazonServiceException;

    ObjectListing listObjects(String arg1) throws AmazonClientException, AmazonServiceException;

    ObjectListing listObjects(String arg1, String arg2) throws AmazonClientException, AmazonServiceException;

    ListObjectsV2Result listObjectsV2(ListObjectsV2Request arg1) throws AmazonClientException, AmazonServiceException;

    ListObjectsV2Result listObjectsV2(String arg1) throws AmazonClientException, AmazonServiceException;

    ListObjectsV2Result listObjectsV2(String arg1, String arg2) throws AmazonClientException, AmazonServiceException;

    PartListing listParts(ListPartsRequest arg1) throws AmazonClientException, AmazonServiceException;

    VersionListing listVersions(ListVersionsRequest arg1) throws AmazonClientException, AmazonServiceException;

    VersionListing listVersions(String arg1, String arg2) throws AmazonClientException, AmazonServiceException;

    VersionListing listVersions(String arg1, String arg2, String arg3, String arg4, String arg5, Integer arg6) throws AmazonClientException, AmazonServiceException;

    @Override  // com.amazonaws.services.s3.internal.S3DirectSpi
    PutObjectResult putObject(PutObjectRequest arg1) throws AmazonClientException, AmazonServiceException;

    PutObjectResult putObject(String arg1, String arg2, File arg3) throws AmazonClientException, AmazonServiceException;

    PutObjectResult putObject(String arg1, String arg2, InputStream arg3, ObjectMetadata arg4) throws AmazonClientException, AmazonServiceException;

    PutObjectResult putObject(String arg1, String arg2, String arg3) throws AmazonServiceException, AmazonClientException;

    void restoreObject(RestoreObjectRequest arg1) throws AmazonServiceException;

    void restoreObject(String arg1, String arg2, int arg3) throws AmazonServiceException;

    void setBucketAccelerateConfiguration(SetBucketAccelerateConfigurationRequest arg1) throws AmazonServiceException, AmazonClientException;

    void setBucketAccelerateConfiguration(String arg1, BucketAccelerateConfiguration arg2) throws AmazonServiceException, AmazonClientException;

    void setBucketAcl(SetBucketAclRequest arg1) throws AmazonClientException, AmazonServiceException;

    void setBucketAcl(String arg1, AccessControlList arg2) throws AmazonClientException, AmazonServiceException;

    void setBucketAcl(String arg1, CannedAccessControlList arg2) throws AmazonClientException, AmazonServiceException;

    SetBucketAnalyticsConfigurationResult setBucketAnalyticsConfiguration(SetBucketAnalyticsConfigurationRequest arg1) throws AmazonServiceException, AmazonClientException;

    SetBucketAnalyticsConfigurationResult setBucketAnalyticsConfiguration(String arg1, AnalyticsConfiguration arg2) throws AmazonServiceException, AmazonClientException;

    void setBucketCrossOriginConfiguration(SetBucketCrossOriginConfigurationRequest arg1);

    void setBucketCrossOriginConfiguration(String arg1, BucketCrossOriginConfiguration arg2);

    SetBucketInventoryConfigurationResult setBucketInventoryConfiguration(SetBucketInventoryConfigurationRequest arg1) throws AmazonServiceException, AmazonClientException;

    SetBucketInventoryConfigurationResult setBucketInventoryConfiguration(String arg1, InventoryConfiguration arg2) throws AmazonServiceException, AmazonClientException;

    void setBucketLifecycleConfiguration(SetBucketLifecycleConfigurationRequest arg1);

    void setBucketLifecycleConfiguration(String arg1, BucketLifecycleConfiguration arg2);

    void setBucketLoggingConfiguration(SetBucketLoggingConfigurationRequest arg1) throws AmazonClientException, AmazonServiceException;

    SetBucketMetricsConfigurationResult setBucketMetricsConfiguration(SetBucketMetricsConfigurationRequest arg1) throws AmazonServiceException, AmazonClientException;

    SetBucketMetricsConfigurationResult setBucketMetricsConfiguration(String arg1, MetricsConfiguration arg2) throws AmazonServiceException, AmazonClientException;

    void setBucketNotificationConfiguration(SetBucketNotificationConfigurationRequest arg1) throws AmazonClientException, AmazonServiceException;

    void setBucketNotificationConfiguration(String arg1, BucketNotificationConfiguration arg2) throws AmazonClientException, AmazonServiceException;

    void setBucketPolicy(SetBucketPolicyRequest arg1) throws AmazonClientException, AmazonServiceException;

    void setBucketPolicy(String arg1, String arg2) throws AmazonClientException, AmazonServiceException;

    void setBucketReplicationConfiguration(SetBucketReplicationConfigurationRequest arg1) throws AmazonServiceException, AmazonClientException;

    void setBucketReplicationConfiguration(String arg1, BucketReplicationConfiguration arg2) throws AmazonServiceException, AmazonClientException;

    void setBucketTaggingConfiguration(SetBucketTaggingConfigurationRequest arg1);

    void setBucketTaggingConfiguration(String arg1, BucketTaggingConfiguration arg2);

    void setBucketVersioningConfiguration(SetBucketVersioningConfigurationRequest arg1) throws AmazonClientException, AmazonServiceException;

    void setBucketWebsiteConfiguration(SetBucketWebsiteConfigurationRequest arg1) throws AmazonClientException, AmazonServiceException;

    void setBucketWebsiteConfiguration(String arg1, BucketWebsiteConfiguration arg2) throws AmazonClientException, AmazonServiceException;

    void setEndpoint(String arg1);

    void setObjectAcl(SetObjectAclRequest arg1) throws AmazonClientException, AmazonServiceException;

    void setObjectAcl(String arg1, String arg2, AccessControlList arg3) throws AmazonClientException, AmazonServiceException;

    void setObjectAcl(String arg1, String arg2, CannedAccessControlList arg3) throws AmazonClientException, AmazonServiceException;

    void setObjectAcl(String arg1, String arg2, String arg3, AccessControlList arg4) throws AmazonClientException, AmazonServiceException;

    void setObjectAcl(String arg1, String arg2, String arg3, CannedAccessControlList arg4) throws AmazonClientException, AmazonServiceException;

    void setObjectRedirectLocation(String arg1, String arg2, String arg3) throws AmazonClientException, AmazonServiceException;

    SetObjectTaggingResult setObjectTagging(SetObjectTaggingRequest arg1);

    void setRegion(com.amazonaws.regions.Region arg1) throws IllegalArgumentException;

    void setS3ClientOptions(S3ClientOptions arg1);

    @Override  // com.amazonaws.services.s3.internal.S3DirectSpi
    UploadPartResult uploadPart(UploadPartRequest arg1) throws AmazonClientException, AmazonServiceException;
}

