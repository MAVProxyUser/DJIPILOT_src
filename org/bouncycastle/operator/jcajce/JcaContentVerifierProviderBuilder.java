package org.bouncycastle.operator.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.ContentVerifier;
import org.bouncycastle.operator.ContentVerifierProvider;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.OperatorStreamException;
import org.bouncycastle.operator.RawContentVerifier;

public class JcaContentVerifierProviderBuilder {
    class RawSigVerifier extends SigVerifier implements RawContentVerifier {
        private Signature rawSignature;

        RawSigVerifier(AlgorithmIdentifier algorithmIdentifier0, SignatureOutputStream jcaContentVerifierProviderBuilder$SignatureOutputStream0, Signature signature0) {
            super(jcaContentVerifierProviderBuilder0, algorithmIdentifier0, jcaContentVerifierProviderBuilder$SignatureOutputStream0);
            this.rawSignature = signature0;
        }

        @Override  // org.bouncycastle.operator.jcajce.JcaContentVerifierProviderBuilder$SigVerifier
        public boolean verify(byte[] arr_b) {
        }

        @Override  // org.bouncycastle.operator.RawContentVerifier
        public boolean verify(byte[] arr_b, byte[] arr_b1) {
        }
    }

    class SigVerifier implements ContentVerifier {
        private AlgorithmIdentifier algorithm;
        protected SignatureOutputStream stream;

        SigVerifier(JcaContentVerifierProviderBuilder jcaContentVerifierProviderBuilder0, AlgorithmIdentifier algorithmIdentifier0, SignatureOutputStream jcaContentVerifierProviderBuilder$SignatureOutputStream0) {
        }

        @Override  // org.bouncycastle.operator.ContentVerifier
        public AlgorithmIdentifier getAlgorithmIdentifier() {
        }

        @Override  // org.bouncycastle.operator.ContentVerifier
        public OutputStream getOutputStream() {
        }

        @Override  // org.bouncycastle.operator.ContentVerifier
        public boolean verify(byte[] arr_b) {
        }
    }

    class SignatureOutputStream extends OutputStream {
        private Signature sig;

        SignatureOutputStream(JcaContentVerifierProviderBuilder jcaContentVerifierProviderBuilder0, Signature signature0) {
        }

        boolean verify(byte[] arr_b) throws SignatureException {
            return this.sig.verify(arr_b);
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

    private OperatorHelper helper;

    static OperatorHelper access$000(JcaContentVerifierProviderBuilder jcaContentVerifierProviderBuilder0) {
    }

    static Signature access$100(JcaContentVerifierProviderBuilder jcaContentVerifierProviderBuilder0, AlgorithmIdentifier algorithmIdentifier0, PublicKey publicKey0) {
    }

    static SignatureOutputStream access$200(JcaContentVerifierProviderBuilder jcaContentVerifierProviderBuilder0, AlgorithmIdentifier algorithmIdentifier0, PublicKey publicKey0) throws OperatorCreationException {
        return jcaContentVerifierProviderBuilder0.createSignatureStream(algorithmIdentifier0, publicKey0);
    }

    public ContentVerifierProvider build(PublicKey publicKey0) throws OperatorCreationException {

        class org.bouncycastle.operator.jcajce.JcaContentVerifierProviderBuilder.2 implements ContentVerifierProvider {
            final PublicKey val$publicKey;

            org.bouncycastle.operator.jcajce.JcaContentVerifierProviderBuilder.2(JcaContentVerifierProviderBuilder jcaContentVerifierProviderBuilder0, PublicKey publicKey0) {
            }

            @Override  // org.bouncycastle.operator.ContentVerifierProvider
            public ContentVerifier get(AlgorithmIdentifier algorithmIdentifier0) throws OperatorCreationException {
            }

            @Override  // org.bouncycastle.operator.ContentVerifierProvider
            public X509CertificateHolder getAssociatedCertificate() {
            }

            @Override  // org.bouncycastle.operator.ContentVerifierProvider
            public boolean hasAssociatedCertificate() {
            }
        }

    }

    public ContentVerifierProvider build(X509Certificate x509Certificate0) throws OperatorCreationException {

        class org.bouncycastle.operator.jcajce.JcaContentVerifierProviderBuilder.1 implements ContentVerifierProvider {
            private SignatureOutputStream stream;
            final X509CertificateHolder val$certHolder;
            final X509Certificate val$certificate;

            org.bouncycastle.operator.jcajce.JcaContentVerifierProviderBuilder.1(JcaContentVerifierProviderBuilder jcaContentVerifierProviderBuilder0, X509CertificateHolder x509CertificateHolder0, X509Certificate x509Certificate0) {
            }

            @Override  // org.bouncycastle.operator.ContentVerifierProvider
            public ContentVerifier get(AlgorithmIdentifier algorithmIdentifier0) throws OperatorCreationException {
            }

            @Override  // org.bouncycastle.operator.ContentVerifierProvider
            public X509CertificateHolder getAssociatedCertificate() {
            }

            @Override  // org.bouncycastle.operator.ContentVerifierProvider
            public boolean hasAssociatedCertificate() {
            }
        }

    }

    public ContentVerifierProvider build(SubjectPublicKeyInfo subjectPublicKeyInfo0) throws OperatorCreationException {
    }

    public ContentVerifierProvider build(X509CertificateHolder x509CertificateHolder0) throws OperatorCreationException, CertificateException {
    }

    private Signature createRawSig(AlgorithmIdentifier algorithmIdentifier0, PublicKey publicKey0) {
    }

    private SignatureOutputStream createSignatureStream(AlgorithmIdentifier algorithmIdentifier0, PublicKey publicKey0) throws OperatorCreationException {
    }

    public JcaContentVerifierProviderBuilder setProvider(String s) {
    }

    public JcaContentVerifierProviderBuilder setProvider(Provider provider0) {
    }
}

