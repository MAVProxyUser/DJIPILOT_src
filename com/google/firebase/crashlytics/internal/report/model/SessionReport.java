package com.google.firebase.crashlytics.internal.report.model;

import java.io.File;
import java.util.Collections;
import java.util.Map;

public class SessionReport implements Report {
    private final Map customHeaders;
    private final File file;
    private final File[] files;

    public SessionReport(File file0) {
        this(file0, Collections.emptyMap());
    }

    public SessionReport(File file0, Map map0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.report.model.Report
    public Map getCustomHeaders() {
    }

    @Override  // com.google.firebase.crashlytics.internal.report.model.Report
    public File getFile() {
    }

    @Override  // com.google.firebase.crashlytics.internal.report.model.Report
    public String getFileName() {
    }

    @Override  // com.google.firebase.crashlytics.internal.report.model.Report
    public File[] getFiles() {
    }

    @Override  // com.google.firebase.crashlytics.internal.report.model.Report
    public String getIdentifier() {
    }

    @Override  // com.google.firebase.crashlytics.internal.report.model.Report
    public Type getType() {
        return Type.JAVA;
    }

    @Override  // com.google.firebase.crashlytics.internal.report.model.Report
    public void remove() {
    }
}

