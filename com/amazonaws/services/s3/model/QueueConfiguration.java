package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.EnumSet;

public class QueueConfiguration extends NotificationConfiguration implements Serializable {
    private String queueARN;

    public QueueConfiguration() {
    }

    public QueueConfiguration(String s, EnumSet enumSet0) {
        super(enumSet0);
        this.queueARN = s;
    }

    public QueueConfiguration(String s, String[] arr_s) {
        super(arr_s);
        this.queueARN = s;
    }

    public String getQueueARN() {
    }

    public void setQueueARN(String s) {
        this.queueARN = s;
    }

    public QueueConfiguration withQueueARN(String s) {
    }
}

