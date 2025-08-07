package org.bouncycastle.operator.bc;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.operator.OperatorCreationException;

public class BcDigestCalculatorProvider implements DigestCalculatorProvider {
    class DigestOutputStream extends OutputStream {
        private Digest dig;

        DigestOutputStream(BcDigestCalculatorProvider bcDigestCalculatorProvider0, Digest digest0) {
        }

        byte[] getDigest() {
        }

        @Override
        public void write(int v) throws IOException {
            this.dig.update(((byte)v));
        }

        @Override
        public void write(byte[] arr_b) throws IOException {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    private BcDigestProvider digestProvider;

    @Override  // org.bouncycastle.operator.DigestCalculatorProvider
    public DigestCalculator get(AlgorithmIdentifier algorithmIdentifier0) throws OperatorCreationException {

        class org.bouncycastle.operator.bc.BcDigestCalculatorProvider.1 implements DigestCalculator {
            final AlgorithmIdentifier val$algorithm;
            final DigestOutputStream val$stream;

            org.bouncycastle.operator.bc.BcDigestCalculatorProvider.1(BcDigestCalculatorProvider bcDigestCalculatorProvider0, AlgorithmIdentifier algorithmIdentifier0, DigestOutputStream bcDigestCalculatorProvider$DigestOutputStream0) {
            }

            @Override  // org.bouncycastle.operator.DigestCalculator
            public AlgorithmIdentifier getAlgorithmIdentifier() {
                return this.val$algorithm;
            }

            @Override  // org.bouncycastle.operator.DigestCalculator
            public byte[] getDigest() {
            }

            @Override  // org.bouncycastle.operator.DigestCalculator
            public OutputStream getOutputStream() {
            }
        }

    }
}

