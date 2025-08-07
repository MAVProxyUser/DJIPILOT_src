package com.amazonaws.regions;

import com.amazonaws.AmazonWebServiceClient;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.auth.AWSCredentialsProvider;
import java.util.HashMap;
import java.util.Map;

public final class Region {
    private static final String DEFAULT_DOMAIN;
    private final String domain;
    private final Map httpSupport;
    private final Map httpsSupport;
    private final String name;
    private final Map serviceEndpoints;

    Region(String s, String s1) {
        this.serviceEndpoints = new HashMap();
        this.httpSupport = new HashMap();
        this.httpsSupport = new HashMap();
        this.name = s;
        if(s1 != null && !s1.isEmpty()) {
            this.domain = s1;
            return;
        }
        this.domain = "amazonaws.com";
    }

    public AmazonWebServiceClient createClient(Class class0, AWSCredentialsProvider aWSCredentialsProvider0, ClientConfiguration clientConfiguration0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getDomain() {
    }

    Map getHttpSupport() {
        return this.httpSupport;
    }

    Map getHttpsSupport() {
    }

    public String getName() {
    }

    public static Region getRegion(Regions regions0) {
    }

    public static Region getRegion(String s) {
    }

    public String getServiceEndpoint(String s) {
    }

    Map getServiceEndpoints() {
    }

    public boolean hasHttpEndpoint(String s) {
    }

    public boolean hasHttpsEndpoint(String s) {
        return (this.httpsSupport.containsKey(s)) && (((Boolean)this.httpsSupport.get(s)).booleanValue());
    }

    @Override
    public int hashCode() {
    }

    public boolean isServiceSupported(String s) {
    }

    @Override
    public String toString() {
    }
}

