package com.google.firebase.crashlytics.internal.common;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseApp;

public class DataCollectionArbiter {
    private static final String FIREBASE_CRASHLYTICS_COLLECTION_ENABLED;
    private volatile boolean crashlyticsDataCollectionEnabled;
    private volatile boolean crashlyticsDataCollectionExplicitlySet;
    TaskCompletionSource dataCollectionEnabledTask;
    private TaskCompletionSource dataCollectionExplicitlyApproved;
    private final FirebaseApp firebaseApp;
    private final SharedPreferences sharedPreferences;
    private Object taskLock;
    boolean taskResolved;

    public DataCollectionArbiter(FirebaseApp firebaseApp0) {
    }

    public void grantDataCollectionPermission(boolean z) {
        if(z) {
            this.dataCollectionExplicitlyApproved.trySetResult(null);
            return;
        }
        throw new IllegalStateException("An invalid data collection token was used.");
    }

    public boolean isAutomaticDataCollectionEnabled() {
    }

    public void setCrashlyticsDataCollectionEnabled(boolean z) {
    }

    public Task waitForAutomaticDataCollectionEnabled() {
    }

    public Task waitForDataCollectionPermission() {
    }
}

