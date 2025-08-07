package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.EnumSet;

public class TopicConfiguration extends NotificationConfiguration implements Serializable {
    private String topicARN;

    public TopicConfiguration() {
    }

    public TopicConfiguration(String s, EnumSet enumSet0) {
        super(enumSet0);
        this.topicARN = s;
    }

    public TopicConfiguration(String s, String[] arr_s) {
    }

    public String getTopicARN() {
        return this.topicARN;
    }

    public void setTopicARN(String s) {
    }

    public TopicConfiguration withTopicARN(String s) {
    }
}

