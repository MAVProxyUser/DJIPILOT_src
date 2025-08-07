package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BucketNotificationConfiguration implements Serializable {
    public static class TopicConfiguration extends com.amazonaws.services.s3.model.TopicConfiguration {
        public TopicConfiguration(String s, String s1) {
        }

        public String getEvent() {
        }

        public String getTopic() {
        }

        @Override
        public String toString() {
        }
    }

    private Map configurations;

    public BucketNotificationConfiguration() {
        this.configurations = null;
        this.configurations = new HashMap();
    }

    public BucketNotificationConfiguration(String s, NotificationConfiguration notificationConfiguration0) {
        this.configurations = null;
        this.configurations = new HashMap();
        this.addConfiguration(s, notificationConfiguration0);
    }

    public BucketNotificationConfiguration(Collection collection0) {
    }

    public BucketNotificationConfiguration addConfiguration(String s, NotificationConfiguration notificationConfiguration0) {
    }

    public NotificationConfiguration getConfigurationByName(String s) {
        return (NotificationConfiguration)this.configurations.get(s);
    }

    public Map getConfigurations() {
    }

    public List getTopicConfigurations() {
    }

    public NotificationConfiguration removeConfiguration(String s) {
    }

    public void setConfigurations(Map map0) {
    }

    public void setTopicConfigurations(Collection collection0) {
    }

    @Override
    public String toString() {
    }

    public BucketNotificationConfiguration withNotificationConfiguration(Map map0) {
    }

    public BucketNotificationConfiguration withTopicConfigurations(TopicConfiguration[] arr_bucketNotificationConfiguration$TopicConfiguration) {
    }
}

