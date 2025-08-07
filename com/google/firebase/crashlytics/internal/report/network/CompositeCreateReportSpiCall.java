package com.google.firebase.crashlytics.internal.report.network;

import com.google.firebase.crashlytics.internal.report.model.CreateReportRequest;

public class CompositeCreateReportSpiCall implements CreateReportSpiCall {
    private final DefaultCreateReportSpiCall javaReportSpiCall;
    private final NativeCreateReportSpiCall nativeReportSpiCall;

    public CompositeCreateReportSpiCall(DefaultCreateReportSpiCall defaultCreateReportSpiCall0, NativeCreateReportSpiCall nativeCreateReportSpiCall0) {
        this.javaReportSpiCall = defaultCreateReportSpiCall0;
        this.nativeReportSpiCall = nativeCreateReportSpiCall0;
    }

    @Override  // com.google.firebase.crashlytics.internal.report.network.CreateReportSpiCall
    public boolean invoke(CreateReportRequest createReportRequest0, boolean z) {
    }

    class com.google.firebase.crashlytics.internal.report.network.CompositeCreateReportSpiCall.1 {
        static final int[] $SwitchMap$com$google$firebase$crashlytics$internal$report$model$Report$Type;

        static {
        }
    }

}

