package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECMultiplier;
import org.bouncycastle.util.Arrays;

public class DSTU4145Signer implements DSA {
    private static final BigInteger ONE;
    private ECKeyParameters key;
    private SecureRandom random;

    static {
        DSTU4145Signer.ONE = BigInteger.valueOf(1L);
    }

    protected ECMultiplier createBasePointMultiplier() {
    }

    private static BigInteger fieldElement2Integer(BigInteger bigInteger0, ECFieldElement eCFieldElement0) {
    }

    private static BigInteger generateRandomInteger(BigInteger bigInteger0, SecureRandom secureRandom0) {
    }

    @Override  // org.bouncycastle.crypto.DSA
    public BigInteger[] generateSignature(byte[] arr_b) {
    }

    private static ECFieldElement hash2FieldElement(ECCurve eCCurve0, byte[] arr_b) {
        return eCCurve0.fromBigInteger(DSTU4145Signer.truncate(new BigInteger(1, Arrays.reverse(arr_b)), eCCurve0.getFieldSize()));
    }

    @Override  // org.bouncycastle.crypto.DSA
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    private static BigInteger truncate(BigInteger bigInteger0, int v) {
    }

    @Override  // org.bouncycastle.crypto.DSA
    public boolean verifySignature(byte[] arr_b, BigInteger bigInteger0, BigInteger bigInteger1) {
    }
}

