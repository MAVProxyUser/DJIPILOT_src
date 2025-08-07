package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;

public final class FirebaseOptions {
    public static final class Builder {
        private String apiKey;
        private String applicationId;
        private String databaseUrl;
        private String gaTrackingId;
        private String gcmSenderId;
        private String projectId;
        private String storageBucket;

        public Builder() {
        }

        public Builder(FirebaseOptions firebaseOptions0) {
            this.applicationId = firebaseOptions0.applicationId;
            this.apiKey = FirebaseOptions.access$100(firebaseOptions0);
            this.databaseUrl = FirebaseOptions.access$200(firebaseOptions0);
            this.gaTrackingId = FirebaseOptions.access$300(firebaseOptions0);
            this.gcmSenderId = firebaseOptions0.gcmSenderId;
            this.storageBucket = FirebaseOptions.access$500(firebaseOptions0);
            this.projectId = FirebaseOptions.access$600(firebaseOptions0);
        }

        public FirebaseOptions build() {
        }

        public Builder setApiKey(String s) {
        }

        public Builder setApplicationId(String s) {
            this.applicationId = Preconditions.checkNotEmpty(s, "ApplicationId must be set.");
            return this;
        }

        public Builder setDatabaseUrl(String s) {
        }

        public Builder setGaTrackingId(String s) {
        }

        public Builder setGcmSenderId(String s) {
        }

        public Builder setProjectId(String s) {
        }

        public Builder setStorageBucket(String s) {
        }
    }

    private static final String API_KEY_RESOURCE_NAME;
    private static final String APP_ID_RESOURCE_NAME;
    private static final String DATABASE_URL_RESOURCE_NAME;
    private static final String GA_TRACKING_ID_RESOURCE_NAME;
    private static final String GCM_SENDER_ID_RESOURCE_NAME;
    private static final String PROJECT_ID_RESOURCE_NAME;
    private static final String STORAGE_BUCKET_RESOURCE_NAME;
    private final String apiKey;
    private final String applicationId;
    private final String databaseUrl;
    private final String gaTrackingId;
    private final String gcmSenderId;
    private final String projectId;
    private final String storageBucket;

    private FirebaseOptions(String s, String s1, String s2, String s3, String s4, String s5, String s6) {
    }

    FirebaseOptions(String s, String s1, String s2, String s3, String s4, String s5, String s6, com.google.firebase.FirebaseOptions.1 firebaseOptions$10) {
    }

    static String access$100(FirebaseOptions firebaseOptions0) {
    }

    static String access$200(FirebaseOptions firebaseOptions0) {
    }

    static String access$300(FirebaseOptions firebaseOptions0) {
    }

    static String access$500(FirebaseOptions firebaseOptions0) {
    }

    static String access$600(FirebaseOptions firebaseOptions0) {
        return firebaseOptions0.projectId;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static FirebaseOptions fromResource(Context context0) {
        StringResourceValueReader stringResourceValueReader0 = new StringResourceValueReader(context0);
        String s = stringResourceValueReader0.getString("google_app_id");
        return TextUtils.isEmpty(s) ? null : new FirebaseOptions(s, stringResourceValueReader0.getString("google_api_key"), stringResourceValueReader0.getString("firebase_database_url"), stringResourceValueReader0.getString("ga_trackingId"), stringResourceValueReader0.getString("gcm_defaultSenderId"), stringResourceValueReader0.getString("google_storage_bucket"), stringResourceValueReader0.getString("project_id"));
    }

    public String getApiKey() {
    }

    public String getApplicationId() {
    }

    public String getDatabaseUrl() {
    }

    public String getGaTrackingId() {
    }

    public String getGcmSenderId() {
    }

    public String getProjectId() {
    }

    public String getStorageBucket() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.FirebaseOptions.1 {
    }

}

