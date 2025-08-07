package com.amazonaws.services.s3.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.Log;
import com.amazonaws.services.s3.internal.DeleteObjectsResponse;
import com.amazonaws.services.s3.internal.ObjectExpirationResult;
import com.amazonaws.services.s3.internal.S3RequesterChargedResult;
import com.amazonaws.services.s3.internal.S3VersionResult;
import com.amazonaws.services.s3.internal.ServerSideEncryptionResult;
import com.amazonaws.services.s3.internal.ServiceUtils;
import com.amazonaws.services.s3.model.AbortIncompleteMultipartUpload;
import com.amazonaws.services.s3.model.AccessControlList;
import com.amazonaws.services.s3.model.AmazonS3Exception;
import com.amazonaws.services.s3.model.Bucket;
import com.amazonaws.services.s3.model.BucketAccelerateConfiguration;
import com.amazonaws.services.s3.model.BucketCrossOriginConfiguration;
import com.amazonaws.services.s3.model.BucketLifecycleConfiguration.NoncurrentVersionTransition;
import com.amazonaws.services.s3.model.BucketLifecycleConfiguration.Rule;
import com.amazonaws.services.s3.model.BucketLifecycleConfiguration.Transition;
import com.amazonaws.services.s3.model.BucketLifecycleConfiguration;
import com.amazonaws.services.s3.model.BucketLoggingConfiguration;
import com.amazonaws.services.s3.model.BucketReplicationConfiguration;
import com.amazonaws.services.s3.model.BucketTaggingConfiguration;
import com.amazonaws.services.s3.model.BucketVersioningConfiguration;
import com.amazonaws.services.s3.model.BucketWebsiteConfiguration;
import com.amazonaws.services.s3.model.CORSRule;
import com.amazonaws.services.s3.model.CanonicalGrantee;
import com.amazonaws.services.s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.s3.model.CopyObjectResult;
import com.amazonaws.services.s3.model.DeleteObjectsResult.DeletedObject;
import com.amazonaws.services.s3.model.EmailAddressGrantee;
import com.amazonaws.services.s3.model.GetBucketAnalyticsConfigurationResult;
import com.amazonaws.services.s3.model.GetBucketInventoryConfigurationResult;
import com.amazonaws.services.s3.model.GetBucketMetricsConfigurationResult;
import com.amazonaws.services.s3.model.GetObjectTaggingResult;
import com.amazonaws.services.s3.model.Grantee;
import com.amazonaws.services.s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.s3.model.ListBucketAnalyticsConfigurationsResult;
import com.amazonaws.services.s3.model.ListBucketInventoryConfigurationsResult;
import com.amazonaws.services.s3.model.ListBucketMetricsConfigurationsResult;
import com.amazonaws.services.s3.model.ListObjectsV2Result;
import com.amazonaws.services.s3.model.MultiObjectDeleteException.DeleteError;
import com.amazonaws.services.s3.model.MultipartUpload;
import com.amazonaws.services.s3.model.MultipartUploadListing;
import com.amazonaws.services.s3.model.ObjectListing;
import com.amazonaws.services.s3.model.Owner;
import com.amazonaws.services.s3.model.PartListing;
import com.amazonaws.services.s3.model.PartSummary;
import com.amazonaws.services.s3.model.Permission;
import com.amazonaws.services.s3.model.RedirectRule;
import com.amazonaws.services.s3.model.ReplicationDestinationConfig;
import com.amazonaws.services.s3.model.ReplicationRule;
import com.amazonaws.services.s3.model.RequestPaymentConfiguration;
import com.amazonaws.services.s3.model.RoutingRule;
import com.amazonaws.services.s3.model.RoutingRuleCondition;
import com.amazonaws.services.s3.model.S3ObjectSummary;
import com.amazonaws.services.s3.model.S3VersionSummary;
import com.amazonaws.services.s3.model.Tag;
import com.amazonaws.services.s3.model.VersionListing;
import com.amazonaws.services.s3.model.analytics.AnalyticsConfiguration;
import com.amazonaws.services.s3.model.analytics.AnalyticsExportDestination;
import com.amazonaws.services.s3.model.analytics.AnalyticsFilter;
import com.amazonaws.services.s3.model.analytics.AnalyticsS3BucketDestination;
import com.amazonaws.services.s3.model.analytics.StorageClassAnalysis;
import com.amazonaws.services.s3.model.analytics.StorageClassAnalysisDataExport;
import com.amazonaws.services.s3.model.inventory.InventoryConfiguration;
import com.amazonaws.services.s3.model.inventory.InventoryDestination;
import com.amazonaws.services.s3.model.inventory.InventoryFilter;
import com.amazonaws.services.s3.model.inventory.InventoryS3BucketDestination;
import com.amazonaws.services.s3.model.inventory.InventorySchedule;
import com.amazonaws.services.s3.model.lifecycle.LifecycleFilter;
import com.amazonaws.services.s3.model.metrics.MetricsConfiguration;
import com.amazonaws.services.s3.model.metrics.MetricsFilter;
import com.amazonaws.util.StringUtils;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.xml.sax.Attributes;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;

