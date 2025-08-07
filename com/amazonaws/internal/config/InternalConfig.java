package com.amazonaws.internal.config;

import com.amazonaws.logging.Log;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InternalConfig {
    public static class Factory {
        private static final InternalConfig SINGELTON;

        static {
        }

        public static InternalConfig getInternalConfig() {
        }
    }

    private static final String SERVICE_REGION_DELIMITOR;
    private final SignerConfig defaultSignerConfig;
    private final List hostRegexToRegionMappings;
    private final Map httpClients;
    private static final Log log;
    private final Map regionSigners;
    private final Map serviceRegionSigners;
    private final Map serviceSigners;

    static {
    }

    void dump() {
    }

    private static List getDefaultHostRegexToRegionMappings() {
    }

    private static Map getDefaultHttpClients() {
    }

    private static Map getDefaultRegionSigners() {
    }

    private static Map getDefaultServiceRegionSigners() {
        Map map0 = new HashMap();
        map0.put("s3/eu-central-1", new SignerConfig("AWSS3V4SignerType"));
        map0.put("s3/cn-north-1", new SignerConfig("AWSS3V4SignerType"));
        map0.put("s3/us-east-2", new SignerConfig("AWSS3V4SignerType"));
        map0.put("s3/ca-central-1", new SignerConfig("AWSS3V4SignerType"));
        map0.put("s3/ap-south-1", new SignerConfig("AWSS3V4SignerType"));
        map0.put("s3/ap-northeast-2", new SignerConfig("AWSS3V4SignerType"));
        map0.put("s3/eu-west-2", new SignerConfig("AWSS3V4SignerType"));
        return map0;
    }

    private static Map getDefaultServiceSigners() {
    }

    private static SignerConfig getDefaultSigner() {
    }

    public List getHostRegexToRegionMappings() {
    }

    public HttpClientConfig getHttpClientConfig(String s) {
    }

    public SignerConfig getSignerConfig(String s) {
    }

    public SignerConfig getSignerConfig(String s, String s1) {
    }
}

