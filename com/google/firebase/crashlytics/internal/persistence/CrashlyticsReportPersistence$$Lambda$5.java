package com.google.firebase.crashlytics.internal.persistence;

import java.io.File;
import java.util.Comparator;

final class CrashlyticsReportPersistence..Lambda.5 implements Comparator {
    private static final CrashlyticsReportPersistence..Lambda.5 instance;

    static {
    }

    @Override
    public int compare(Object object0, Object object1) {
        return CrashlyticsReportPersistence.lambda$static$0(((File)object0), ((File)object1));
    }

    public static Comparator lambdaFactory$() {
    }
}

