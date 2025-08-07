package dji.internal.analytics.listener;

import dji.internal.network.DJIAnalyticsEvent;
import java.util.List;

public interface DJIAnalyticsEventListener {
    void onEventGenerated(String arg1, String arg2, DJIAnalyticsEvent arg3);

    void onEventSent(List arg1, String arg2);
}