public class XmlResponsesSaxParser {
    public static class AccessControlListHandler extends AbstractHandler {
        private final AccessControlList accessControlList;
        private Grantee currentGrantee;
        private Permission currentPermission;

        public AccessControlListHandler() {
            this.accessControlList = new AccessControlList();
            this.currentGrantee = null;
            this.currentPermission = null;
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
            if(this.in(new String[]{"AccessControlPolicy"})) {
                if(s1.equals("Owner")) {
                    Owner owner0 = new Owner();
                    this.accessControlList.setOwner(owner0);
                    return;
                }
            }
            else if((this.in(new String[]{"AccessControlPolicy", "AccessControlList", "Grant"})) && (s1.equals("Grantee"))) {
                String s3 = XmlResponsesSaxParser.findAttributeValue("xsi:type", attributes0);
                if("AmazonCustomerByEmail".equals(s3)) {
                    this.currentGrantee = new EmailAddressGrantee(null);
                    return;
                }
                if("CanonicalUser".equals(s3)) {
                    this.currentGrantee = new CanonicalGrantee(null);
                    return;
                }
                "Group".equals(s3);
            }
        }

        public AccessControlList getAccessControlList() {
        }
    }

    public static class BucketAccelerateConfigurationHandler extends AbstractHandler {
        private final BucketAccelerateConfiguration configuration;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public BucketAccelerateConfiguration getConfiguration() {
        }
    }

    public static class BucketCrossOriginConfigurationHandler extends AbstractHandler {
        private List allowedHeaders;
        private List allowedMethods;
        private List allowedOrigins;
        private final BucketCrossOriginConfiguration configuration;
        private CORSRule currentRule;
        private List exposedHeaders;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public BucketCrossOriginConfiguration getConfiguration() {
        }
    }

    public static class BucketLifecycleConfigurationHandler extends AbstractHandler {
        private AbortIncompleteMultipartUpload abortIncompleteMultipartUpload;
        private List andOperandsList;
        private final BucketLifecycleConfiguration configuration;
        private LifecycleFilter currentFilter;
        private NoncurrentVersionTransition currentNcvTransition;
        private Rule currentRule;
        private String currentTagKey;
        private String currentTagValue;
        private Transition currentTransition;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public BucketLifecycleConfiguration getConfiguration() {
        }
    }

    public static class BucketLocationHandler extends AbstractHandler {
        private String location;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public String getLocation() {
            return this.location;
        }
    }

    public static class BucketLoggingConfigurationHandler extends AbstractHandler {
        private final BucketLoggingConfiguration bucketLoggingConfiguration;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public BucketLoggingConfiguration getBucketLoggingConfiguration() {
        }
    }

    public static class BucketReplicationConfigurationHandler extends AbstractHandler {
        private static final String BUCKET;
        private static final String DESTINATION;
        private static final String ID;
        private static final String PREFIX;
        private static final String REPLICATION_CONFIG;
        private static final String ROLE;
        private static final String RULE;
        private static final String STATUS;
        private static final String STORAGECLASS;
        private final BucketReplicationConfiguration bucketReplicationConfiguration;
        private ReplicationRule currentRule;
        private String currentRuleId;
        private ReplicationDestinationConfig destinationConfig;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public BucketReplicationConfiguration getConfiguration() {
        }
    }

    public static class BucketTaggingConfigurationHandler extends AbstractHandler {
        private final BucketTaggingConfiguration configuration;
        private String currentTagKey;
        private Map currentTagSet;
        private String currentTagValue;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public BucketTaggingConfiguration getConfiguration() {
            return this.configuration;
        }
    }

