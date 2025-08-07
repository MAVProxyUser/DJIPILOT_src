package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithID;
import org.bouncycastle.crypto.params.SM2KeyExchangePrivateParameters;
import org.bouncycastle.crypto.params.SM2KeyExchangePublicParameters;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint;

public class SM2KeyExchange {
    private int curveLength;
    private final Digest digest;
    private ECDomainParameters ecParams;
    private ECPrivateKeyParameters ephemeralKey;
    private ECPoint ephemeralPubPoint;
    private boolean initiator;
    private ECPrivateKeyParameters staticKey;
    private ECPoint staticPubPoint;
    private byte[] userID;
    private int w;

    public SM2KeyExchange() {
    }

    public SM2KeyExchange(Digest digest0) {
    }

    private byte[] S1(Digest digest0, ECPoint eCPoint0, byte[] arr_b) {
    }

    private byte[] S2(Digest digest0, ECPoint eCPoint0, byte[] arr_b) {
    }

    private void addFieldElement(Digest digest0, ECFieldElement eCFieldElement0) {
    }

    private void addUserID(Digest digest0, byte[] arr_b) {
        int v = arr_b.length * 8;
        digest0.update(((byte)(v >> 8 & 0xFF)));
        digest0.update(((byte)(v & 0xFF)));
        digest0.update(arr_b, 0, arr_b.length);
    }

    private byte[] calculateInnerHash(Digest digest0, ECPoint eCPoint0, byte[] arr_b, byte[] arr_b1, ECPoint eCPoint1, ECPoint eCPoint2) {
    }

    public byte[] calculateKey(int v, CipherParameters cipherParameters0) {
    }

    public byte[][] calculateKeyWithConfirmation(int v, byte[] arr_b, CipherParameters cipherParameters0) {
    }

    private ECPoint calculateU(SM2KeyExchangePublicParameters sM2KeyExchangePublicParameters0) {
    }

    public int getFieldSize() {
    }

    private byte[] getZ(Digest digest0, byte[] arr_b, ECPoint eCPoint0) {
    }

    public void init(CipherParameters cipherParameters0) {
        SM2KeyExchangePrivateParameters sM2KeyExchangePrivateParameters0;
        if((cipherParameters0 instanceof ParametersWithID)) {
            sM2KeyExchangePrivateParameters0 = (SM2KeyExchangePrivateParameters)((ParametersWithID)cipherParameters0).getParameters();
            this.userID = ((ParametersWithID)cipherParameters0).getID();
        }
        else {
            sM2KeyExchangePrivateParameters0 = (SM2KeyExchangePrivateParameters)cipherParameters0;
            this.userID = new byte[0];
        }
        this.initiator = sM2KeyExchangePrivateParameters0.isInitiator();
        this.staticKey = sM2KeyExchangePrivateParameters0.getStaticPrivateKey();
        this.ephemeralKey = sM2KeyExchangePrivateParameters0.getEphemeralPrivateKey();
        this.ecParams = this.staticKey.getParameters();
        this.staticPubPoint = sM2KeyExchangePrivateParameters0.getStaticPublicPoint();
        this.ephemeralPubPoint = sM2KeyExchangePrivateParameters0.getEphemeralPublicPoint();
        this.curveLength = (this.ecParams.getCurve().getFieldSize() + 7) / 8;
        this.w = this.ecParams.getCurve().getFieldSize() / 2 - 1;
    }

    private byte[] kdf(ECPoint eCPoint0, byte[] arr_b, byte[] arr_b1, int v) {
        int v1 = this.digest.getDigestSize() * 8;
        byte[] arr_b2 = new byte[this.digest.getDigestSize()];
        byte[] arr_b3 = new byte[(v + 7) / 8];
        int v3 = 1;
        int v4 = 0;
        for(int v2 = 1; v2 <= (v + v1 - 1) / v1; ++v2) {
            ECFieldElement eCFieldElement0 = eCPoint0.getAffineXCoord();
            this.addFieldElement(this.digest, eCFieldElement0);
            ECFieldElement eCFieldElement1 = eCPoint0.getAffineYCoord();
            this.addFieldElement(this.digest, eCFieldElement1);
            this.digest.update(arr_b, 0, arr_b.length);
            this.digest.update(arr_b1, 0, arr_b1.length);
            this.digest.update(((byte)(v3 >> 24)));
            this.digest.update(((byte)(v3 >> 16)));
            this.digest.update(((byte)(v3 >> 8)));
            this.digest.update(((byte)v3));
            this.digest.doFinal(arr_b2, 0);
            System.arraycopy(arr_b2, 0, arr_b3, v4, (arr_b2.length + v4 >= arr_b3.length ? arr_b3.length - v4 : arr_b2.length));
            v4 += arr_b2.length;
            ++v3;
        }
        return arr_b3;
    }

    private BigInteger reduce(BigInteger bigInteger0) {
    }
}

