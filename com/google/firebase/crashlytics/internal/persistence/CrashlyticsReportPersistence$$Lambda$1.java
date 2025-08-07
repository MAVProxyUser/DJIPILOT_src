package com.google.firebase.crashlytics.internal.persistence;

import java.io.File;
import java.io.FilenameFilter;

final class CrashlyticsReportPersistence..Lambda.1 implements FilenameFilter {
    private final String arg$1;

    private CrashlyticsReportPersistence..Lambda.1(String s) {
    }

    @Override
    public boolean accept(File file0, String s) {
        return CrashlyticsReportPersistence.lambda$deleteFinalizedReport$2(this.arg$1, file0, s);
    }

    public static FilenameFilter lambdaFactory$(String s) {
    }
}

