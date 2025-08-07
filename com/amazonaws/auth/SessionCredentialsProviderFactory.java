package com.amazonaws.auth;

import com.amazonaws.ClientConfiguration;
import java.util.Map;

public class SessionCredentialsProviderFactory {
    static final class Key {
        private final String awsAccessKeyId;
        private final String serviceEndpoint;

        public Key(String s, String s1) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }
    }

    private static final Map cache;

    static {
    }

    public static STSSessionCredentialsProvider getSessionCredentialsProvider(AWSCredentials aWSCredentials0, String s, ClientConfiguration clientConfiguration0) {
        STSSessionCredentialsProvider sTSSessionCredentialsProvider1;
        Class class0 = SessionCredentialsProviderFactory.class;
        synchronized(class0) {
            Key sessionCredentialsProviderFactory$Key0 = new Key(aWSCredentials0.getAWSAccessKeyId(), s);
            if(!SessionCredentialsProviderFactory.cache.containsKey(sessionCredentialsProviderFactory$Key0)) {
                STSSessionCredentialsProvider sTSSessionCredentialsProvider0 = new STSSessionCredentialsProvider(aWSCredentials0, clientConfiguration0);
                SessionCredentialsProviderFactory.cache.put(sessionCredentialsProviderFactory$Key0, sTSSessionCredentialsProvider0);
            }
            sTSSessionCredentialsProvider1 = (STSSessionCredentialsProvider)SessionCredentialsProviderFactory.cache.get(sessionCredentialsProviderFactory$Key0);
        }
        return sTSSessionCredentialsProvider1;
    }
}

