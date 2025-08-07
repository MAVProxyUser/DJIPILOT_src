package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class BlockingAnalyticsEventLogger implements AnalyticsEventLogger, AnalyticsEventReceiver {
    static final String APP_EXCEPTION_EVENT_NAME;
    private final CrashlyticsOriginAnalyticsEventLogger baseAnalyticsEventLogger;
    private boolean callbackReceived;
    private CountDownLatch eventLatch;
    private final Object latchLock;
    private final TimeUnit timeUnit;
    private final int timeout;

    public BlockingAnalyticsEventLogger(CrashlyticsOriginAnalyticsEventLogger crashlyticsOriginAnalyticsEventLogger0, int v, TimeUnit timeUnit0) {
    }

    boolean isCallbackReceived() {
        return this.callbackReceived;
    }

    @Override  // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    public void logEvent(String s, Bundle bundle0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver
    public void onEvent(String s, Bundle bundle0) {
    }
}

