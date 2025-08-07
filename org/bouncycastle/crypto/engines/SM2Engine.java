package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.util.Arrays;

public class SM2Engine {
    private int curveLength;
    private final Digest digest;
    private ECKeyParameters ecKey;
    private ECDomainParameters ecParams;
    private boolean forEncryption;
    private SecureRandom random;

    public SM2Engine() {
    }

    public SM2Engine(Digest digest0) {
        this.digest = digest0;
    }

    private void addFieldElement(Digest digest0, ECFieldElement eCFieldElement0) {
    }

    private void clearBlock(byte[] arr_b) {
    }

    private byte[] decrypt(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    private byte[] encrypt(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
        ECPoint eCPoint0;
        byte[] arr_b2;
        byte[] arr_b1 = new byte[v1];
        System.arraycopy(arr_b, v, arr_b1, 0, arr_b1.length);
        do {
            BigInteger bigInteger0 = this.nextK();
            arr_b2 = this.ecParams.getG().multiply(bigInteger0).normalize().getEncoded(false);
            eCPoint0 = ((ECPublicKeyParameters)this.ecKey).getQ().multiply(bigInteger0).normalize();
            this.kdf(this.digest, eCPoint0, arr_b1);
        }
        while(this.notEncrypted(arr_b1, arr_b, v));
        byte[] arr_b3 = new byte[this.digest.getDigestSize()];
        ECFieldElement eCFieldElement0 = eCPoint0.getAffineXCoord();
        this.addFieldElement(this.digest, eCFieldElement0);
        this.digest.update(arr_b, v, v1);
        ECFieldElement eCFieldElement1 = eCPoint0.getAffineYCoord();
        this.addFieldElement(this.digest, eCFieldElement1);
        this.digest.doFinal(arr_b3, 0);
        return Arrays.concatenate(arr_b2, arr_b1, arr_b3);
    }

    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    private void kdf(Digest digest0, ECPoint eCPoint0, byte[] arr_b) {
        int v = digest0.getDigestSize();
        byte[] arr_b1 = new byte[digest0.getDigestSize()];
        int v2 = 1;
        int v3 = 0;
        for(int v1 = 1; v1 <= (arr_b.length + v - 1) / v; ++v1) {
            this.addFieldElement(digest0, eCPoint0.getAffineXCoord());
            this.addFieldElement(digest0, eCPoint0.getAffineYCoord());
            digest0.update(((byte)(v2 >> 24)));
            digest0.update(((byte)(v2 >> 16)));
            digest0.update(((byte)(v2 >> 8)));
            digest0.update(((byte)v2));
            digest0.doFinal(arr_b1, 0);
            this.xor(arr_b, arr_b1, v3, (arr_b1.length + v3 >= arr_b.length ? arr_b.length - v3 : arr_b1.length));
            v3 += arr_b1.length;
            ++v2;
        }
    }

    private BigInteger nextK() {
    }

    private boolean notEncrypted(byte[] arr_b, byte[] arr_b1, int v) {
    }

    public byte[] processBlock(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    private void xor(byte[] arr_b, byte[] arr_b1, int v, int v1) {
    }
}

