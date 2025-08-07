package com.google.firebase.installations.local;

final class AutoValue_PersistedInstallationEntry extends PersistedInstallationEntry {
    static final class Builder extends com.google.firebase.installations.local.PersistedInstallationEntry.Builder {
        private String authToken;
        private Long expiresInSecs;
        private String firebaseInstallationId;
        private String fisError;
        private String refreshToken;
        private RegistrationStatus registrationStatus;
        private Long tokenCreationEpochInSecs;

        Builder() {
        }

        private Builder(PersistedInstallationEntry persistedInstallationEntry0) {
            this.firebaseInstallationId = persistedInstallationEntry0.getFirebaseInstallationId();
            this.registrationStatus = persistedInstallationEntry0.getRegistrationStatus();
            this.authToken = persistedInstallationEntry0.getAuthToken();
            this.refreshToken = persistedInstallationEntry0.getRefreshToken();
            this.expiresInSecs = persistedInstallationEntry0.getExpiresInSecs();
            this.tokenCreationEpochInSecs = persistedInstallationEntry0.getTokenCreationEpochInSecs();
            this.fisError = persistedInstallationEntry0.getFisError();
        }

        Builder(PersistedInstallationEntry persistedInstallationEntry0, com.google.firebase.installations.local.AutoValue_PersistedInstallationEntry.1 autoValue_PersistedInstallationEntry$10) {
            this(persistedInstallationEntry0);
        }

        @Override  // com.google.firebase.installations.local.PersistedInstallationEntry$Builder
        public PersistedInstallationEntry build() {
        }

        @Override  // com.google.firebase.installations.local.PersistedInstallationEntry$Builder
        public com.google.firebase.installations.local.PersistedInstallationEntry.Builder setAuthToken(String s) {
        }

        @Override  // com.google.firebase.installations.local.PersistedInstallationEntry$Builder
        public com.google.firebase.installations.local.PersistedInstallationEntry.Builder setExpiresInSecs(long v) {
        }

        @Override  // com.google.firebase.installations.local.PersistedInstallationEntry$Builder
        public com.google.firebase.installations.local.PersistedInstallationEntry.Builder setFirebaseInstallationId(String s) {
        }

        @Override  // com.google.firebase.installations.local.PersistedInstallationEntry$Builder
        public com.google.firebase.installations.local.PersistedInstallationEntry.Builder setFisError(String s) {
        }

        @Override  // com.google.firebase.installations.local.PersistedInstallationEntry$Builder
        public com.google.firebase.installations.local.PersistedInstallationEntry.Builder setRefreshToken(String s) {
            this.refreshToken = s;
            return this;
        }

        @Override  // com.google.firebase.installations.local.PersistedInstallationEntry$Builder
        public com.google.firebase.installations.local.PersistedInstallationEntry.Builder setRegistrationStatus(RegistrationStatus persistedInstallation$RegistrationStatus0) {
        }

        @Override  // com.google.firebase.installations.local.PersistedInstallationEntry$Builder
        public com.google.firebase.installations.local.PersistedInstallationEntry.Builder setTokenCreationEpochInSecs(long v) {
        }
    }

    private final String authToken;
    private final long expiresInSecs;
    private final String firebaseInstallationId;
    private final String fisError;
    private final String refreshToken;
    private final RegistrationStatus registrationStatus;
    private final long tokenCreationEpochInSecs;

    private AutoValue_PersistedInstallationEntry(String s, RegistrationStatus persistedInstallation$RegistrationStatus0, String s1, String s2, long v, long v1, String s3) {
    }

    AutoValue_PersistedInstallationEntry(String s, RegistrationStatus persistedInstallation$RegistrationStatus0, String s1, String s2, long v, long v1, String s3, com.google.firebase.installations.local.AutoValue_PersistedInstallationEntry.1 autoValue_PersistedInstallationEntry$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.firebase.installations.local.PersistedInstallationEntry
    public String getAuthToken() {
    }

    @Override  // com.google.firebase.installations.local.PersistedInstallationEntry
    public long getExpiresInSecs() {
    }

    @Override  // com.google.firebase.installations.local.PersistedInstallationEntry
    public String getFirebaseInstallationId() {
    }

    @Override  // com.google.firebase.installations.local.PersistedInstallationEntry
    public String getFisError() {
    }

    @Override  // com.google.firebase.installations.local.PersistedInstallationEntry
    public String getRefreshToken() {
    }

    @Override  // com.google.firebase.installations.local.PersistedInstallationEntry
    public RegistrationStatus getRegistrationStatus() {
    }

    @Override  // com.google.firebase.installations.local.PersistedInstallationEntry
    public long getTokenCreationEpochInSecs() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.google.firebase.installations.local.PersistedInstallationEntry
    public com.google.firebase.installations.local.PersistedInstallationEntry.Builder toBuilder() {
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.installations.local.AutoValue_PersistedInstallationEntry.1 {
    }

}

