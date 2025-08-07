package com.google.firebase.crashlytics;

import android.os.Bundle;
import com.google.firebase.analytics.connector.AnalyticsConnector.AnalyticsConnectorListener;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver;

class CrashlyticsAnalyticsListener implements AnalyticsConnectorListener {
    static final String CRASHLYTICS_ORIGIN;
    static final String EVENT_NAME_KEY;
    static final String EVENT_ORIGIN_KEY;
    static final String EVENT_PARAMS_KEY;
    private AnalyticsEventReceiver breadcrumbEventReceiver;
    private AnalyticsEventReceiver crashlyticsOriginEventReceiver;

    private static void notifyEventReceiver(AnalyticsEventReceiver analyticsEventReceiver0, String s, Bundle bundle0) {
    }

    private void notifyEventReceivers(String s, Bundle bundle0) {
    }

    @Override  // com.google.firebase.analytics.connector.AnalyticsConnector$AnalyticsConnectorListener
    public void onMessageTriggered(int v, Bundle bundle0) {
    }

    public void setBreadcrumbEventReceiver(AnalyticsEventReceiver analyticsEventReceiver0) {
        this.breadcrumbEventReceiver = analyticsEventReceiver0;
    }

    public void setCrashlyticsOriginEventReceiver(AnalyticsEventReceiver analyticsEventReceiver0) {
    }
}

