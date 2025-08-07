package com.amazonaws.services.s3;

public class S3ClientOptions {
    public static final class Builder {
        private boolean accelerateModeEnabled;
        private boolean chunkedEncodingDisabled;
        private boolean dualstackEnabled;
        private boolean pathStyleAccess;
        private boolean payloadSigningEnabled;
        private boolean skipContentMd5Check;

        private Builder() {
        }

        Builder(com.amazonaws.services.s3.S3ClientOptions.1 s3ClientOptions$10) {
        }

        public S3ClientOptions build() {
            return new S3ClientOptions(this.skipContentMd5Check, this.pathStyleAccess, this.chunkedEncodingDisabled, this.accelerateModeEnabled, this.payloadSigningEnabled, this.dualstackEnabled, null);
        }

        public Builder disableChunkedEncoding() {
        }

        public Builder enableDualstack() {
        }

        public Builder setAccelerateModeEnabled(boolean z) {
        }

        public Builder setPathStyleAccess(boolean z) {
        }

        public Builder setPayloadSigningEnabled(boolean z) {
        }

        public Builder skipContentMd5Check(boolean z) {
            this.skipContentMd5Check = z;
            return this;
        }
    }

    public static final boolean DEFAULT_ACCELERATE_MODE_ENABLED;
    public static final boolean DEFAULT_CHUNKED_ENCODING_DISABLED;
    public static final boolean DEFAULT_DUALSTACK_ENABLED;
    public static final boolean DEFAULT_PATH_STYLE_ACCESS;
    public static final boolean DEFAULT_PAYLOAD_SIGNING_ENABLED;
    public static final boolean DEFAULT_SKIP_CONTENT_MD5_CHECK;
    private final boolean accelerateModeEnabled;
    private final boolean chunkedEncodingDisabled;
    private final boolean dualstackEnabled;
    private boolean pathStyleAccess;
    private final boolean payloadSigningEnabled;
    private boolean skipContentMd5Check;

    public S3ClientOptions() {
    }

    public S3ClientOptions(S3ClientOptions s3ClientOptions0) {
    }

    private S3ClientOptions(boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.skipContentMd5Check = z;
        this.pathStyleAccess = z1;
        this.chunkedEncodingDisabled = z2;
        this.accelerateModeEnabled = z3;
        this.payloadSigningEnabled = z4;
        this.dualstackEnabled = z5;
    }

    S3ClientOptions(boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5, com.amazonaws.services.s3.S3ClientOptions.1 s3ClientOptions$10) {
        this(z, z1, z2, z3, z4, z5);
    }

    public static Builder builder() {
        return new Builder(null);
    }

    public boolean isAccelerateModeEnabled() {
    }

    public boolean isChunkedEncodingDisabled() {
    }

    public boolean isContentMd5CheckSkipped() {
    }

    public boolean isDualstackEnabled() {
    }

    public boolean isPathStyleAccess() {
    }

    public boolean isPayloadSigningEnabled() {
    }

    public void setPathStyleAccess(boolean z) {
    }

    public void skipContentMd5Check(boolean z) {
    }

    public S3ClientOptions withPathStyleAccess(boolean z) {
    }

    class com.amazonaws.services.s3.S3ClientOptions.1 {
    }

}

