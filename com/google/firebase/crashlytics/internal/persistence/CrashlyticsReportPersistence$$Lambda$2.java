package com.google.firebase.crashlytics.internal.persistence;

import java.io.File;
import java.io.FileFilter;

final class CrashlyticsReportPersistence..Lambda.2 implements FileFilter {
    private final String arg$1;

    private CrashlyticsReportPersistence..Lambda.2(String s) {
    }

    @Override
    public boolean accept(File file0) {
    }

    public static FileFilter lambdaFactory$(String s) {
        return new CrashlyticsReportPersistence..Lambda.2(s);
    }
}

