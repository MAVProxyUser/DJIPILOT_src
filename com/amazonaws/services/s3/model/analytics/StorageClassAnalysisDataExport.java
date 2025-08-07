package com.amazonaws.services.s3.model.analytics;

import java.io.Serializable;

public class StorageClassAnalysisDataExport implements Serializable {
    private AnalyticsExportDestination destination;
    private String outputSchemaVersion;

    public AnalyticsExportDestination getDestination() {
        return this.destination;
    }

    public String getOutputSchemaVersion() {
    }

    public void setDestination(AnalyticsExportDestination analyticsExportDestination0) {
        this.destination = analyticsExportDestination0;
    }

    public void setOutputSchemaVersion(StorageClassAnalysisSchemaVersion storageClassAnalysisSchemaVersion0) {
        if(storageClassAnalysisSchemaVersion0 == null) {
            this.setOutputSchemaVersion(((String)0));
            return;
        }
        this.setOutputSchemaVersion(storageClassAnalysisSchemaVersion0.toString());
    }

    public void setOutputSchemaVersion(String s) {
    }

    public StorageClassAnalysisDataExport withDestination(AnalyticsExportDestination analyticsExportDestination0) {
    }

    public StorageClassAnalysisDataExport withOutputSchemaVersion(StorageClassAnalysisSchemaVersion storageClassAnalysisSchemaVersion0) {
        this.setOutputSchemaVersion(storageClassAnalysisSchemaVersion0);
        return this;
    }

    public StorageClassAnalysisDataExport withOutputSchemaVersion(String s) {
    }
}

