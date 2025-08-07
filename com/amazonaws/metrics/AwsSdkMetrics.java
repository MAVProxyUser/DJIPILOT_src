package com.amazonaws.metrics;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.PropertiesCredentials;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.regions.Regions;
import com.amazonaws.util.AWSRequestMetrics.Field;
import com.amazonaws.util.AWSServiceMetrics;
import java.io.IOException;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
// Possible obfuscator helper class
public final class AwsSdkMetrics extends Enum {
    static class MetricRegistry {
        private final Set metricTypes;
        private volatile Set readOnly;

        MetricRegistry() {
            this.metricTypes = new HashSet();
            this.metricTypes.add(Field.ClientExecuteTime);
            this.metricTypes.add(Field.Exception);
            this.metricTypes.add(Field.HttpClientRetryCount);
            this.metricTypes.add(Field.HttpRequestTime);
            this.metricTypes.add(Field.RequestCount);
            this.metricTypes.add(Field.RetryCount);
            this.metricTypes.add(Field.HttpClientSendRequestTime);
            this.metricTypes.add(Field.HttpClientReceiveResponseTime);
            this.metricTypes.add(Field.HttpClientPoolAvailableCount);
            this.metricTypes.add(Field.HttpClientPoolLeasedCount);
            this.metricTypes.add(Field.HttpClientPoolPendingCount);
            this.metricTypes.add(AWSServiceMetrics.HttpClientGetConnectionTime);
            this.syncReadOnly();
        }

        public boolean addMetricType(MetricType metricType0) {
            Set set0 = this.metricTypes;
            synchronized(set0) {
                boolean z = this.metricTypes.add(metricType0);
                if(z) {
                    this.syncReadOnly();
                }
                return z;
            }
        }

        public boolean addMetricTypes(Collection collection0) {
            Set set0 = this.metricTypes;
            synchronized(set0) {
                boolean z = this.metricTypes.addAll(collection0);
                if(z) {
                    this.syncReadOnly();
                }
                return z;
            }
        }

        public Set predefinedMetrics() {
        }

        public boolean removeMetricType(MetricType metricType0) {
        }

        public void setMetricTypes(Collection collection0) {
        }

        private void syncReadOnly() {
        }
    }

    private static final AwsSdkMetrics[] $VALUES;
    public static final String AWS_CREDENTAIL_PROPERTIES_FILE;
    public static final String CLOUDWATCH_REGION;
    private static final boolean DEFAULT_METRICS_ENABLED;
    private static final String DEFAULT_METRIC_COLLECTOR_FACTORY;
    public static final String DEFAULT_METRIC_NAMESPACE;
    public static final String EXCLUDE_MACHINE_METRICS;
    public static final String HOST_METRIC_NAME;
    public static final String INCLUDE_PER_HOST_METRICS;
    public static final String JVM_METRIC_NAME;
    private static final String MBEAN_OBJECT_NAME;
    public static final String METRIC_NAME_SPACE;
    public static final String METRIC_QUEUE_SIZE;
    public static final String QUEUE_POLL_TIMEOUT_MILLI;
    private static final int QUEUE_POLL_TIMEOUT_MILLI_MINUMUM;
    private static final MetricRegistry REGISTRY;
    public static final String USE_SINGLE_METRIC_NAMESPACE;
    private static volatile String credentialFile;
    private static volatile AWSCredentialsProvider credentialProvider;
    private static boolean dirtyEnabling;
    private static volatile String hostMetricName;
    private static volatile String jvmMetricName;
    private static volatile boolean machineMetricsExcluded;
    private static volatile MetricCollector mc;
    private static volatile String metricNameSpace;
    private static volatile Integer metricQueueSize;
    private static volatile boolean perHostMetricsIncluded;
    private static volatile Long queuePollTimeoutMilli;
    private static volatile Regions region;
    private static volatile boolean singleMetricNamespace;

    static {
        Class class0 = AwsSdkMetrics.class;
        AwsSdkMetrics.$VALUES = new AwsSdkMetrics[0];
        AwsSdkMetrics.MBEAN_OBJECT_NAME = "com.amazonaws.management:type=" + class0.getSimpleName();
        AwsSdkMetrics.metricNameSpace = "AWSSDK/Java";
        String s = System.getProperty("com.amazonaws.sdk.enableDefaultMetrics");
        AwsSdkMetrics.DEFAULT_METRICS_ENABLED = s != null;
        if(AwsSdkMetrics.DEFAULT_METRICS_ENABLED) {
            String[] arr_s = s.split(",");
            int v = 0;
            boolean z = false;
            boolean z1 = false;
            boolean z2 = false;
            while(v < arr_s.length) {
                String s1 = arr_s[v].trim();
                if(!z && ("excludeMachineMetrics".equals(s1))) {
                    z = true;
                }
                else if(!z1 && ("includePerHostMetrics".equals(s1))) {
                    z1 = true;
                }
                else if(!z2 && ("useSingleMetricNamespace".equals(s1))) {
                    z2 = true;
                }
                else {
                    String[] arr_s1 = s1.split("=");
                    if(arr_s1.length == 2) {
                        String s2 = arr_s1[0].trim();
                        String s3 = arr_s1[1].trim();
                        try {
                            if("credentialFile".equals(s2)) {
                                AwsSdkMetrics.setCredentialFile0(s3);
                            }
                            else if("cloudwatchRegion".equals(s2)) {
                                AwsSdkMetrics.region = Regions.fromName(s3);
                            }
                            else if("metricQueueSize".equals(s2)) {
                                Integer integer0 = new Integer(s3);
                                if(((int)integer0) >= 1) {
                                    AwsSdkMetrics.metricQueueSize = integer0;
                                    goto label_60;
                                }
                                throw new IllegalArgumentException("metricQueueSize must be at least 1");
                            }
                            else if("getQueuePollTimeoutMilli".equals(s2)) {
                                Long long0 = new Long(s3);
                                if(long0.intValue() >= 1000) {
                                    AwsSdkMetrics.queuePollTimeoutMilli = long0;
                                    goto label_60;
                                }
                                throw new IllegalArgumentException("getQueuePollTimeoutMilli must be at least 1000");
                            }
                            else if("metricNameSpace".equals(s2)) {
                                AwsSdkMetrics.metricNameSpace = s3;
                            }
                            else if("jvmMetricName".equals(s2)) {
                                AwsSdkMetrics.jvmMetricName = s3;
                            }
                            else if("hostMetricName".equals(s2)) {
                                AwsSdkMetrics.hostMetricName = s3;
                            }
                            else {
                                LogFactory.getLog(class0).debug("Ignoring unrecognized parameter: " + s1);
                            }
                        }
                        catch(Exception exception0) {
                            LogFactory.getLog(class0).debug("Ignoring failure", exception0);
                        }
                    }
                }
            label_60:
                ++v;
            }
            AwsSdkMetrics.machineMetricsExcluded = z;
            AwsSdkMetrics.perHostMetricsIncluded = z1;
            AwsSdkMetrics.singleMetricNamespace = z2;
        }
        AwsSdkMetrics.REGISTRY = new MetricRegistry();
    }

