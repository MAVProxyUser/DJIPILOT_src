package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DataTransportState extends Enum {
    private static final DataTransportState[] $VALUES;
    public static final enum DataTransportState ALL;
    public static final enum DataTransportState JAVA_ONLY;
    public static final enum DataTransportState NONE;
    static final int REPORT_UPLOAD_VARIANT_DATATRANSPORT;
    static final int REPORT_UPLOAD_VARIANT_LEGACY;

    static {
    }

    private DataTransportState(String s, int v) {
    }

    static DataTransportState getState(AppSettingsData appSettingsData0) {
    }

    static DataTransportState getState(boolean z, boolean z1) {
    }

    public static DataTransportState valueOf(String s) {
    }

    public static DataTransportState[] values() {
    }
}

