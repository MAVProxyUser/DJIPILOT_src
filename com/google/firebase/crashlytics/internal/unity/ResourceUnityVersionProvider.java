package com.google.firebase.crashlytics.internal.unity;

import android.content.Context;

public class ResourceUnityVersionProvider implements UnityVersionProvider {
    private final Context context;
    private boolean hasRead;
    private String unityVersion;

    public ResourceUnityVersionProvider(Context context0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.unity.UnityVersionProvider
    public String getUnityVersion() {
    }
}

