package org.bouncycastle.pqc.jcajce.provider.newhope;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.ShortBufferException;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi;
import org.bouncycastle.pqc.crypto.newhope.NHAgreement;
import org.bouncycastle.pqc.crypto.newhope.NHExchangePairGenerator;
import org.bouncycastle.util.Arrays;

public class KeyAgreementSpi extends BaseAgreementSpi {
    private NHAgreement agreement;
    private NHExchangePairGenerator exchangePairGenerator;
    private BCNHPublicKey otherPartyKey;
    private byte[] shared;

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public byte[] calcSecret() {
    }

    @Override  // javax.crypto.KeyAgreementSpi
    protected Key engineDoPhase(Key key0, boolean z) throws InvalidKeyException, IllegalStateException {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public int engineGenerateSecret(byte[] arr_b, int v) throws IllegalStateException, ShortBufferException {
        System.arraycopy(this.shared, 0, arr_b, v, this.shared.length);
        Arrays.fill(this.shared, 0);
        return this.shared.length;
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public byte[] engineGenerateSecret() throws IllegalStateException {
    }

    @Override  // javax.crypto.KeyAgreementSpi
    protected void engineInit(Key key0, SecureRandom secureRandom0) throws InvalidKeyException {
        if(key0 != null) {
            this.agreement = new NHAgreement();
            this.agreement.init(((BCNHPrivateKey)key0).getKeyParams());
            return;
        }
        this.exchangePairGenerator = new NHExchangePairGenerator(secureRandom0);
    }

    @Override  // javax.crypto.KeyAgreementSpi
    protected void engineInit(Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }
}

