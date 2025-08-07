package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource;
import org.json.JSONException;

public class BreadcrumbAnalyticsEventReceiver implements AnalyticsEventReceiver, BreadcrumbSource {
    private static final String BREADCRUMB_NAME_KEY;
    private static final String BREADCRUMB_PARAMS_KEY;
    private static final String BREADCRUMB_PREFIX;
    private BreadcrumbHandler breadcrumbHandler;

    @Override  // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver
    public void onEvent(String s, Bundle bundle0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource
    public void registerBreadcrumbHandler(BreadcrumbHandler breadcrumbHandler0) {
    }

    private static String serializeEvent(String s, Bundle bundle0) throws JSONException {
    }
}

