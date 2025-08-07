package com.amazonaws.services.s3.model;

import java.util.Arrays;
import java.util.List;

public class CORSRule {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AllowedMethods extends Enum {
        private static final AllowedMethods[] $VALUES;
        private final String AllowedMethod;
        public static final enum AllowedMethods DELETE;
        public static final enum AllowedMethods GET;
        public static final enum AllowedMethods HEAD;
        public static final enum AllowedMethods POST;
        public static final enum AllowedMethods PUT;

        static {
        }

        private AllowedMethods(String s, int v, String s1) {
        }

        public static AllowedMethods fromValue(String s) throws IllegalArgumentException {
        }

        @Override
        public String toString() {
        }

        public static AllowedMethods valueOf(String s) {
        }

        public static AllowedMethods[] values() {
        }
    }

    private List allowedHeaders;
    private List allowedMethods;
    private List allowedOrigins;
    private List exposedHeaders;
    private String id;
    private int maxAgeSeconds;

    public List getAllowedHeaders() {
        return this.allowedHeaders;
    }

    public List getAllowedMethods() {
    }

    public List getAllowedOrigins() {
        return this.allowedOrigins;
    }

    public List getExposedHeaders() {
    }

    public String getId() {
    }

    public int getMaxAgeSeconds() {
    }

    public void setAllowedHeaders(List list0) {
        this.allowedHeaders = list0;
    }

    public void setAllowedHeaders(String[] arr_s) {
    }

    public void setAllowedMethods(List list0) {
    }

    public void setAllowedMethods(AllowedMethods[] arr_cORSRule$AllowedMethods) {
        this.allowedMethods = Arrays.asList(arr_cORSRule$AllowedMethods);
    }

    public void setAllowedOrigins(List list0) {
    }

    public void setAllowedOrigins(String[] arr_s) {
    }

    public void setExposedHeaders(List list0) {
    }

    public void setExposedHeaders(String[] arr_s) {
    }

    public void setId(String s) {
    }

    public void setMaxAgeSeconds(int v) {
    }

    public CORSRule withAllowedHeaders(List list0) {
        this.allowedHeaders = list0;
        return this;
    }

    public CORSRule withAllowedMethods(List list0) {
    }

    public CORSRule withAllowedOrigins(List list0) {
    }

    public CORSRule withExposedHeaders(List list0) {
    }

    public CORSRule withId(String s) {
    }

    public CORSRule withMaxAgeSeconds(int v) {
    }
}

