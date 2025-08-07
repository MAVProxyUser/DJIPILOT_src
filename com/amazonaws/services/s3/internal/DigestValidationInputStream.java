package com.amazonaws.services.s3.internal;

import com.amazonaws.internal.SdkDigestInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;

public class DigestValidationInputStream extends SdkDigestInputStream {
    private boolean digestValidated;
    private byte[] expectedHash;

    public DigestValidationInputStream(InputStream inputStream0, MessageDigest messageDigest0, byte[] arr_b) {
    }

    public byte[] getMD5Checksum() {
    }

    @Override
    public int read() throws IOException {
        int v = super.read();
        if(v == -1) {
            this.validateMD5Digest();
        }
        return v;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
        int v2 = super.read(arr_b, v, v1);
        if(v2 == -1) {
            this.validateMD5Digest();
        }
        return v2;
    }

    private void validateMD5Digest() {
    }
}

