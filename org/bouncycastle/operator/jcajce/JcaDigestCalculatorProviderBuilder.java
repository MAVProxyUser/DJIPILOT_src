package org.bouncycastle.operator.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.Provider;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.util.NamedJcaJceHelper;
import org.bouncycastle.jcajce.util.ProviderJcaJceHelper;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.operator.OperatorCreationException;

public class JcaDigestCalculatorProviderBuilder {
    class DigestOutputStream extends OutputStream {
        private MessageDigest dig;

        DigestOutputStream(MessageDigest messageDigest0) {
            this.dig = messageDigest0;
        }

        byte[] getDigest() {
        }

        @Override
        public void write(int v) throws IOException {
        }

        @Override
        public void write(byte[] arr_b) throws IOException {
            this.dig.update(arr_b);
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    private OperatorHelper helper;

    static OperatorHelper access$000(JcaDigestCalculatorProviderBuilder jcaDigestCalculatorProviderBuilder0) {
    }

    public DigestCalculatorProvider build() throws OperatorCreationException {

        class org.bouncycastle.operator.jcajce.JcaDigestCalculatorProviderBuilder.1 implements DigestCalculatorProvider {
            org.bouncycastle.operator.jcajce.JcaDigestCalculatorProviderBuilder.1(JcaDigestCalculatorProviderBuilder jcaDigestCalculatorProviderBuilder0) {
            }

            @Override  // org.bouncycastle.operator.DigestCalculatorProvider
            public DigestCalculator get(AlgorithmIdentifier algorithmIdentifier0) throws OperatorCreationException {
                try {
                    return new DigestCalculator(algorithmIdentifier0, new DigestOutputStream(JcaDigestCalculatorProviderBuilder.this, JcaDigestCalculatorProviderBuilder.access$000(JcaDigestCalculatorProviderBuilder.this).createDigest(algorithmIdentifier0))) {
                        final AlgorithmIdentifier val$algorithm;
                        final DigestOutputStream val$stream;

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
                    };
                }
                catch(GeneralSecurityException generalSecurityException0) {
                    throw new OperatorCreationException("exception on setup: " + generalSecurityException0, generalSecurityException0);
                }
            }
        }

    }

    public JcaDigestCalculatorProviderBuilder setProvider(String s) {
        this.helper = new OperatorHelper(new NamedJcaJceHelper(s));
        return this;
    }

    public JcaDigestCalculatorProviderBuilder setProvider(Provider provider0) {
        this.helper = new OperatorHelper(new ProviderJcaJceHelper(provider0));
        return this;
    }
}

