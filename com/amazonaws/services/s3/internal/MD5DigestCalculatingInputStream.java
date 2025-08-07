package com.amazonaws.services.s3.internal;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;

public class MD5DigestCalculatingInputStream extends SdkFilterInputStream {
    private MessageDigest digest;
    private MessageDigest digestLastMarked;

    public MD5DigestCalculatingInputStream(InputStream inputStream0) {
    }

    private MessageDigest cloneFrom(MessageDigest messageDigest0) {
    }

    public byte[] getMd5Digest() {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void mark(int v) {
    }

    private MessageDigest newMD5() {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read() throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read(byte[] arr_b, int v, int v1) throws IOException {
        int v2 = super.read(arr_b, v, v1);
        if(v2 != -1) {
            this.digest.update(arr_b, v, v2);
        }
        return v2;
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void reset() throws IOException {
    }
}

