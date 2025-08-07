package com.google.firebase.crashlytics.internal.report.model;

import java.io.File;
import java.util.Map;

public class NativeSessionReport implements Report {
    private final File reportDirectory;

    public NativeSessionReport(File file0) {
        this.reportDirectory = file0;
    }

    @Override  // com.google.firebase.crashlytics.internal.report.model.Report
    public Map getCustomHeaders() {
        return null;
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
    }

    @Override  // com.google.firebase.crashlytics.internal.report.model.Report
    public void remove() {
    }
}

