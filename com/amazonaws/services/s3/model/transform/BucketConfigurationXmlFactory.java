package com.amazonaws.services.s3.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.s3.internal.XmlWriter;
import com.amazonaws.services.s3.model.BucketAccelerateConfiguration;
import com.amazonaws.services.s3.model.BucketCrossOriginConfiguration;
import com.amazonaws.services.s3.model.BucketLifecycleConfiguration.Rule;
import com.amazonaws.services.s3.model.BucketLifecycleConfiguration;
import com.amazonaws.services.s3.model.BucketLoggingConfiguration;
import com.amazonaws.services.s3.model.BucketNotificationConfiguration.TopicConfiguration;
import com.amazonaws.services.s3.model.BucketNotificationConfiguration;
import com.amazonaws.services.s3.model.BucketReplicationConfiguration;
import com.amazonaws.services.s3.model.BucketTaggingConfiguration;
import com.amazonaws.services.s3.model.BucketVersioningConfiguration;
import com.amazonaws.services.s3.model.BucketWebsiteConfiguration;
import com.amazonaws.services.s3.model.CORSRule;
import com.amazonaws.services.s3.model.CloudFunctionConfiguration;
import com.amazonaws.services.s3.model.Filter;
import com.amazonaws.services.s3.model.LambdaConfiguration;
import com.amazonaws.services.s3.model.NotificationConfiguration;
import com.amazonaws.services.s3.model.QueueConfiguration;
import com.amazonaws.services.s3.model.ReplicationDestinationConfig;
import com.amazonaws.services.s3.model.ReplicationRule;
import com.amazonaws.services.s3.model.RoutingRule;
import com.amazonaws.services.s3.model.S3KeyFilter;
import com.amazonaws.services.s3.model.Tag;
import com.amazonaws.services.s3.model.TagSet;
import com.amazonaws.services.s3.model.analytics.AnalyticsAndOperator;
import com.amazonaws.services.s3.model.analytics.AnalyticsConfiguration;
import com.amazonaws.services.s3.model.analytics.AnalyticsExportDestination;
import com.amazonaws.services.s3.model.analytics.AnalyticsFilter;
import com.amazonaws.services.s3.model.analytics.AnalyticsFilterPredicate;
import com.amazonaws.services.s3.model.analytics.AnalyticsPredicateVisitor;
import com.amazonaws.services.s3.model.analytics.AnalyticsPrefixPredicate;
import com.amazonaws.services.s3.model.analytics.AnalyticsS3BucketDestination;
import com.amazonaws.services.s3.model.analytics.AnalyticsTagPredicate;
import com.amazonaws.services.s3.model.analytics.StorageClassAnalysis;
import com.amazonaws.services.s3.model.inventory.InventoryConfiguration;
import com.amazonaws.services.s3.model.inventory.InventoryDestination;
import com.amazonaws.services.s3.model.inventory.InventoryFilter;
import com.amazonaws.services.s3.model.inventory.InventoryFilterPredicate;
import com.amazonaws.services.s3.model.inventory.InventorySchedule;
import com.amazonaws.services.s3.model.lifecycle.LifecycleAndOperator;
import com.amazonaws.services.s3.model.lifecycle.LifecycleFilter;
import com.amazonaws.services.s3.model.lifecycle.LifecycleFilterPredicate;
import com.amazonaws.services.s3.model.lifecycle.LifecyclePredicateVisitor;
import com.amazonaws.services.s3.model.lifecycle.LifecyclePrefixPredicate;
import com.amazonaws.services.s3.model.lifecycle.LifecycleTagPredicate;
import com.amazonaws.services.s3.model.metrics.MetricsAndOperator;
import com.amazonaws.services.s3.model.metrics.MetricsConfiguration;
import com.amazonaws.services.s3.model.metrics.MetricsFilter;
import com.amazonaws.services.s3.model.metrics.MetricsFilterPredicate;
import com.amazonaws.services.s3.model.metrics.MetricsPredicateVisitor;
import com.amazonaws.services.s3.model.metrics.MetricsPrefixPredicate;
import com.amazonaws.services.s3.model.metrics.MetricsTagPredicate;
import java.util.Collection;
import java.util.List;
import java.util.Map.Entry;

public class BucketConfigurationXmlFactory {
    class AnalyticsPredicateVisitorImpl implements AnalyticsPredicateVisitor {
        private final XmlWriter xml;

        public AnalyticsPredicateVisitorImpl(BucketConfigurationXmlFactory bucketConfigurationXmlFactory0, XmlWriter xmlWriter0) {
        }

