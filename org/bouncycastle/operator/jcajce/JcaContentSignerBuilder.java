package org.bouncycastle.operator.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.OperatorCreationException;

public class JcaContentSignerBuilder {
    class SignatureOutputStream extends OutputStream {
        private Signature sig;

        SignatureOutputStream(Signature signature0) {
            this.sig = signature0;
        }

        byte[] getSignature() throws SignatureException {
        }

        @Override
        public void write(int v) throws IOException {
        }

        @Override
        public void write(byte[] arr_b) throws IOException {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    private OperatorHelper helper;
    private SecureRandom random;
    private AlgorithmIdentifier sigAlgId;
    private String signatureAlgorithm;

    public JcaContentSignerBuilder(String s) {
    }

    public ContentSigner build(PrivateKey privateKey0) throws OperatorCreationException {
        try {
            Signature signature0 = this.helper.createSignature(this.sigAlgId);
            AlgorithmIdentifier algorithmIdentifier0 = this.sigAlgId;
            if(this.random == null) {
                signature0.initSign(privateKey0);
            }
            else {
                signature0.initSign(privateKey0, this.random);
            }
            return new ContentSigner(signature0, algorithmIdentifier0) {
                private SignatureOutputStream stream;
                final Signature val$sig;
                final AlgorithmIdentifier val$signatureAlgId;

                @Override  // org.bouncycastle.operator.ContentSigner
                public AlgorithmIdentifier getAlgorithmIdentifier() {
                    return this.val$signatureAlgId;
                }

                @Override  // org.bouncycastle.operator.ContentSigner
                public OutputStream getOutputStream() {
                }

                @Override  // org.bouncycastle.operator.ContentSigner
                public byte[] getSignature() {
                }
            };
        }
        catch(GeneralSecurityException generalSecurityException0) {
            throw new OperatorCreationException("cannot create signer: " + generalSecurityException0.getMessage(), generalSecurityException0);
        }
    }

    public JcaContentSignerBuilder setProvider(String s) {
    }

    public JcaContentSignerBuilder setProvider(Provider provider0) {
    }

    public JcaContentSignerBuilder setSecureRandom(SecureRandom secureRandom0) {
        this.random = secureRandom0;
        return this;
    }
}

