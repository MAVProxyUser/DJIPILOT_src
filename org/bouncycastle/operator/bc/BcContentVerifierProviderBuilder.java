package org.bouncycastle.operator.bc;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.operator.ContentVerifier;
import org.bouncycastle.operator.ContentVerifierProvider;
import org.bouncycastle.operator.OperatorCreationException;

public abstract class BcContentVerifierProviderBuilder {
    class SigVerifier implements ContentVerifier {
        private AlgorithmIdentifier algorithm;
        private BcSignerOutputStream stream;

        SigVerifier(BcContentVerifierProviderBuilder bcContentVerifierProviderBuilder0, AlgorithmIdentifier algorithmIdentifier0, BcSignerOutputStream bcSignerOutputStream0) {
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

    protected BcDigestProvider digestProvider;

    static BcSignerOutputStream access$000(BcContentVerifierProviderBuilder bcContentVerifierProviderBuilder0, AlgorithmIdentifier algorithmIdentifier0, AsymmetricKeyParameter asymmetricKeyParameter0) throws OperatorCreationException {
    }

    public ContentVerifierProvider build(X509CertificateHolder x509CertificateHolder0) throws OperatorCreationException {

        class org.bouncycastle.operator.bc.BcContentVerifierProviderBuilder.1 implements ContentVerifierProvider {
            final X509CertificateHolder val$certHolder;

            org.bouncycastle.operator.bc.BcContentVerifierProviderBuilder.1(X509CertificateHolder x509CertificateHolder0) {
                BcContentVerifierProviderBuilder.this = bcContentVerifierProviderBuilder0;
                this.val$certHolder = x509CertificateHolder0;
                super();
            }

            @Override  // org.bouncycastle.operator.ContentVerifierProvider
            public ContentVerifier get(AlgorithmIdentifier algorithmIdentifier0) throws OperatorCreationException {
            }

            @Override  // org.bouncycastle.operator.ContentVerifierProvider
            public X509CertificateHolder getAssociatedCertificate() {
                return this.val$certHolder;
            }

            @Override  // org.bouncycastle.operator.ContentVerifierProvider
            public boolean hasAssociatedCertificate() {
            }
        }

    }

    public ContentVerifierProvider build(AsymmetricKeyParameter asymmetricKeyParameter0) throws OperatorCreationException {
        return new ContentVerifierProvider(asymmetricKeyParameter0) {
            final AsymmetricKeyParameter val$publicKey;

            @Override  // org.bouncycastle.operator.ContentVerifierProvider
            public ContentVerifier get(AlgorithmIdentifier algorithmIdentifier0) throws OperatorCreationException {
            }

            @Override  // org.bouncycastle.operator.ContentVerifierProvider
            public X509CertificateHolder getAssociatedCertificate() {
            }

            @Override  // org.bouncycastle.operator.ContentVerifierProvider
            public boolean hasAssociatedCertificate() {
            }
        };
    }

    private BcSignerOutputStream createSignatureStream(AlgorithmIdentifier algorithmIdentifier0, AsymmetricKeyParameter asymmetricKeyParameter0) throws OperatorCreationException {
    }

    protected abstract Signer createSigner(AlgorithmIdentifier arg1) throws OperatorCreationException;

    protected abstract AsymmetricKeyParameter extractKeyParameters(SubjectPublicKeyInfo arg1) throws IOException;
}

