package com.amazonaws.auth.policy;

public class Principal {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Services extends Enum {
        private static final Services[] $VALUES;
        public static final enum Services AWSCloudHSM;
        public static final enum Services AWSDataPipeline;
        public static final enum Services AWSOpsWorks;
        public static final enum Services AllServices;
        public static final enum Services AmazonEC2;
        public static final enum Services AmazonElasticTranscoder;
        private String serviceId;

        static {
        }

        private Services(String s, int v, String s1) {
        }

        public static Services fromString(String s) {
            if(s != null) {
                Services[] arr_principal$Services = Services.values();
                for(int v = 0; v < arr_principal$Services.length; ++v) {
                    Services principal$Services0 = arr_principal$Services[v];
                    if(principal$Services0.getServiceId().equalsIgnoreCase(s)) {
                        return principal$Services0;
                    }
                }
            }
            return null;
        }

        public String getServiceId() {
        }

        public static Services valueOf(String s) {
            return (Services)Enum.valueOf(Services.class, s);
        }

        public static Services[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class WebIdentityProviders extends Enum {
        private static final WebIdentityProviders[] $VALUES;
        public static final enum WebIdentityProviders AllProviders;
        public static final enum WebIdentityProviders Amazon;
        public static final enum WebIdentityProviders Facebook;
        public static final enum WebIdentityProviders Google;
        private String webIdentityProvider;

        static {
        }

        private WebIdentityProviders(String s, int v, String s1) {
            super(s, v);
            this.webIdentityProvider = s1;
        }

        public static WebIdentityProviders fromString(String s) {
        }

        public String getWebIdentityProvider() {
            return this.webIdentityProvider;
        }

        public static WebIdentityProviders valueOf(String s) {
        }

        public static WebIdentityProviders[] values() {
        }
    }

    public static final Principal All;
    public static final Principal AllServices;
    public static final Principal AllUsers;
    public static final Principal AllWebProviders;
    private final String id;
    private final String provider;

    static {
    }

    public Principal(Services principal$Services0) {
    }

    public Principal(WebIdentityProviders principal$WebIdentityProviders0) {
    }

    public Principal(String s) {
    }

    public Principal(String s, String s1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getId() {
    }

    public String getProvider() {
    }

    @Override
    public int hashCode() {
        return (this.provider.hashCode() + 0x1F) * 0x1F + this.id.hashCode();
    }
}