    public static class BucketVersioningConfigurationHandler extends AbstractHandler {
        private final BucketVersioningConfiguration configuration;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public BucketVersioningConfiguration getConfiguration() {
        }
    }

    public static class BucketWebsiteConfigurationHandler extends AbstractHandler {
        private final BucketWebsiteConfiguration configuration;
        private RoutingRuleCondition currentCondition;
        private RedirectRule currentRedirectRule;
        private RoutingRule currentRoutingRule;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public BucketWebsiteConfiguration getConfiguration() {
        }
    }

    public static class CompleteMultipartUploadHandler extends AbstractSSEHandler implements ObjectExpirationResult, S3RequesterChargedResult, S3VersionResult {
        private AmazonS3Exception ase;
        private String errorCode;
        private String hostId;
        private String requestId;
        private CompleteMultipartUploadResult result;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public AmazonS3Exception getAmazonS3Exception() {
        }

        public CompleteMultipartUploadResult getCompleteMultipartUploadResult() {
        }

        @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
        public Date getExpirationTime() {
        }

        @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
        public String getExpirationTimeRuleId() {
        }

        @Override  // com.amazonaws.services.s3.internal.S3VersionResult
        public String getVersionId() {
        }

        @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
        public boolean isRequesterCharged() {
        }

        @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
        public void setExpirationTime(Date date0) {
        }

        @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
        public void setExpirationTimeRuleId(String s) {
        }

        @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
        public void setRequesterCharged(boolean z) {
        }

        @Override  // com.amazonaws.services.s3.internal.S3VersionResult
        public void setVersionId(String s) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractSSEHandler
        protected ServerSideEncryptionResult sseResult() {
        }
    }

    public static class CopyObjectResultHandler extends AbstractSSEHandler implements ObjectExpirationResult, S3RequesterChargedResult, S3VersionResult {
        private String errorCode;
        private String errorHostId;
        private String errorMessage;
        private String errorRequestId;
        private boolean receivedErrorResponse;
        private final CopyObjectResult result;

        public CopyObjectResultHandler() {
            this.result = new CopyObjectResult();
            this.errorCode = null;
            this.errorMessage = null;
            this.errorRequestId = null;
            this.errorHostId = null;
            this.receivedErrorResponse = false;
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
            if((this.in(new String[]{"CopyObjectResult"})) || (this.in(new String[]{"CopyPartResult"}))) {
                if(s1.equals("LastModified")) {
                    Date date0 = ServiceUtils.parseIso8601Date(this.getText());
                    this.result.setLastModifiedDate(date0);
                    return;
                }
                if(s1.equals("ETag")) {
                    String s3 = ServiceUtils.removeQuotes(this.getText());
                    this.result.setETag(s3);
                }
            }
            else if(this.in(new String[]{"Error"})) {
                if(s1.equals("Code")) {
                    this.errorCode = this.getText();
                    return;
                }
                if(s1.equals("Message")) {
                    this.errorMessage = this.getText();
                    return;
                }
                if(s1.equals("RequestId")) {
                    this.errorRequestId = this.getText();
                    return;
                }
                if(s1.equals("HostId")) {
                    this.errorHostId = this.getText();
                    return;
                }
            }
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public String getETag() {
            return this.result.getETag();
        }

        public String getErrorCode() {
        }

        public String getErrorHostId() {
        }

        public String getErrorMessage() {
        }

        public String getErrorRequestId() {
        }

        @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
        public Date getExpirationTime() {
        }

        @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
        public String getExpirationTimeRuleId() {
        }

        public Date getLastModified() {
        }

        @Override  // com.amazonaws.services.s3.internal.S3VersionResult
        public String getVersionId() {
        }

        public boolean isErrorResponse() {
        }

        @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
        public boolean isRequesterCharged() {
            return this.result.isRequesterCharged();
        }

        @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
        public void setExpirationTime(Date date0) {
        }

        @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
        public void setExpirationTimeRuleId(String s) {
            this.result.setExpirationTimeRuleId(s);
        }

        @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
        public void setRequesterCharged(boolean z) {
        }

        @Override  // com.amazonaws.services.s3.internal.S3VersionResult
        public void setVersionId(String s) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractSSEHandler
        protected ServerSideEncryptionResult sseResult() {
        }
    }

