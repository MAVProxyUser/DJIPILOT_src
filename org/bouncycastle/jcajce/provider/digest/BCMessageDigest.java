package org.bouncycastle.jcajce.provider.digest;

import java.security.MessageDigest;
import org.bouncycastle.crypto.Digest;

public class BCMessageDigest extends MessageDigest {
    protected Digest digest;

    protected BCMessageDigest(Digest digest0) {
    }

    @Override
    public byte[] engineDigest() {
    }

    @Override
    public void engineReset() {
        this.digest.reset();
    }

    @Override
    public void engineUpdate(byte b) {
    }

    @Override
    public void engineUpdate(byte[] arr_b, int v, int v1) {
    }
}

