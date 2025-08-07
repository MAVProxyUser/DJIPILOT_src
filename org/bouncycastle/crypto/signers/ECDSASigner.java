package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.math.ec.ECConstants;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECMultiplier;
import org.bouncycastle.math.ec.ECPoint;

public class ECDSASigner implements DSA, ECConstants {
    private final DSAKCalculator kCalculator;
    private ECKeyParameters key;
    private SecureRandom random;

    public ECDSASigner() {
    }

    public ECDSASigner(DSAKCalculator dSAKCalculator0) {
        this.kCalculator = dSAKCalculator0;
    }

    protected BigInteger calculateE(BigInteger bigInteger0, byte[] arr_b) {
    }

    protected ECMultiplier createBasePointMultiplier() {
    }

    @Override  // org.bouncycastle.crypto.DSA
    public BigInteger[] generateSignature(byte[] arr_b) {
        BigInteger bigInteger5;
        BigInteger bigInteger4;
        ECDomainParameters eCDomainParameters0 = this.key.getParameters();
        BigInteger bigInteger0 = eCDomainParameters0.getN();
        BigInteger bigInteger1 = this.calculateE(bigInteger0, arr_b);
        BigInteger bigInteger2 = ((ECPrivateKeyParameters)this.key).getD();
        if(this.kCalculator.isDeterministic()) {
            this.kCalculator.init(bigInteger0, bigInteger2, arr_b);
        }
        else {
            this.kCalculator.init(bigInteger0, this.random);
        }
        ECMultiplier eCMultiplier0 = this.createBasePointMultiplier();
        do {
        label_9:
            BigInteger bigInteger3 = this.kCalculator.nextK();
            bigInteger4 = eCMultiplier0.multiply(eCDomainParameters0.getG(), bigInteger3).normalize().getAffineXCoord().toBigInteger().mod(bigInteger0);
            if(bigInteger4.equals(ECDSASigner.ZERO)) {
                goto label_9;
            }
            bigInteger5 = bigInteger3.modInverse(bigInteger0).multiply(bigInteger1.add(bigInteger2.multiply(bigInteger4))).mod(bigInteger0);
        }
        while(bigInteger5.equals(ECDSASigner.ZERO));
        return new BigInteger[]{bigInteger4, bigInteger5};
    }

    protected ECFieldElement getDenominator(int v, ECPoint eCPoint0) {
    }

    @Override  // org.bouncycastle.crypto.DSA
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    protected SecureRandom initSecureRandom(boolean z, SecureRandom secureRandom0) {
    }

    @Override  // org.bouncycastle.crypto.DSA
    public boolean verifySignature(byte[] arr_b, BigInteger bigInteger0, BigInteger bigInteger1) {
    }
}