    public static class DeleteObjectsHandler extends AbstractHandler {
        private DeletedObject currentDeletedObject;
        private DeleteError currentError;
        private final DeleteObjectsResponse response;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
            if(this.in(new String[]{"DeleteResult"})) {
                if(s1.equals("Deleted")) {
                    this.response.getDeletedObjects().add(this.currentDeletedObject);
                    this.currentDeletedObject = null;
                    return;
                }
                if(s1.equals("Error")) {
                    this.response.getErrors().add(this.currentError);
                    this.currentError = null;
                    return;
                }
            }
            else if(this.in(new String[]{"DeleteResult", "Deleted"})) {
                if(s1.equals("Key")) {
                    this.currentDeletedObject.setKey(this.getText());
                    return;
                }
                if(s1.equals("VersionId")) {
                    this.currentDeletedObject.setVersionId(this.getText());
                    return;
                }
                if(s1.equals("DeleteMarker")) {
                    this.currentDeletedObject.setDeleteMarker(this.getText().equals("true"));
                    return;
                }
                if(s1.equals("DeleteMarkerVersionId")) {
                    this.currentDeletedObject.setDeleteMarkerVersionId(this.getText());
                    return;
                }
            }
            else if(this.in(new String[]{"DeleteResult", "Error"})) {
                if(s1.equals("Key")) {
                    this.currentError.setKey(this.getText());
                    return;
                }
                if(s1.equals("VersionId")) {
                    this.currentError.setVersionId(this.getText());
                    return;
                }
                if(s1.equals("Code")) {
                    this.currentError.setCode(this.getText());
                    return;
                }
                if(s1.equals("Message")) {
                    this.currentError.setMessage(this.getText());
                }
            }
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
            if(this.in(new String[]{"DeleteResult"})) {
                if(s1.equals("Deleted")) {
                    this.currentDeletedObject = new DeletedObject();
                    return;
                }
                if(s1.equals("Error")) {
                    this.currentError = new DeleteError();
                }
            }
        }

        public DeleteObjectsResponse getDeleteObjectResult() {
        }
    }

    public static class GetBucketAnalyticsConfigurationHandler extends AbstractHandler {
        private List andOperandsList;
        private final AnalyticsConfiguration configuration;
        private String currentTagKey;
        private String currentTagValue;
        private StorageClassAnalysisDataExport dataExport;
        private AnalyticsExportDestination destination;
        private AnalyticsFilter filter;
        private AnalyticsS3BucketDestination s3BucketDestination;
        private StorageClassAnalysis storageClassAnalysis;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public GetBucketAnalyticsConfigurationResult getResult() {
        }
    }

    public static class GetBucketInventoryConfigurationHandler extends AbstractHandler {
        private final InventoryConfiguration configuration;
        private InventoryFilter filter;
        private InventoryDestination inventoryDestination;
        private InventorySchedule inventorySchedule;
        private List optionalFields;
        private final GetBucketInventoryConfigurationResult result;
        private InventoryS3BucketDestination s3BucketDestination;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public GetBucketInventoryConfigurationResult getResult() {
            return this.result.withInventoryConfiguration(this.configuration);
        }
    }

    public static class GetBucketMetricsConfigurationHandler extends AbstractHandler {
        private List andOperandsList;
        private final MetricsConfiguration configuration;
        private String currentTagKey;
        private String currentTagValue;
        private MetricsFilter filter;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public GetBucketMetricsConfigurationResult getResult() {
        }
    }

    public static class GetObjectTaggingHandler extends AbstractHandler {
        private String currentTagKey;
        private String currentTagValue;
        private GetObjectTaggingResult getObjectTaggingResult;
        private List tagSet;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
            if((this.in(new String[]{"Tagging"})) && (s1.equals("TagSet"))) {
                this.getObjectTaggingResult = new GetObjectTaggingResult(this.tagSet);
                this.tagSet = null;
            }
            if(this.in(new String[]{"Tagging", "TagSet"})) {
                if(s1.equals("Tag")) {
                    this.tagSet.add(new Tag(this.currentTagKey, this.currentTagValue));
                    this.currentTagKey = null;
                    this.currentTagValue = null;
                    return;
                }
            }
            else if(this.in(new String[]{"Tagging", "TagSet", "Tag"})) {
                if(s1.equals("Key")) {
                    this.currentTagKey = this.getText();
                    return;
                }
                if(s1.equals("Value")) {
                    this.currentTagValue = this.getText();
                }
            }
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public GetObjectTaggingResult getResult() {
        }
    }

