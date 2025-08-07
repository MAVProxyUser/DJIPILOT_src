package com.amazonaws.internal;

import java.io.IOException;
import java.io.InputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;

public class SdkDigestInputStream extends DigestInputStream implements MetricAware {
    static final boolean $assertionsDisabled;
    private static final int SKIP_BUF_SIZE;

    static {
    }

    public SdkDigestInputStream(InputStream inputStream0, MessageDigest messageDigest0) {
    }

    @Override  // com.amazonaws.internal.MetricAware
    public final boolean isMetricActivated() {
    }

    @Override
    public final long skip(long v) throws IOException {
    }
}

