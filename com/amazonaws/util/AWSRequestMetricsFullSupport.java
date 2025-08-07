package com.amazonaws.util;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.MetricType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AWSRequestMetricsFullSupport extends AWSRequestMetrics {
    private static final Object COMMA_SEPARATOR;
    private static final Object KEY_VALUE_SEPARATOR;
    private static final Log LATENCY_LOGGER;
    private final Map eventsBeingProfiled;
    private final Map properties;

    static {
        AWSRequestMetricsFullSupport.LATENCY_LOGGER = LogFactory.getLog("com.amazonaws.latency");
        AWSRequestMetricsFullSupport.KEY_VALUE_SEPARATOR = "=";
        AWSRequestMetricsFullSupport.COMMA_SEPARATOR = ", ";
    }

    @Override  // com.amazonaws.util.AWSRequestMetrics
    public void addProperty(MetricType metricType0, Object object0) {
    }

    @Override  // com.amazonaws.util.AWSRequestMetrics
    public void addProperty(String s, Object object0) {
        List list0 = (List)this.properties.get(s);
        if(list0 == null) {
            list0 = new ArrayList();
            this.properties.put(s, list0);
        }
        list0.add(object0);
    }

    @Override  // com.amazonaws.util.AWSRequestMetrics
    public void endEvent(MetricType metricType0) {
    }

    @Override  // com.amazonaws.util.AWSRequestMetrics
    public void endEvent(String s) {
    }

    @Override  // com.amazonaws.util.AWSRequestMetrics
    public List getProperty(MetricType metricType0) {
    }

    @Override  // com.amazonaws.util.AWSRequestMetrics
    public List getProperty(String s) {
        return (List)this.properties.get(s);
    }

    @Override  // com.amazonaws.util.AWSRequestMetrics
    public void incrementCounter(MetricType metricType0) {
    }

    @Override  // com.amazonaws.util.AWSRequestMetrics
    public void incrementCounter(String s) {
    }

    @Override  // com.amazonaws.util.AWSRequestMetrics
    public final boolean isEnabled() {
        return true;
    }

    private void keyValueFormat(Object object0, Object object1, StringBuilder stringBuilder0) {
    }

    @Override  // com.amazonaws.util.AWSRequestMetrics
    public void log() {
    }

    @Override  // com.amazonaws.util.AWSRequestMetrics
    public void setCounter(MetricType metricType0, long v) {
    }

    @Override  // com.amazonaws.util.AWSRequestMetrics
    public void setCounter(String s, long v) {
    }

    @Override  // com.amazonaws.util.AWSRequestMetrics
    public void startEvent(MetricType metricType0) {
    }

    @Override  // com.amazonaws.util.AWSRequestMetrics
    public void startEvent(String s) {
    }
}

