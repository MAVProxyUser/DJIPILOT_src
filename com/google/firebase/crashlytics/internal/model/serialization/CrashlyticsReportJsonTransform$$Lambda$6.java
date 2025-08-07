package com.google.firebase.crashlytics.internal.model.serialization;

import android.util.JsonReader;

final class CrashlyticsReportJsonTransform..Lambda.6 implements ObjectParser {
    private static final CrashlyticsReportJsonTransform..Lambda.6 instance;

    static {
    }

    public static ObjectParser lambdaFactory$() {
        return CrashlyticsReportJsonTransform..Lambda.6.instance;
    }

    @Override  // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform$ObjectParser
    public Object parse(JsonReader jsonReader0) {
        return CrashlyticsReportJsonTransform.access$lambda$5(jsonReader0);
    }
}

