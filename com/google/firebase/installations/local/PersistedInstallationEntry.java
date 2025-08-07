package com.google.firebase.installations.local;

public abstract class PersistedInstallationEntry {
    public static abstract class Builder {
        public abstract PersistedInstallationEntry build();

        public abstract Builder setAuthToken(String arg1);

        public abstract Builder setExpiresInSecs(long arg1);

        public abstract Builder setFirebaseInstallationId(String arg1);

        public abstract Builder setFisError(String arg1);

        public abstract Builder setRefreshToken(String arg1);

        public abstract Builder setRegistrationStatus(RegistrationStatus arg1);

        public abstract Builder setTokenCreationEpochInSecs(long arg1);
    }

    public static PersistedInstallationEntry INSTANCE;

    static {
    }

    public static Builder builder() {
    }

    public abstract String getAuthToken();

    public abstract long getExpiresInSecs();

    public abstract String getFirebaseInstallationId();

    public abstract String getFisError();

    public abstract String getRefreshToken();

    public abstract RegistrationStatus getRegistrationStatus();

    public abstract long getTokenCreationEpochInSecs();

    public boolean isErrored() {
    }

    public boolean isNotGenerated() {
    }

    public boolean isRegistered() {
        return this.getRegistrationStatus() == RegistrationStatus.REGISTERED;
    }

    public boolean isUnregistered() {
    }

    public boolean shouldAttemptMigration() {
    }

    public abstract Builder toBuilder();

    public PersistedInstallationEntry withAuthToken(String s, long v, long v1) {
        return this.toBuilder().setAuthToken(s).setExpiresInSecs(v).setTokenCreationEpochInSecs(v1).build();
    }

    public PersistedInstallationEntry withClearedAuthToken() {
    }

    public PersistedInstallationEntry withFisError(String s) {
    }

    public PersistedInstallationEntry withNoGeneratedFid() {
    }

    public PersistedInstallationEntry withRegisteredFid(String s, String s1, long v, String s2, long v1) {
        return this.toBuilder().setFirebaseInstallationId(s).setRegistrationStatus(RegistrationStatus.REGISTERED).setAuthToken(s2).setRefreshToken(s1).setExpiresInSecs(v1).setTokenCreationEpochInSecs(v).build();
    }

    public PersistedInstallationEntry withUnregisteredFid(String s) {
    }
}