        @Override  // com.amazonaws.services.s3.model.analytics.AnalyticsPredicateVisitor
        public void visit(AnalyticsAndOperator analyticsAndOperator0) {
        }

        @Override  // com.amazonaws.services.s3.model.analytics.AnalyticsPredicateVisitor
        public void visit(AnalyticsPrefixPredicate analyticsPrefixPredicate0) {
        }

        @Override  // com.amazonaws.services.s3.model.analytics.AnalyticsPredicateVisitor
        public void visit(AnalyticsTagPredicate analyticsTagPredicate0) {
        }
    }

    class LifecyclePredicateVisitorImpl implements LifecyclePredicateVisitor {
        private final XmlWriter xml;

        public LifecyclePredicateVisitorImpl(BucketConfigurationXmlFactory bucketConfigurationXmlFactory0, XmlWriter xmlWriter0) {
        }

        @Override  // com.amazonaws.services.s3.model.lifecycle.LifecyclePredicateVisitor
        public void visit(LifecycleAndOperator lifecycleAndOperator0) {
        }

        @Override  // com.amazonaws.services.s3.model.lifecycle.LifecyclePredicateVisitor
        public void visit(LifecyclePrefixPredicate lifecyclePrefixPredicate0) {
        }

        @Override  // com.amazonaws.services.s3.model.lifecycle.LifecyclePredicateVisitor
        public void visit(LifecycleTagPredicate lifecycleTagPredicate0) {
        }
    }

    class MetricsPredicateVisitorImpl implements MetricsPredicateVisitor {
        private final XmlWriter xml;

        public MetricsPredicateVisitorImpl(BucketConfigurationXmlFactory bucketConfigurationXmlFactory0, XmlWriter xmlWriter0) {
        }

        @Override  // com.amazonaws.services.s3.model.metrics.MetricsPredicateVisitor
        public void visit(MetricsAndOperator metricsAndOperator0) {
        }

        @Override  // com.amazonaws.services.s3.model.metrics.MetricsPredicateVisitor
        public void visit(MetricsPrefixPredicate metricsPrefixPredicate0) {
        }

        @Override  // com.amazonaws.services.s3.model.metrics.MetricsPredicateVisitor
        public void visit(MetricsTagPredicate metricsTagPredicate0) {
        }
    }

    static void access$000(BucketConfigurationXmlFactory bucketConfigurationXmlFactory0, XmlWriter xmlWriter0, String s) {
    }

    static void access$100(BucketConfigurationXmlFactory bucketConfigurationXmlFactory0, XmlWriter xmlWriter0, Tag tag0) {
    }

    private void addEventsAndFilterCriteria(XmlWriter xmlWriter0, NotificationConfiguration notificationConfiguration0) {
    }

    private void addInventoryOptionalFields(XmlWriter xmlWriter0, List list0) {
    }

    private void addInventorySchedule(XmlWriter xmlWriter0, InventorySchedule inventorySchedule0) {
    }

    private void addNoncurrentTransitions(XmlWriter xmlWriter0, List list0) {
    }

    private void addParameterIfNotNull(XmlWriter xmlWriter0, String s, String s1) {
        if(s1 != null) {
            xmlWriter0.start(s).value(s1).end();
        }
    }

    private void addTransitions(XmlWriter xmlWriter0, List list0) {
    }

    public byte[] convertToXmlByteArray(BucketAccelerateConfiguration bucketAccelerateConfiguration0) {
        XmlWriter xmlWriter0 = new XmlWriter();
        xmlWriter0.start("AccelerateConfiguration", "xmlns", "http://s3.amazonaws.com/doc/2006-03-01/");
        xmlWriter0.start("Status").value(bucketAccelerateConfiguration0.getStatus()).end();
        xmlWriter0.end();
        return xmlWriter0.getBytes();
    }

    public byte[] convertToXmlByteArray(BucketCrossOriginConfiguration bucketCrossOriginConfiguration0) throws AmazonClientException {
    }

    public byte[] convertToXmlByteArray(BucketLifecycleConfiguration bucketLifecycleConfiguration0) throws AmazonClientException {
    }

    public byte[] convertToXmlByteArray(BucketLoggingConfiguration bucketLoggingConfiguration0) {
    }

