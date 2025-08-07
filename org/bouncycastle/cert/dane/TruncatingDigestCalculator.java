package org.bouncycastle.cert.dane;

import java.io.OutputStream;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.DigestCalculator;

public class TruncatingDigestCalculator implements DigestCalculator {
    private final DigestCalculator baseCalculator;
    private final int length;

    public TruncatingDigestCalculator(DigestCalculator digestCalculator0) {
    }

    public TruncatingDigestCalculator(DigestCalculator digestCalculator0, int v) {
        this.baseCalculator = digestCalculator0;
        this.length = v;
    }

    @Override  // org.bouncycastle.operator.DigestCalculator
    public AlgorithmIdentifier getAlgorithmIdentifier() {
    }

    @Override  // org.bouncycastle.operator.DigestCalculator
    public byte[] getDigest() {
    }

    @Override  // org.bouncycastle.operator.DigestCalculator
    public OutputStream getOutputStream() {
    }
}

