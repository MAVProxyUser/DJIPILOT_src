package com.google.firebase.installations;

import com.google.firebase.FirebaseException;

public class FirebaseInstallationsException extends FirebaseException {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Status extends Enum {
        private static final Status[] $VALUES;
        public static final enum Status BAD_CONFIG;

        static {
        }

        private Status(String s, int v) {
        }

        public static Status valueOf(String s) {
        }

        public static Status[] values() {
        }
    }

    private final Status status;

    public FirebaseInstallationsException(Status firebaseInstallationsException$Status0) {
        this.status = firebaseInstallationsException$Status0;
    }

    public FirebaseInstallationsException(String s, Status firebaseInstallationsException$Status0) {
    }

    public FirebaseInstallationsException(String s, Status firebaseInstallationsException$Status0, Throwable throwable0) {
    }

    public Status getStatus() {
    }
}

