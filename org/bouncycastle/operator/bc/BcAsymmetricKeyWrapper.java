package org.bouncycastle.operator.bc;

import java.security.SecureRandom;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.operator.AsymmetricKeyWrapper;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.OperatorException;

public abstract class BcAsymmetricKeyWrapper extends AsymmetricKeyWrapper {
    private AsymmetricKeyParameter publicKey;
    private SecureRandom random;

    public BcAsymmetricKeyWrapper(AlgorithmIdentifier algorithmIdentifier0, AsymmetricKeyParameter asymmetricKeyParameter0) {
    }

    protected abstract AsymmetricBlockCipher createAsymmetricWrapper(ASN1ObjectIdentifier arg1);

    @Override  // org.bouncycastle.operator.KeyWrapper
    public byte[] generateWrappedKey(GenericKey genericKey0) throws OperatorException {
        AsymmetricBlockCipher asymmetricBlockCipher0 = this.createAsymmetricWrapper(this.getAlgorithmIdentifier().getAlgorithm());
        AsymmetricKeyParameter asymmetricKeyParameter0 = this.publicKey;
        SecureRandom secureRandom0 = this.random;
        if(secureRandom0 != null) {
            asymmetricKeyParameter0 = new ParametersWithRandom(asymmetricKeyParameter0, secureRandom0);
        }
        try {
            byte[] arr_b = OperatorUtils.getKeyBytes(genericKey0);
            asymmetricBlockCipher0.init(true, asymmetricKeyParameter0);
            return asymmetricBlockCipher0.processBlock(arr_b, 0, arr_b.length);
        }
        catch(InvalidCipherTextException invalidCipherTextException0) {
            throw new OperatorException("unable to encrypt contents key", invalidCipherTextException0);
        }
    }

    public BcAsymmetricKeyWrapper setSecureRandom(SecureRandom secureRandom0) {
        this.random = secureRandom0;
        return this;
    }
}

