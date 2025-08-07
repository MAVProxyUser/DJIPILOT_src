package com.bumptech.glide.signature;

import com.bumptech.glide.load.Key;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;

public class StringSignature implements Key {
    private final String signature;

    public StringSignature(String s) {
        if(s != null) {
            this.signature = s;
            return;
        }
        throw new NullPointerException("Signature cannot be null!");
    }

    @Override  // com.bumptech.glide.load.Key
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MessageDigest messageDigest0) throws UnsupportedEncodingException {
    }

    @Override  // com.bumptech.glide.load.Key
    public boolean equals(Object object0) {
    }

    @Override  // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.signature.hashCode();
    }

    @Override
    public String toString() {
    }
}

