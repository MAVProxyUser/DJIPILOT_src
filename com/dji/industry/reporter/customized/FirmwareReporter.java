package com.dji.industry.reporter.customized;

import com.dji.industry.reporter.internal.BaseReporter;
import dji.midware.data.model.P3.DataCommonPushFwAnalytics;

public class FirmwareReporter extends BaseReporter {
    private static final String EVENT_ID;
    private static final String TAG;
    private static final String cTK;
    private static final String gQV;
    private static final String gQW;
    private static final String gQX;
    private static final String gQY;

    public void onEvent3BackgroundThread(DataCommonPushFwAnalytics dataCommonPushFwAnalytics0) {
    }

    @Override  // com.dji.industry.reporter.internal.BaseReporter
    public void onStart() {
    }

    @Override  // com.dji.industry.reporter.internal.BaseReporter
    public void onStop() {
    }
}

