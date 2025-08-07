package com.dji.industry.pilot.data.service.config;

import java.util.Map;

public class BaseConfig {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ServiceTypeEnum extends Enum {
        public static final enum ServiceTypeEnum BETA;
        public static final enum ServiceTypeEnum DEVELOP;
        public static final enum ServiceTypeEnum RELEASE;
        private static final ServiceTypeEnum[] cTn;
        private int value;

        static {
        }

        private ServiceTypeEnum(String s, int v, int v1) {
        }

        public static ServiceTypeEnum find(int v) {
        }

        public int get() {
        }

        public static ServiceTypeEnum valueOf(String s) {
        }

        public static ServiceTypeEnum[] values() {
        }
    }

    private static final String cTf;
    private static final ServiceTypeEnum cTk;
    protected String cTl;
    protected ServiceTypeEnum cTm;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServiceTypeEnum baseConfig$ServiceTypeEnum0) {
    }

    protected String aiZ() {
    }

    protected String aja() {
    }

    public ServiceTypeEnum ajb() {
        return this.cTm;
    }

    protected Map ajc() {
    }

    protected String aje() {
    }

    protected String ajf() {
    }
}

