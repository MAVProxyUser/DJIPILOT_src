package com.amazonaws.services.s3.model.transform;

import com.amazonaws.services.s3.internal.DeleteObjectsResponse;
import com.amazonaws.services.s3.model.AccessControlList;
import com.amazonaws.services.s3.model.BucketAccelerateConfiguration;
import com.amazonaws.services.s3.model.BucketCrossOriginConfiguration;
import com.amazonaws.services.s3.model.BucketLifecycleConfiguration;
import com.amazonaws.services.s3.model.BucketLoggingConfiguration;
import com.amazonaws.services.s3.model.BucketReplicationConfiguration;
import com.amazonaws.services.s3.model.BucketTaggingConfiguration;
import com.amazonaws.services.s3.model.BucketVersioningConfiguration;
import com.amazonaws.services.s3.model.BucketWebsiteConfiguration;
import com.amazonaws.services.s3.model.DeleteBucketAnalyticsConfigurationResult;
import com.amazonaws.services.s3.model.DeleteBucketInventoryConfigurationResult;
import com.amazonaws.services.s3.model.DeleteBucketMetricsConfigurationResult;
import com.amazonaws.services.s3.model.DeleteObjectTaggingResult;
import com.amazonaws.services.s3.model.GetBucketAnalyticsConfigurationResult;
import com.amazonaws.services.s3.model.GetBucketInventoryConfigurationResult;
import com.amazonaws.services.s3.model.GetBucketMetricsConfigurationResult;
import com.amazonaws.services.s3.model.GetObjectTaggingResult;
import com.amazonaws.services.s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.s3.model.ListBucketAnalyticsConfigurationsResult;
import com.amazonaws.services.s3.model.ListBucketInventoryConfigurationsResult;
import com.amazonaws.services.s3.model.ListBucketMetricsConfigurationsResult;
import com.amazonaws.services.s3.model.ListObjectsV2Result;
import com.amazonaws.services.s3.model.MultipartUploadListing;
import com.amazonaws.services.s3.model.ObjectListing;
import com.amazonaws.services.s3.model.Owner;
import com.amazonaws.services.s3.model.PartListing;
import com.amazonaws.services.s3.model.RequestPaymentConfiguration;
import com.amazonaws.services.s3.model.SetBucketAnalyticsConfigurationResult;
import com.amazonaws.services.s3.model.SetBucketInventoryConfigurationResult;
import com.amazonaws.services.s3.model.SetBucketMetricsConfigurationResult;
import com.amazonaws.services.s3.model.SetObjectTaggingResult;
import com.amazonaws.services.s3.model.VersionListing;
import com.amazonaws.transform.Unmarshaller;
import java.io.InputStream;
import java.util.List;

public class Unmarshallers {
    public static final class AccessControlListUnmarshaller implements Unmarshaller {
        public AccessControlList unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class BucketAccelerateConfigurationUnmarshaller implements Unmarshaller {
        public BucketAccelerateConfiguration unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class BucketCrossOriginConfigurationUnmarshaller implements Unmarshaller {
        public BucketCrossOriginConfiguration unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
            return this.unmarshall(((InputStream)object0));
        }
    }

    public static final class BucketLifecycleConfigurationUnmarshaller implements Unmarshaller {
        public BucketLifecycleConfiguration unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class BucketLocationUnmarshaller implements Unmarshaller {
        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }

        public String unmarshall(InputStream inputStream0) throws Exception {
        }
    }

