package com.bumptech.glide.signature;

import com.bumptech.glide.load.Key;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;

public class MediaStoreSignature implements Key {
    private final long bBL;
    private final String mimeType;
    private final int orientation;

    public MediaStoreSignature(String s, long v, int v1) {
    }

    @Override  // com.bumptech.glide.load.Key
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MessageDigest messageDigest0) throws UnsupportedEncodingException {
    }

    @Override  // com.bumptech.glide.load.Key
    public boolean equals(Object object0) {
    }

    @Override  // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.mimeType == null ? ((int)(this.bBL ^ this.bBL >>> 0x20)) * 0x1F + this.orientation : (this.mimeType.hashCode() * 0x1F + ((int)(this.bBL ^ this.bBL >>> 0x20))) * 0x1F + this.orientation;
    }
}

