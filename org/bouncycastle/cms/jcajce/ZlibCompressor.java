package org.bouncycastle.cms.jcajce;

import java.io.OutputStream;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.OutputCompressor;

public class ZlibCompressor implements OutputCompressor {
    private static final String ZLIB;

    @Override  // org.bouncycastle.operator.OutputCompressor
    public AlgorithmIdentifier getAlgorithmIdentifier() {
    }

    @Override  // org.bouncycastle.operator.OutputCompressor
    public OutputStream getOutputStream(OutputStream outputStream0) {
    }
}