    public static final class BucketLoggingConfigurationnmarshaller implements Unmarshaller {
        public BucketLoggingConfiguration unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class BucketReplicationConfigurationUnmarshaller implements Unmarshaller {
        public BucketReplicationConfiguration unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class BucketTaggingConfigurationUnmarshaller implements Unmarshaller {
        public BucketTaggingConfiguration unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class BucketVersioningConfigurationUnmarshaller implements Unmarshaller {
        public BucketVersioningConfiguration unmarshall(InputStream inputStream0) throws Exception {
            return new XmlResponsesSaxParser().parseVersioningConfigurationResponse(inputStream0).getConfiguration();
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
            return this.unmarshall(((InputStream)object0));
        }
    }

    public static final class BucketWebsiteConfigurationUnmarshaller implements Unmarshaller {
        public BucketWebsiteConfiguration unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class CompleteMultipartUploadResultUnmarshaller implements Unmarshaller {
        public CompleteMultipartUploadHandler unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
            return this.unmarshall(((InputStream)object0));
        }
    }

    public static final class CopyObjectUnmarshaller implements Unmarshaller {
        public CopyObjectResultHandler unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class DeleteBucketAnalyticsConfigurationUnmarshaller implements Unmarshaller {
        public DeleteBucketAnalyticsConfigurationResult unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class DeleteBucketInventoryConfigurationUnmarshaller implements Unmarshaller {
        public DeleteBucketInventoryConfigurationResult unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
            return this.unmarshall(((InputStream)object0));
        }
    }

    public static final class DeleteBucketMetricsConfigurationUnmarshaller implements Unmarshaller {
        public DeleteBucketMetricsConfigurationResult unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class DeleteObjectTaggingResponseUnmarshaller implements Unmarshaller {
        public DeleteObjectTaggingResult unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class DeleteObjectsResultUnmarshaller implements Unmarshaller {
        public DeleteObjectsResponse unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class GetBucketAnalyticsConfigurationUnmarshaller implements Unmarshaller {
        public GetBucketAnalyticsConfigurationResult unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class GetBucketInventoryConfigurationUnmarshaller implements Unmarshaller {
        public GetBucketInventoryConfigurationResult unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class GetBucketMetricsConfigurationUnmarshaller implements Unmarshaller {
        public GetBucketMetricsConfigurationResult unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class GetObjectTaggingResponseUnmarshaller implements Unmarshaller {
        public GetObjectTaggingResult unmarshall(InputStream inputStream0) throws Exception {
            return new XmlResponsesSaxParser().parseObjectTaggingResponse(inputStream0).getResult();
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class InitiateMultipartUploadResultUnmarshaller implements Unmarshaller {
        public InitiateMultipartUploadResult unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class InputStreamUnmarshaller implements Unmarshaller {
        public InputStream unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class ListBucketAnalyticsConfigurationUnmarshaller implements Unmarshaller {
        public ListBucketAnalyticsConfigurationsResult unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class ListBucketInventoryConfigurationsUnmarshaller implements Unmarshaller {
        public ListBucketInventoryConfigurationsResult unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class ListBucketMetricsConfigurationsUnmarshaller implements Unmarshaller {
        public ListBucketMetricsConfigurationsResult unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class ListBucketsOwnerUnmarshaller implements Unmarshaller {
        public Owner unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class ListBucketsUnmarshaller implements Unmarshaller {
        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
            return this.unmarshall(((InputStream)object0));
        }

        public List unmarshall(InputStream inputStream0) throws Exception {
        }
    }

    public static final class ListMultipartUploadsResultUnmarshaller implements Unmarshaller {
        public MultipartUploadListing unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class ListObjectsUnmarshaller implements Unmarshaller {
        private final boolean shouldSDKDecodeResponse;

        public ListObjectsUnmarshaller(boolean z) {
        }

        public ObjectListing unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
            return this.unmarshall(((InputStream)object0));
        }
    }

    public static final class ListObjectsV2Unmarshaller implements Unmarshaller {
        private final boolean shouldSDKDecodeResponse;

        public ListObjectsV2Unmarshaller(boolean z) {
        }

        public ListObjectsV2Result unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class ListPartsResultUnmarshaller implements Unmarshaller {
        public PartListing unmarshall(InputStream inputStream0) throws Exception {
            return new XmlResponsesSaxParser().parseListPartsResponse(inputStream0).getListPartsResult();
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class RequestPaymentConfigurationUnmarshaller implements Unmarshaller {
        public RequestPaymentConfiguration unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class SetBucketAnalyticsConfigurationUnmarshaller implements Unmarshaller {
        public SetBucketAnalyticsConfigurationResult unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class SetBucketInventoryConfigurationUnmarshaller implements Unmarshaller {
        public SetBucketInventoryConfigurationResult unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class SetBucketMetricsConfigurationUnmarshaller implements Unmarshaller {
        public SetBucketMetricsConfigurationResult unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class SetObjectTaggingResponseUnmarshaller implements Unmarshaller {
        public SetObjectTaggingResult unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

    public static final class VersionListUnmarshaller implements Unmarshaller {
        private final boolean shouldSDKDecodeResponse;

        public VersionListUnmarshaller(boolean z) {
        }

        public VersionListing unmarshall(InputStream inputStream0) throws Exception {
        }

        @Override  // com.amazonaws.transform.Unmarshaller
        public Object unmarshall(Object object0) throws Exception {
        }
    }

}

