package com.amazonaws.services.s3.internal.crypto;

import java.util.Map;

public abstract class MultipartUploadContext {
    private final String bucketName;
    private boolean hasFinalPartBeenSeen;
    private final String key;
    private Map materialsDescription;

    protected MultipartUploadContext(String s, String s1) {
    }

    public final String getBucketName() {
    }

    public final String getKey() {
        return this.key;
    }

    public final Map getMaterialsDescription() {
        return this.materialsDescription;
    }

    public final boolean hasFinalPartBeenSeen() {
    }

    public final void setHasFinalPartBeenSeen(boolean z) {
    }

    public final void setMaterialsDescription(Map map0) {
    }
}