    public static class InitiateMultipartUploadHandler extends AbstractHandler {
        private final InitiateMultipartUploadResult result;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public InitiateMultipartUploadResult getInitiateMultipartUploadResult() {
        }
    }

    public static class ListAllMyBucketsHandler extends AbstractHandler {
        private final List buckets;
        private Owner bucketsOwner;
        private Bucket currentBucket;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
            if(this.in(new String[]{"ListAllMyBucketsResult"})) {
                if(s1.equals("Owner")) {
                    this.bucketsOwner = new Owner();
                    return;
                }
            }
            else if((this.in(new String[]{"ListAllMyBucketsResult", "Buckets"})) && (s1.equals("Bucket"))) {
                this.currentBucket = new Bucket();
                this.currentBucket.setOwner(this.bucketsOwner);
            }
        }

        public List getBuckets() {
        }

        public Owner getOwner() {
        }
    }

    public static class ListBucketAnalyticsConfigurationHandler extends AbstractHandler {
        private List andOperandsList;
        private AnalyticsConfiguration currentConfiguration;
        private AnalyticsFilter currentFilter;
        private String currentTagKey;
        private String currentTagValue;
        private StorageClassAnalysisDataExport dataExport;
        private AnalyticsExportDestination destination;
        private final ListBucketAnalyticsConfigurationsResult result;
        private AnalyticsS3BucketDestination s3BucketDestination;
        private StorageClassAnalysis storageClassAnalysis;

        public ListBucketAnalyticsConfigurationHandler() {
            this.result = new ListBucketAnalyticsConfigurationsResult();
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public ListBucketAnalyticsConfigurationsResult getResult() {
        }
    }

    public static class ListBucketHandler extends AbstractHandler {
        private S3ObjectSummary currentObject;
        private Owner currentOwner;
        private String lastKey;
        private final ObjectListing objectListing;
        private final boolean shouldSDKDecodeResponse;

        public ListBucketHandler(boolean z) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public ObjectListing getObjectListing() {
        }
    }

    public static class ListBucketInventoryConfigurationsHandler extends AbstractHandler {
        private InventoryConfiguration currentConfiguration;
        private InventoryDestination currentDestination;
        private InventoryFilter currentFilter;
        private List currentOptionalFieldsList;
        private InventoryS3BucketDestination currentS3BucketDestination;
        private InventorySchedule currentSchedule;
        private final ListBucketInventoryConfigurationsResult result;

        public ListBucketInventoryConfigurationsHandler() {
            this.result = new ListBucketInventoryConfigurationsResult();
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public ListBucketInventoryConfigurationsResult getResult() {
        }
    }

    public static class ListBucketMetricsConfigurationsHandler extends AbstractHandler {
        private List andOperandsList;
        private MetricsConfiguration currentConfiguration;
        private MetricsFilter currentFilter;
        private String currentTagKey;
        private String currentTagValue;
        private final ListBucketMetricsConfigurationsResult result;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public ListBucketMetricsConfigurationsResult getResult() {
        }
    }

    public static class ListMultipartUploadsHandler extends AbstractHandler {
        private MultipartUpload currentMultipartUpload;
        private Owner currentOwner;
        private final MultipartUploadListing result;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
            if(this.in(new String[]{"ListMultipartUploadsResult"})) {
                if(s1.equals("Bucket")) {
                    String s3 = this.getText();
                    this.result.setBucketName(s3);
                    return;
                }
                if(s1.equals("KeyMarker")) {
                    String s4 = XmlResponsesSaxParser.access$100(this.getText());
                    this.result.setKeyMarker(s4);
                    return;
                }
                if(s1.equals("Delimiter")) {
                    String s5 = XmlResponsesSaxParser.access$100(this.getText());
                    this.result.setDelimiter(s5);
                    return;
                }
                if(s1.equals("Prefix")) {
                    String s6 = XmlResponsesSaxParser.access$100(this.getText());
                    this.result.setPrefix(s6);
                    return;
                }
                if(s1.equals("UploadIdMarker")) {
                    String s7 = XmlResponsesSaxParser.access$100(this.getText());
                    this.result.setUploadIdMarker(s7);
                    return;
                }
                if(s1.equals("NextKeyMarker")) {
                    String s8 = XmlResponsesSaxParser.access$100(this.getText());
                    this.result.setNextKeyMarker(s8);
                    return;
                }
                if(s1.equals("NextUploadIdMarker")) {
                    String s9 = XmlResponsesSaxParser.access$100(this.getText());
                    this.result.setNextUploadIdMarker(s9);
                    return;
                }
                if(s1.equals("MaxUploads")) {
                    int v = Integer.parseInt(this.getText());
                    this.result.setMaxUploads(v);
                    return;
                }
                if(s1.equals("EncodingType")) {
                    String s10 = XmlResponsesSaxParser.access$100(this.getText());
                    this.result.setEncodingType(s10);
                    return;
                }
                if(s1.equals("IsTruncated")) {
                    boolean z = Boolean.parseBoolean(this.getText());
                    this.result.setTruncated(z);
                    return;
                }
                if(s1.equals("Upload")) {
                    this.result.getMultipartUploads().add(this.currentMultipartUpload);
                    this.currentMultipartUpload = null;
                    return;
                }
            }
            else if(this.in(new String[]{"ListMultipartUploadsResult", "CommonPrefixes"})) {
                if(s1.equals("Prefix")) {
                    this.result.getCommonPrefixes().add(this.getText());
                    return;
                }
            }
            else if(this.in(new String[]{"ListMultipartUploadsResult", "Upload"})) {
                if(s1.equals("Key")) {
                    this.currentMultipartUpload.setKey(this.getText());
                    return;
                }
                if(s1.equals("UploadId")) {
                    this.currentMultipartUpload.setUploadId(this.getText());
                    return;
                }
                if(s1.equals("Owner")) {
                    this.currentMultipartUpload.setOwner(this.currentOwner);
                    this.currentOwner = null;
                    return;
                }
                if(s1.equals("Initiator")) {
                    this.currentMultipartUpload.setInitiator(this.currentOwner);
                    this.currentOwner = null;
                    return;
                }
                if(s1.equals("StorageClass")) {
                    this.currentMultipartUpload.setStorageClass(this.getText());
                    return;
                }
                if(s1.equals("Initiated")) {
                    this.currentMultipartUpload.setInitiated(ServiceUtils.parseIso8601Date(this.getText()));
                    return;
                }
            }
            else if((this.in(new String[]{"ListMultipartUploadsResult", "Upload", "Owner"})) || (this.in(new String[]{"ListMultipartUploadsResult", "Upload", "Initiator"}))) {
                if(s1.equals("ID")) {
                    this.currentOwner.setId(XmlResponsesSaxParser.access$100(this.getText()));
                    return;
                }
                if(s1.equals("DisplayName")) {
                    this.currentOwner.setDisplayName(XmlResponsesSaxParser.access$100(this.getText()));
                }
            }
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
            if(this.in(new String[]{"ListMultipartUploadsResult"})) {
                if(s1.equals("Upload")) {
                    this.currentMultipartUpload = new MultipartUpload();
                    return;
                }
            }
            else if((this.in(new String[]{"ListMultipartUploadsResult", "Upload"})) && ((s1.equals("Owner")) || (s1.equals("Initiator")))) {
                this.currentOwner = new Owner();
            }
        }

        public MultipartUploadListing getListMultipartUploadsResult() {
        }
    }

    public static class ListObjectsV2Handler extends AbstractHandler {
        private S3ObjectSummary currentObject;
        private Owner currentOwner;
        private String lastKey;
        private final ListObjectsV2Result result;
        private final boolean shouldSDKDecodeResponse;

        public ListObjectsV2Handler(boolean z) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public ListObjectsV2Result getResult() {
        }
    }

    public static class ListPartsHandler extends AbstractHandler {
        private Owner currentOwner;
        private PartSummary currentPart;
        private final PartListing result;

        public ListPartsHandler() {
            this.result = new PartListing();
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
            if(this.in(new String[]{"ListPartsResult"})) {
                if(s1.equals("Part")) {
                    this.currentPart = new PartSummary();
                    return;
                }
                if((s1.equals("Owner")) || (s1.equals("Initiator"))) {
                    this.currentOwner = new Owner();
                }
            }
        }

        public PartListing getListPartsResult() {
        }

        private Integer parseInteger(String s) {
        }
    }

    public static class ListVersionsHandler extends AbstractHandler {
        private Owner currentOwner;
        private S3VersionSummary currentVersionSummary;
        private final boolean shouldSDKDecodeResponse;
        private final VersionListing versionListing;

        public ListVersionsHandler(boolean z) {
            this.versionListing = new VersionListing();
            this.shouldSDKDecodeResponse = z;
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public VersionListing getListing() {
        }
    }

    public static class RequestPaymentConfigurationHandler extends AbstractHandler {
        private String payer;

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doEndElement(String s, String s1, String s2) {
        }

        @Override  // com.amazonaws.services.s3.model.transform.AbstractHandler
        protected void doStartElement(String s, String s1, String s2, Attributes attributes0) {
        }

        public RequestPaymentConfiguration getConfiguration() {
        }
    }

    private static final Log log;
    private final boolean sanitizeXmlDocument;
    private XMLReader xr;

    static {
    }

    static Log access$000() {
    }

    static String access$100(String s) {
    }

    static String access$200(String s, boolean z) {
    }

    static int access$300(String s) {
    }

    static long access$400(String s) {
    }

    private static String checkForEmptyString(String s) {
    }

    private static String decodeIfSpecified(String s, boolean z) {
    }

    private static String findAttributeValue(String s, Attributes attributes0) {
    }

    public BucketAccelerateConfigurationHandler parseAccelerateConfigurationResponse(InputStream inputStream0) throws IOException {
    }

    public AccessControlListHandler parseAccessControlListResponse(InputStream inputStream0) throws IOException {
    }

    public BucketCrossOriginConfigurationHandler parseBucketCrossOriginConfigurationResponse(InputStream inputStream0) throws IOException {
    }

    public BucketLifecycleConfigurationHandler parseBucketLifecycleConfigurationResponse(InputStream inputStream0) throws IOException {
    }

    public ListBucketInventoryConfigurationsHandler parseBucketListInventoryConfigurationsResponse(InputStream inputStream0) throws IOException {
    }

    public String parseBucketLocationResponse(InputStream inputStream0) throws IOException {
        BucketLocationHandler xmlResponsesSaxParser$BucketLocationHandler0 = new BucketLocationHandler();
        this.parseXmlInputStream(xmlResponsesSaxParser$BucketLocationHandler0, inputStream0);
        return xmlResponsesSaxParser$BucketLocationHandler0.getLocation();
    }

    public CompleteMultipartUploadHandler parseCompleteMultipartUploadResponse(InputStream inputStream0) throws IOException {
    }

    public CopyObjectResultHandler parseCopyObjectResponse(InputStream inputStream0) throws IOException {
    }

    public DeleteObjectsHandler parseDeletedObjectsResult(InputStream inputStream0) throws IOException {
    }

    public GetBucketAnalyticsConfigurationHandler parseGetBucketAnalyticsConfigurationResponse(InputStream inputStream0) throws IOException {
        GetBucketAnalyticsConfigurationHandler xmlResponsesSaxParser$GetBucketAnalyticsConfigurationHandler0 = new GetBucketAnalyticsConfigurationHandler();
        this.parseXmlInputStream(xmlResponsesSaxParser$GetBucketAnalyticsConfigurationHandler0, inputStream0);
        return xmlResponsesSaxParser$GetBucketAnalyticsConfigurationHandler0;
    }

    public GetBucketInventoryConfigurationHandler parseGetBucketInventoryConfigurationResponse(InputStream inputStream0) throws IOException {
    }

    public GetBucketMetricsConfigurationHandler parseGetBucketMetricsConfigurationResponse(InputStream inputStream0) throws IOException {
    }

    public InitiateMultipartUploadHandler parseInitiateMultipartUploadResponse(InputStream inputStream0) throws IOException {
        InitiateMultipartUploadHandler xmlResponsesSaxParser$InitiateMultipartUploadHandler0 = new InitiateMultipartUploadHandler();
        this.parseXmlInputStream(xmlResponsesSaxParser$InitiateMultipartUploadHandler0, inputStream0);
        return xmlResponsesSaxParser$InitiateMultipartUploadHandler0;
    }

    private static int parseInt(String s) {
        try {
            return Integer.parseInt(s);
        }
        catch(NumberFormatException numberFormatException0) {
            XmlResponsesSaxParser.log.error("Unable to parse integer value \'" + s + "\'", numberFormatException0);
            return -1;
        }
    }

    public ListBucketAnalyticsConfigurationHandler parseListBucketAnalyticsConfigurationResponse(InputStream inputStream0) throws IOException {
    }

    public ListBucketMetricsConfigurationsHandler parseListBucketMetricsConfigurationsResponse(InputStream inputStream0) throws IOException {
    }

    public ListBucketHandler parseListBucketObjectsResponse(InputStream inputStream0, boolean z) throws IOException {
        ListBucketHandler xmlResponsesSaxParser$ListBucketHandler0 = new ListBucketHandler(z);
        this.parseXmlInputStream(xmlResponsesSaxParser$ListBucketHandler0, this.sanitizeXmlDocument(xmlResponsesSaxParser$ListBucketHandler0, inputStream0));
        return xmlResponsesSaxParser$ListBucketHandler0;
    }

    public ListMultipartUploadsHandler parseListMultipartUploadsResponse(InputStream inputStream0) throws IOException {
    }

    public ListAllMyBucketsHandler parseListMyBucketsResponse(InputStream inputStream0) throws IOException {
    }

    public ListObjectsV2Handler parseListObjectsV2Response(InputStream inputStream0, boolean z) throws IOException {
    }

    public ListPartsHandler parseListPartsResponse(InputStream inputStream0) throws IOException {
    }

    public ListVersionsHandler parseListVersionsResponse(InputStream inputStream0, boolean z) throws IOException {
    }

    public BucketLoggingConfigurationHandler parseLoggingStatusResponse(InputStream inputStream0) throws IOException {
    }

    private static long parseLong(String s) {
        try {
            return Long.parseLong(s);
        }
        catch(NumberFormatException numberFormatException0) {
            XmlResponsesSaxParser.log.error("Unable to parse long value \'" + s + "\'", numberFormatException0);
            return -1L;
        }
    }

    public GetObjectTaggingHandler parseObjectTaggingResponse(InputStream inputStream0) throws IOException {
    }

    public BucketReplicationConfigurationHandler parseReplicationConfigurationResponse(InputStream inputStream0) throws IOException {
    }

    public RequestPaymentConfigurationHandler parseRequestPaymentConfigurationResponse(InputStream inputStream0) throws IOException {
    }

    public BucketTaggingConfigurationHandler parseTaggingConfigurationResponse(InputStream inputStream0) throws IOException {
    }

    public BucketVersioningConfigurationHandler parseVersioningConfigurationResponse(InputStream inputStream0) throws IOException {
    }

    public BucketWebsiteConfigurationHandler parseWebsiteConfigurationResponse(InputStream inputStream0) throws IOException {
    }

    protected void parseXmlInputStream(DefaultHandler defaultHandler0, InputStream inputStream0) throws IOException {
    }

    protected InputStream sanitizeXmlDocument(DefaultHandler defaultHandler0, InputStream inputStream0) throws IOException {
        if(XmlResponsesSaxParser.log.isDebugEnabled()) {
            XmlResponsesSaxParser.log.debug("Sanitizing XML document destined for handler " + defaultHandler0.getClass());
        }
        try {
            StringBuilder stringBuilder0 = new StringBuilder();
            BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0, "UTF-8"));
            char[] arr_c = new char[0x2000];
            while(true) {
                int v = bufferedReader0.read(arr_c);
                if(v == -1) {
                    break;
                }
                stringBuilder0.append(arr_c, 0, v);
            }
            bufferedReader0.close();
            return new ByteArrayInputStream(stringBuilder0.toString().replaceAll("\r", "&#013;").getBytes(StringUtils.UTF8));
        }
        catch(IOException iOException0) {
            throw iOException0;
        }
        catch(Throwable throwable0) {
            try {
                inputStream0.close();
            }
            catch(IOException iOException1) {
                if(XmlResponsesSaxParser.log.isErrorEnabled()) {
                    XmlResponsesSaxParser.log.error("Unable to close response InputStream after failure sanitizing XML document", iOException1);
                }
            }
            throw new AmazonClientException("Failed to sanitize XML document destined for handler " + defaultHandler0.getClass(), throwable0);
        }
    }
}