    public byte[] convertToXmlByteArray(BucketNotificationConfiguration bucketNotificationConfiguration0) {
        XmlWriter xmlWriter0 = new XmlWriter();
        xmlWriter0.start("NotificationConfiguration", "xmlns", "http://s3.amazonaws.com/doc/2006-03-01/");
        for(Object object0: bucketNotificationConfiguration0.getConfigurations().entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            NotificationConfiguration notificationConfiguration0 = (NotificationConfiguration)((Map.Entry)object0).getValue();
            if((notificationConfiguration0 instanceof TopicConfiguration)) {
                xmlWriter0.start("TopicConfiguration");
                xmlWriter0.start("Id").value(s).end();
                xmlWriter0.start("Topic").value(((TopicConfiguration)notificationConfiguration0).getTopicARN()).end();
                this.addEventsAndFilterCriteria(xmlWriter0, notificationConfiguration0);
                xmlWriter0.end();
                continue;
            }
            if((notificationConfiguration0 instanceof QueueConfiguration)) {
                xmlWriter0.start("QueueConfiguration");
                xmlWriter0.start("Id").value(s).end();
                xmlWriter0.start("Queue").value(((QueueConfiguration)notificationConfiguration0).getQueueARN()).end();
                this.addEventsAndFilterCriteria(xmlWriter0, notificationConfiguration0);
                xmlWriter0.end();
                continue;
            }
            if((notificationConfiguration0 instanceof CloudFunctionConfiguration)) {
                xmlWriter0.start("CloudFunctionConfiguration");
                xmlWriter0.start("Id").value(s).end();
                xmlWriter0.start("InvocationRole").value(((CloudFunctionConfiguration)notificationConfiguration0).getInvocationRoleARN()).end();
                xmlWriter0.start("CloudFunction").value(((CloudFunctionConfiguration)notificationConfiguration0).getCloudFunctionARN()).end();
                this.addEventsAndFilterCriteria(xmlWriter0, notificationConfiguration0);
                xmlWriter0.end();
                continue;
            }
            if(!(notificationConfiguration0 instanceof LambdaConfiguration)) {
                continue;
            }
            xmlWriter0.start("CloudFunctionConfiguration");
            xmlWriter0.start("Id").value(s).end();
            xmlWriter0.start("CloudFunction").value(((LambdaConfiguration)notificationConfiguration0).getFunctionARN()).end();
            this.addEventsAndFilterCriteria(xmlWriter0, notificationConfiguration0);
            xmlWriter0.end();
        }
        xmlWriter0.end();
        return new byte[0];
    }

    public byte[] convertToXmlByteArray(BucketReplicationConfiguration bucketReplicationConfiguration0) {
        XmlWriter xmlWriter0 = new XmlWriter();
        xmlWriter0.start("ReplicationConfiguration");
        xmlWriter0.start("Role").value(bucketReplicationConfiguration0.getRoleARN()).end();
        for(Object object0: bucketReplicationConfiguration0.getRules().entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            ReplicationRule replicationRule0 = (ReplicationRule)((Map.Entry)object0).getValue();
            xmlWriter0.start("Rule");
            xmlWriter0.start("ID").value(s).end();
            xmlWriter0.start("Prefix").value(replicationRule0.getPrefix()).end();
            xmlWriter0.start("Status").value(replicationRule0.getStatus()).end();
            ReplicationDestinationConfig replicationDestinationConfig0 = replicationRule0.getDestinationConfig();
            xmlWriter0.start("Destination");
            xmlWriter0.start("Bucket").value(replicationDestinationConfig0.getBucketARN()).end();
            if(replicationDestinationConfig0.getStorageClass() != null) {
                xmlWriter0.start("StorageClass").value(replicationDestinationConfig0.getStorageClass()).end();
            }
            xmlWriter0.end();
            xmlWriter0.end();
        }
        xmlWriter0.end();
        return new byte[0];
    }

    public byte[] convertToXmlByteArray(BucketTaggingConfiguration bucketTaggingConfiguration0) throws AmazonClientException {
    }

    public byte[] convertToXmlByteArray(BucketVersioningConfiguration bucketVersioningConfiguration0) {
    }

    public byte[] convertToXmlByteArray(BucketWebsiteConfiguration bucketWebsiteConfiguration0) {
    }

    public byte[] convertToXmlByteArray(AnalyticsConfiguration analyticsConfiguration0) throws AmazonClientException {
        XmlWriter xmlWriter0 = new XmlWriter();
        xmlWriter0.start("AnalyticsConfiguration", "xmlns", "http://s3.amazonaws.com/doc/2006-03-01/");
        this.addParameterIfNotNull(xmlWriter0, "Id", analyticsConfiguration0.getId());
        this.writeAnalyticsFilter(xmlWriter0, analyticsConfiguration0.getFilter());
        this.writeStorageClassAnalysis(xmlWriter0, analyticsConfiguration0.getStorageClassAnalysis());
        xmlWriter0.end();
        return xmlWriter0.getBytes();
    }

