package com.amazonaws.services.s3.model;

public class RequestPaymentConfiguration {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Payer extends Enum {
        private static final Payer[] $VALUES;
        public static final enum Payer BucketOwner;
        public static final enum Payer Requester;

        static {
        }

        private Payer(String s, int v) {
        }

        public static Payer valueOf(String s) {
        }

        public static Payer[] values() {
        }
    }

    private Payer payer;

    public RequestPaymentConfiguration(Payer requestPaymentConfiguration$Payer0) {
    }

    public Payer getPayer() {
        return this.payer;
    }

    public void setPayer(Payer requestPaymentConfiguration$Payer0) {
        this.payer = requestPaymentConfiguration$Payer0;
    }
}

