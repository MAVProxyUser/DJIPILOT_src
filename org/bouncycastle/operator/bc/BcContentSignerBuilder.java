package org.bouncycastle.operator.bc;

import java.io.OutputStream;
import java.security.SecureRandom;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.OperatorCreationException;

public abstract class BcContentSignerBuilder {
    private AlgorithmIdentifier digAlgId;
    protected BcDigestProvider digestProvider;
    private SecureRandom random;
    private AlgorithmIdentifier sigAlgId;

    public BcContentSignerBuilder(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1) {
    }

    static AlgorithmIdentifier access$000(BcContentSignerBuilder bcContentSignerBuilder0) {
    }

    public ContentSigner build(AsymmetricKeyParameter asymmetricKeyParameter0) throws OperatorCreationException {

        class org.bouncycastle.operator.bc.BcContentSignerBuilder.1 implements ContentSigner {
            private BcSignerOutputStream stream;
            final Signer val$sig;

            org.bouncycastle.operator.bc.BcContentSignerBuilder.1(BcContentSignerBuilder bcContentSignerBuilder0, Signer signer0) {
            }

            @Override  // org.bouncycastle.operator.ContentSigner
            public AlgorithmIdentifier getAlgorithmIdentifier() {
                return BcContentSignerBuilder.access$000(BcContentSignerBuilder.this);
            }

            @Override  // org.bouncycastle.operator.ContentSigner
            public OutputStream getOutputStream() {
            }

            @Override  // org.bouncycastle.operator.ContentSigner
            public byte[] getSignature() {
            }
        }

    }

    protected abstract Signer createSigner(AlgorithmIdentifier arg1, AlgorithmIdentifier arg2) throws OperatorCreationException;

    public BcContentSignerBuilder setSecureRandom(SecureRandom secureRandom0) {
    }
}

