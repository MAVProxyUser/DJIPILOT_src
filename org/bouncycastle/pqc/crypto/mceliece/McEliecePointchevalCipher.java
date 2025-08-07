package org.bouncycastle.pqc.crypto.mceliece;

import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.pqc.crypto.MessageEncryptor;

public class McEliecePointchevalCipher implements MessageEncryptor {
    public static final String OID;
    private boolean forEncryption;
    private int k;
    McElieceCCA2KeyParameters key;
    private Digest messDigest;
    private int n;
    private SecureRandom sr;
    private int t;

    protected int decryptOutputSize(int v) {
        return 0;
    }

    protected int encryptOutputSize(int v) {
    }

    public int getKeySize(McElieceCCA2KeyParameters mcElieceCCA2KeyParameters0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.pqc.crypto.MessageEncryptor
    public void init(boolean z, CipherParameters cipherParameters0) {
        this.forEncryption = z;
        if(z) {
            if((cipherParameters0 instanceof ParametersWithRandom)) {
                this.sr = ((ParametersWithRandom)cipherParameters0).getRandom();
                this.key = (McElieceCCA2PublicKeyParameters)((ParametersWithRandom)cipherParameters0).getParameters();
            }
            else {
                this.sr = new SecureRandom();
                this.key = (McElieceCCA2PublicKeyParameters)cipherParameters0;
            }
            this.initCipherEncrypt(((McElieceCCA2PublicKeyParameters)this.key));
            return;
        }
        this.key = (McElieceCCA2PrivateKeyParameters)cipherParameters0;
        this.initCipherDecrypt(((McElieceCCA2PrivateKeyParameters)this.key));
    }

    public void initCipherDecrypt(McElieceCCA2PrivateKeyParameters mcElieceCCA2PrivateKeyParameters0) {
        this.messDigest = Utils.getDigest(mcElieceCCA2PrivateKeyParameters0.getDigest());
        this.n = mcElieceCCA2PrivateKeyParameters0.getN();
        this.k = mcElieceCCA2PrivateKeyParameters0.getK();
        this.t = mcElieceCCA2PrivateKeyParameters0.getT();
    }

    public void initCipherEncrypt(McElieceCCA2PublicKeyParameters mcElieceCCA2PublicKeyParameters0) {
    }

    @Override  // org.bouncycastle.pqc.crypto.MessageEncryptor
    public byte[] messageDecrypt(byte[] arr_b) throws InvalidCipherTextException {
    }

    @Override  // org.bouncycastle.pqc.crypto.MessageEncryptor
    public byte[] messageEncrypt(byte[] arr_b) {
    }
}