    private AwsSdkMetrics(String s, int v) {
    }

    public static boolean add(MetricType metricType0) {
        return metricType0 == null ? false : AwsSdkMetrics.REGISTRY.addMetricType(metricType0);
    }

    public static boolean addAll(Collection collection0) {
    }

    public static void disableMetrics() {
    }

    public static boolean enableDefaultMetrics() {
    }

    public static String getCredentailFile() {
    }

    public static AWSCredentialsProvider getCredentialProvider() {
        StackTraceElement[] arr_stackTraceElement = Thread.currentThread().getStackTrace();
        for(int v = 0; v < arr_stackTraceElement.length; ++v) {
            if(arr_stackTraceElement[v].getClassName().equals("com.amazonaws.metrics.internal.cloudwatch.DefaultMetricCollectorFactory")) {
                return AwsSdkMetrics.credentialProvider;
            }
        }
        SecurityException securityException0 = new SecurityException();
        LogFactory.getLog(AwsSdkMetrics.class).warn("Illegal attempt to access the credential provider", securityException0);
        throw securityException0;
    }

    public static String getHostMetricName() {
        return AwsSdkMetrics.hostMetricName;
    }

    static MetricCollector getInternalMetricCollector() {
    }

    public static String getJvmMetricName() {
        return AwsSdkMetrics.jvmMetricName;
    }

    public static MetricCollector getMetricCollector() {
    }

    public static String getMetricNameSpace() {
    }

    public static Integer getMetricQueueSize() {
    }

    public static Set getPredefinedMetrics() {
    }

    public static Long getQueuePollTimeoutMilli() {
    }

    public static Regions getRegion() {
        return AwsSdkMetrics.region;
    }

    public static RequestMetricCollector getRequestMetricCollector() {
    }

    public static ServiceMetricCollector getServiceMetricCollector() {
    }

    public static boolean isDefaultMetricsEnabled() {
    }

    public static boolean isMachineMetricExcluded() {
    }

    public static boolean isMetricsEnabled() {
    }

    public static boolean isPerHostMetricEnabled() {
    }

    public static boolean isPerHostMetricIncluded() {
    }

    public static boolean isSingleMetricNamespace() {
    }

    public static boolean remove(MetricType metricType0) {
        return metricType0 == null ? false : AwsSdkMetrics.REGISTRY.removeMetricType(metricType0);
    }

    public static void set(Collection collection0) {
    }

    public static void setCredentialFile(String s) throws IOException {
    }

    private static void setCredentialFile0(String s) throws IOException {

        final class com.amazonaws.metrics.AwsSdkMetrics.1 implements AWSCredentialsProvider {
            final PropertiesCredentials val$cred;

            com.amazonaws.metrics.AwsSdkMetrics.1(PropertiesCredentials propertiesCredentials0) {
            }

            @Override  // com.amazonaws.auth.AWSCredentialsProvider
            public AWSCredentials getCredentials() {
            }

            @Override  // com.amazonaws.auth.AWSCredentialsProvider
            public void refresh() {
            }
        }

    }

    public static void setCredentialProvider(AWSCredentialsProvider aWSCredentialsProvider0) {
    }

    public static void setHostMetricName(String s) {
    }

    public static void setJvmMetricName(String s) {
        AwsSdkMetrics.jvmMetricName = s;
    }

    public static void setMachineMetricsExcluded(boolean z) {
        AwsSdkMetrics.machineMetricsExcluded = z;
    }

    public static void setMetricCollector(MetricCollector metricCollector0) {
    }

    public static void setMetricNameSpace(String s) {
    }

    public static void setMetricQueueSize(Integer integer0) {
    }

    public static void setPerHostMetricsIncluded(boolean z) {
    }

    public static void setQueuePollTimeoutMilli(Long long0) {
    }

    public static void setRegion(Regions regions0) {
    }

    public static void setSingleMetricNamespace(boolean z) {
        AwsSdkMetrics.singleMetricNamespace = z;
    }

    public static AwsSdkMetrics valueOf(String s) {
    }

    public static AwsSdkMetrics[] values() {
    }
}

