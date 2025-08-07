package org.bouncycastle.crypto.prng.drbg;

import java.math.BigInteger;
import org.bouncycastle.asn1.nist.NISTNamedCurves;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.prng.EntropySource;
import org.bouncycastle.math.ec.ECCurve.Fp;
import org.bouncycastle.math.ec.ECMultiplier;
import org.bouncycastle.math.ec.ECPoint;

public class DualECSP800DRBG implements SP80090DRBG {
    private static final int MAX_ADDITIONAL_INPUT;
    private static final int MAX_ENTROPY_LENGTH;
    private static final int MAX_PERSONALIZATION_STRING;
    private static final long RESEED_MAX;
    private ECPoint _P;
    private ECPoint _Q;
    private Fp _curve;
    private Digest _digest;
    private EntropySource _entropySource;
    private ECMultiplier _fixedPointMultiplier;
    private int _outlen;
    private long _reseedCounter;
    private byte[] _s;
    private int _sLength;
    private int _securityStrength;
    private int _seedlen;
    private static final DualECPoints[] nistPoints;
    private static final BigInteger p256_Px;
    private static final BigInteger p256_Py;
    private static final BigInteger p256_Qx;
    private static final BigInteger p256_Qy;
    private static final BigInteger p384_Px;
    private static final BigInteger p384_Py;
    private static final BigInteger p384_Qx;
    private static final BigInteger p384_Qy;
    private static final BigInteger p521_Px;
    private static final BigInteger p521_Py;
    private static final BigInteger p521_Qx;
    private static final BigInteger p521_Qy;

    static {
        DualECSP800DRBG.p256_Px = new BigInteger("6b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296", 16);
        DualECSP800DRBG.p256_Py = new BigInteger("4fe342e2fe1a7f9b8ee7eb4a7c0f9e162bce33576b315ececbb6406837bf51f5", 16);
        DualECSP800DRBG.p256_Qx = new BigInteger("c97445f45cdef9f0d3e05e1e585fc297235b82b5be8ff3efca67c59852018192", 16);
        DualECSP800DRBG.p256_Qy = new BigInteger("b28ef557ba31dfcbdd21ac46e2a91e3c304f44cb87058ada2cb815151e610046", 16);
        DualECSP800DRBG.p384_Px = new BigInteger("aa87ca22be8b05378eb1c71ef320ad746e1d3b628ba79b9859f741e082542a385502f25dbf55296c3a545e3872760ab7", 16);
        DualECSP800DRBG.p384_Py = new BigInteger("3617de4a96262c6f5d9e98bf9292dc29f8f41dbd289a147ce9da3113b5f0b8c00a60b1ce1d7e819d7a431d7c90ea0e5f", 16);
        DualECSP800DRBG.p384_Qx = new BigInteger("8e722de3125bddb05580164bfe20b8b432216a62926c57502ceede31c47816edd1e89769124179d0b695106428815065", 16);
        DualECSP800DRBG.p384_Qy = new BigInteger("023b1660dd701d0839fd45eec36f9ee7b32e13b315dc02610aa1b636e346df671f790f84c5e09b05674dbb7e45c803dd", 16);
        DualECSP800DRBG.p521_Px = new BigInteger("c6858e06b70404e9cd9e3ecb662395b4429c648139053fb521f828af606b4d3dbaa14b5e77efe75928fe1dc127a2ffa8de3348b3c1856a429bf97e7e31c2e5bd66", 16);
        DualECSP800DRBG.p521_Py = new BigInteger("11839296a789a3bc0045c8a5fb42c7d1bd998f54449579b446817afbd17273e662c97ee72995ef42640c550b9013fad0761353c7086a272c24088be94769fd16650", 16);
        DualECSP800DRBG.p521_Qx = new BigInteger("1b9fa3e518d683c6b65763694ac8efbaec6fab44f2276171a42726507dd08add4c3b3f4c1ebc5b1222ddba077f722943b24c3edfa0f85fe24d0c8c01591f0be6f63", 16);
        DualECSP800DRBG.p521_Qy = new BigInteger("1f3bdba585295d9a1110d1df1f9430ef8442c5018976ff3437ef91b81dc0b8132c8d5c39c32d0e004a3092b7d327c0e7a4d26d2c7b69b58f9066652911e457779de", 16);
        DualECSP800DRBG.nistPoints = new DualECPoints[3];
        Fp eCCurve$Fp0 = (Fp)NISTNamedCurves.getByName("P-256").getCurve();
        DualECSP800DRBG.nistPoints[0] = new DualECPoints(0x80, eCCurve$Fp0.createPoint(DualECSP800DRBG.p256_Px, DualECSP800DRBG.p256_Py), eCCurve$Fp0.createPoint(DualECSP800DRBG.p256_Qx, DualECSP800DRBG.p256_Qy), 1);
        Fp eCCurve$Fp1 = (Fp)NISTNamedCurves.getByName("P-384").getCurve();
        DualECSP800DRBG.nistPoints[1] = new DualECPoints(0xC0, eCCurve$Fp1.createPoint(DualECSP800DRBG.p384_Px, DualECSP800DRBG.p384_Py), eCCurve$Fp1.createPoint(DualECSP800DRBG.p384_Qx, DualECSP800DRBG.p384_Qy), 1);
        Fp eCCurve$Fp2 = (Fp)NISTNamedCurves.getByName("P-521").getCurve();
        DualECSP800DRBG.nistPoints[2] = new DualECPoints(0x100, eCCurve$Fp2.createPoint(DualECSP800DRBG.p521_Px, DualECSP800DRBG.p521_Py), eCCurve$Fp2.createPoint(DualECSP800DRBG.p521_Qx, DualECSP800DRBG.p521_Qy), 1);
    }

    public DualECSP800DRBG(Digest digest0, int v, EntropySource entropySource0, byte[] arr_b, byte[] arr_b1) {
    }

    public DualECSP800DRBG(DualECPoints[] arr_dualECPoints, Digest digest0, int v, EntropySource entropySource0, byte[] arr_b, byte[] arr_b1) {
    }

    @Override  // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public int generate(byte[] arr_b, byte[] arr_b1, boolean z) {
    }

    @Override  // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public int getBlockSize() {
    }

    private byte[] getEntropy() {
    }

    private BigInteger getScalarMultipleXCoord(ECPoint eCPoint0, BigInteger bigInteger0) {
    }

    private byte[] pad8(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public void reseed(byte[] arr_b) {
    }

    private byte[] xor(byte[] arr_b, byte[] arr_b1) {
    }
}