    public byte[] convertToXmlByteArray(InventoryConfiguration inventoryConfiguration0) throws AmazonClientException {
    }

    public byte[] convertToXmlByteArray(MetricsConfiguration metricsConfiguration0) throws AmazonClientException {
    }

    private boolean hasCurrentExpirationPolicy(Rule bucketLifecycleConfiguration$Rule0) {
    }

    private boolean hasTags(TagSet tagSet0) {
    }

    private boolean isNullOrEmpty(Collection collection0) {
    }

    private void validateFilter(Filter filter0) {
    }

    private void validateS3KeyFilter(S3KeyFilter s3KeyFilter0) {
    }

    private void writeAnalyticsExportDestination(XmlWriter xmlWriter0, AnalyticsExportDestination analyticsExportDestination0) {
        if(analyticsExportDestination0 == null) {
            return;
        }
        xmlWriter0.start("Destination");
        if(analyticsExportDestination0.getS3BucketDestination() != null) {
            xmlWriter0.start("S3BucketDestination");
            AnalyticsS3BucketDestination analyticsS3BucketDestination0 = analyticsExportDestination0.getS3BucketDestination();
            this.addParameterIfNotNull(xmlWriter0, "Format", analyticsS3BucketDestination0.getFormat());
            this.addParameterIfNotNull(xmlWriter0, "BucketAccountId", analyticsS3BucketDestination0.getBucketAccountId());
            this.addParameterIfNotNull(xmlWriter0, "Bucket", analyticsS3BucketDestination0.getBucketArn());
            this.addParameterIfNotNull(xmlWriter0, "Prefix", analyticsS3BucketDestination0.getPrefix());
            xmlWriter0.end();
        }
        xmlWriter0.end();
    }

    private void writeAnalyticsFilter(XmlWriter xmlWriter0, AnalyticsFilter analyticsFilter0) {
    }

    private void writeAnalyticsFilterPredicate(XmlWriter xmlWriter0, AnalyticsFilterPredicate analyticsFilterPredicate0) {
        if(analyticsFilterPredicate0 == null) {
            return;
        }
        analyticsFilterPredicate0.accept(new AnalyticsPredicateVisitorImpl(this, xmlWriter0));
    }

    private void writeInventoryDestination(XmlWriter xmlWriter0, InventoryDestination inventoryDestination0) {
    }

    private void writeInventoryFilter(XmlWriter xmlWriter0, InventoryFilter inventoryFilter0) {
    }

    private void writeInventoryFilterPredicate(XmlWriter xmlWriter0, InventoryFilterPredicate inventoryFilterPredicate0) {
    }

    private void writeLifecycleFilter(XmlWriter xmlWriter0, LifecycleFilter lifecycleFilter0) {
        if(lifecycleFilter0 == null) {
            return;
        }
        xmlWriter0.start("Filter");
        this.writeLifecycleFilterPredicate(xmlWriter0, lifecycleFilter0.getPredicate());
        xmlWriter0.end();
    }

    private void writeLifecycleFilterPredicate(XmlWriter xmlWriter0, LifecycleFilterPredicate lifecycleFilterPredicate0) {
    }

    private void writeMetricsFilter(XmlWriter xmlWriter0, MetricsFilter metricsFilter0) {
    }

    private void writeMetricsFilterPredicate(XmlWriter xmlWriter0, MetricsFilterPredicate metricsFilterPredicate0) {
    }

    private void writePrefix(XmlWriter xmlWriter0, Rule bucketLifecycleConfiguration$Rule0) {
    }

    private void writePrefix(XmlWriter xmlWriter0, String s) {
    }

    private void writeRule(XmlWriter xmlWriter0, Rule bucketLifecycleConfiguration$Rule0) {
    }

    private void writeRule(XmlWriter xmlWriter0, CORSRule cORSRule0) {
    }

    private void writeRule(XmlWriter xmlWriter0, RoutingRule routingRule0) {
    }

    private void writeRule(XmlWriter xmlWriter0, TagSet tagSet0) {
    }

    private void writeStorageClassAnalysis(XmlWriter xmlWriter0, StorageClassAnalysis storageClassAnalysis0) {
    }

    private void writeTag(XmlWriter xmlWriter0, Tag tag0) {
        if(tag0 == null) {
            return;
        }
        xmlWriter0.start("Tag");
        xmlWriter0.start("Key").value(tag0.getKey()).end();
        xmlWriter0.start("Value").value(tag0.getValue()).end();
        xmlWriter0.end();
    }
}

