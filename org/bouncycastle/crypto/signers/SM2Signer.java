package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.math.ec.ECConstants;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECMultiplier;
import org.bouncycastle.math.ec.ECPoint;

public class SM2Signer implements DSA, ECConstants {
    private int curveLength;
    private ECKeyParameters ecKey;
    private ECDomainParameters ecParams;
    private final DSAKCalculator kCalculator;
    private ECPoint pubPoint;
    private SecureRandom random;
    private byte[] userID;

    private void addFieldElement(Digest digest0, ECFieldElement eCFieldElement0) {
    }

    private void addUserID(Digest digest0, byte[] arr_b) {
    }

    protected BigInteger calculateE(byte[] arr_b) {
    }

    protected ECMultiplier createBasePointMultiplier() {
    }

    @Override  // org.bouncycastle.crypto.DSA
    public BigInteger[] generateSignature(byte[] arr_b) {
    }

    private byte[] getZ(Digest digest0) {
    }

    @Override  // org.bouncycastle.crypto.DSA
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.DSA
    public boolean verifySignature(byte[] arr_b, BigInteger bigInteger0, BigInteger bigInteger1) {
    }
}

