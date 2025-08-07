package com.google.firebase.installations.local;

import com.google.firebase.FirebaseApp;
import java.io.File;
import org.json.JSONObject;

public class PersistedInstallation {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RegistrationStatus extends Enum {
        private static final RegistrationStatus[] $VALUES;
        public static final enum RegistrationStatus ATTEMPT_MIGRATION;
        public static final enum RegistrationStatus NOT_GENERATED;
        public static final enum RegistrationStatus REGISTERED;
        public static final enum RegistrationStatus REGISTER_ERROR;
        public static final enum RegistrationStatus UNREGISTERED;

        static {
        }

        private RegistrationStatus(String s, int v) {
        }

        public static RegistrationStatus valueOf(String s) {
        }

        public static RegistrationStatus[] values() {
        }
    }

    private static final String AUTH_TOKEN_KEY;
    private static final String EXPIRES_IN_SECONDS_KEY;
    private static final String FIREBASE_INSTALLATION_ID_KEY;
    private static final String FIS_ERROR_KEY;
    private static final String PERSISTED_STATUS_KEY;
    private static final String REFRESH_TOKEN_KEY;
    private static final String SETTINGS_FILE_NAME_PREFIX;
    private static final String TOKEN_CREATION_TIME_IN_SECONDS_KEY;
    private final File dataFile;
    private final FirebaseApp firebaseApp;

    public PersistedInstallation(FirebaseApp firebaseApp0) {
    }

    public void clearForTesting() {
    }

    public PersistedInstallationEntry insertOrUpdatePersistedInstallationEntry(PersistedInstallationEntry persistedInstallationEntry0) {
    }

    private JSONObject readJSONFromFile() {
    }

    public PersistedInstallationEntry readPersistedInstallationEntryValue() {
    }
}

