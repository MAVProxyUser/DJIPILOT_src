package com.amazonaws.services.s3.model.analytics;

import java.io.Serializable;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class StorageClassAnalysisSchemaVersion extends Enum implements Serializable {
    private static final StorageClassAnalysisSchemaVersion[] $VALUES;
    public static final enum StorageClassAnalysisSchemaVersion V_1;
    private final String version;

    static {
        StorageClassAnalysisSchemaVersion.V_1 = new StorageClassAnalysisSchemaVersion("V_1", 0, "V_1");
        StorageClassAnalysisSchemaVersion.$VALUES = new StorageClassAnalysisSchemaVersion[]{StorageClassAnalysisSchemaVersion.V_1};
    }

    private StorageClassAnalysisSchemaVersion(String s, int v, String s1) {
    }

    @Override
    public String toString() {
        return this.version;
    }

    public static StorageClassAnalysisSchemaVersion valueOf(String s) {
    }

    public static StorageClassAnalysisSchemaVersion[] values() {
        return (StorageClassAnalysisSchemaVersion[])StorageClassAnalysisSchemaVersion.$VALUES.clone();
    }
}

