package org.bouncycastle.eac.operator.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.eac.operator.EACSignatureVerifier;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.OperatorStreamException;

public class JcaEACSignatureVerifierBuilder {
    class SignatureOutputStream extends OutputStream {
        private Signature sig;

        SignatureOutputStream(JcaEACSignatureVerifierBuilder jcaEACSignatureVerifierBuilder0, Signature signature0) {
        }

        boolean verify(byte[] arr_b) throws SignatureException {
        }

        @Override
        public void write(int v) throws IOException {
            try {
                this.sig.update(((byte)v));
                return;
            }
            catch(SignatureException signatureException0) {
                throw new OperatorStreamException("exception in content signer: " + signatureException0.getMessage(), signatureException0);
            }
        }

        @Override
        public void write(byte[] arr_b) throws IOException {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    private EACHelper helper;

    static byte[] access$000(byte[] arr_b) throws IOException {
    }

    public EACSignatureVerifier build(ASN1ObjectIdentifier aSN1ObjectIdentifier0, PublicKey publicKey0) throws OperatorCreationException {

        class org.bouncycastle.eac.operator.jcajce.JcaEACSignatureVerifierBuilder.1 implements EACSignatureVerifier {
            final SignatureOutputStream val$sigStream;
            final ASN1ObjectIdentifier val$usageOid;

            org.bouncycastle.eac.operator.jcajce.JcaEACSignatureVerifierBuilder.1(JcaEACSignatureVerifierBuilder jcaEACSignatureVerifierBuilder0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, SignatureOutputStream jcaEACSignatureVerifierBuilder$SignatureOutputStream0) {
            }

            @Override  // org.bouncycastle.eac.operator.EACSignatureVerifier
            public OutputStream getOutputStream() {
            }

            @Override  // org.bouncycastle.eac.operator.EACSignatureVerifier
            public ASN1ObjectIdentifier getUsageIdentifier() {
            }

            @Override  // org.bouncycastle.eac.operator.EACSignatureVerifier
            public boolean verify(byte[] arr_b) {
            }
        }

    }

    private static byte[] derEncode(byte[] arr_b) throws IOException {
    }

    public JcaEACSignatureVerifierBuilder setProvider(String s) {
    }

    public JcaEACSignatureVerifierBuilder setProvider(Provider provider0) {
    }
}

