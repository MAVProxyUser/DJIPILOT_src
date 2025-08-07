package com.google.firebase.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.events.Publisher;
import java.util.concurrent.atomic.AtomicBoolean;

public class DataCollectionConfigStorage {
    public static final String DATA_COLLECTION_DEFAULT_ENABLED;
    private static final String FIREBASE_APP_PREFS;
    private final Context applicationContext;
    private final AtomicBoolean dataCollectionDefaultEnabled;
    private final Publisher publisher;
    private final SharedPreferences sharedPreferences;

    public DataCollectionConfigStorage(Context context0, String s, Publisher publisher0) {
        this.applicationContext = DataCollectionConfigStorage.directBootSafe(context0);
        this.sharedPreferences = context0.getSharedPreferences("com.google.firebase.common.prefs:" + s, 0);
        this.publisher = publisher0;
        this.dataCollectionDefaultEnabled = new AtomicBoolean(this.readAutoDataCollectionEnabled());
    }

    private static Context directBootSafe(Context context0) {
    }

    public boolean isEnabled() {
        return this.dataCollectionDefaultEnabled.get();
    }

    private boolean readAutoDataCollectionEnabled() {
    }

    public void setEnabled(boolean z) {
    }
}

