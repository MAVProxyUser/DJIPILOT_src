package org.bouncycastle.pqc.crypto.mceliece;

import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.pqc.crypto.MessageEncryptor;
import org.bouncycastle.pqc.math.linearalgebra.GF2Matrix;
import org.bouncycastle.pqc.math.linearalgebra.GF2Vector;
import org.bouncycastle.pqc.math.linearalgebra.GF2mField;
import org.bouncycastle.pqc.math.linearalgebra.GoppaCode;
import org.bouncycastle.pqc.math.linearalgebra.Permutation;
import org.bouncycastle.pqc.math.linearalgebra.PolynomialGF2mSmallM;

public class McElieceCipher implements MessageEncryptor {
    public static final String OID;
    public int cipherTextSize;
    private boolean forEncryption;
    private int k;
    private McElieceKeyParameters key;
    public int maxPlainTextSize;
    private int n;
    private SecureRandom sr;
    private int t;

    private byte[] computeMessage(GF2Vector gF2Vector0) throws InvalidCipherTextException {
    }

    private GF2Vector computeMessageRepresentative(byte[] arr_b) {
        byte[] arr_b1 = new byte[this.maxPlainTextSize + ((this.k & 7) == 0 ? 0 : 1)];
        System.arraycopy(arr_b, 0, arr_b1, 0, arr_b.length);
        arr_b1[arr_b.length] = 1;
        return GF2Vector.OS2VP(this.k, arr_b1);
    }

    public int getKeySize(McElieceKeyParameters mcElieceKeyParameters0) {
        if((mcElieceKeyParameters0 instanceof McEliecePublicKeyParameters)) {
            return ((McEliecePublicKeyParameters)mcElieceKeyParameters0).getN();
        }
        if((mcElieceKeyParameters0 instanceof McEliecePrivateKeyParameters)) {
            return ((McEliecePrivateKeyParameters)mcElieceKeyParameters0).getN();
        }
        throw new IllegalArgumentException("unsupported type");
    }

    @Override  // org.bouncycastle.pqc.crypto.MessageEncryptor
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    public void initCipherDecrypt(McEliecePrivateKeyParameters mcEliecePrivateKeyParameters0) {
    }

    public void initCipherEncrypt(McEliecePublicKeyParameters mcEliecePublicKeyParameters0) {
    }

    @Override  // org.bouncycastle.pqc.crypto.MessageEncryptor
    public byte[] messageDecrypt(byte[] arr_b) throws InvalidCipherTextException {
        if(!this.forEncryption) {
            GF2Vector gF2Vector0 = GF2Vector.OS2VP(this.n, arr_b);
            GF2mField gF2mField0 = ((McEliecePrivateKeyParameters)this.key).getField();
            PolynomialGF2mSmallM polynomialGF2mSmallM0 = ((McEliecePrivateKeyParameters)this.key).getGoppaPoly();
            GF2Matrix gF2Matrix0 = ((McEliecePrivateKeyParameters)this.key).getSInv();
            Permutation permutation0 = ((McEliecePrivateKeyParameters)this.key).getP1();
            Permutation permutation1 = ((McEliecePrivateKeyParameters)this.key).getP2();
            GF2Matrix gF2Matrix1 = ((McEliecePrivateKeyParameters)this.key).getH();
            PolynomialGF2mSmallM[] arr_polynomialGF2mSmallM = ((McEliecePrivateKeyParameters)this.key).getQInv();
            Permutation permutation2 = permutation0.rightMultiply(permutation1);
            GF2Vector gF2Vector1 = (GF2Vector)gF2Vector0.multiply(permutation2.computeInverse());
            GF2Vector gF2Vector2 = GoppaCode.syndromeDecode(((GF2Vector)gF2Matrix1.rightMultiply(gF2Vector1)), gF2mField0, polynomialGF2mSmallM0, arr_polynomialGF2mSmallM);
            GF2Vector gF2Vector3 = (GF2Vector)((GF2Vector)gF2Vector1.add(gF2Vector2)).multiply(permutation0);
            GF2Vector gF2Vector4 = (GF2Vector)gF2Vector2.multiply(permutation2);
            return this.computeMessage(((GF2Vector)gF2Matrix0.leftMultiply(gF2Vector3.extractRightVector(this.k))));
        }
        throw new IllegalStateException("cipher initialised for decryption");
    }

    @Override  // org.bouncycastle.pqc.crypto.MessageEncryptor
    public byte[] messageEncrypt(byte[] arr_b) {
    }
}

