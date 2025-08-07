package org.bouncycastle.crypto.kems;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.KeyEncapsulation;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.math.ec.ECMultiplier;
import org.bouncycastle.math.ec.FixedPointCombMultiplier;

public class ECIESKeyEncapsulation implements KeyEncapsulation {
    private boolean CofactorMode;
    private static final BigInteger ONE;
    private boolean OldCofactorMode;
    private boolean SingleHashMode;
    private DerivationFunction kdf;
    private ECKeyParameters key;
    private SecureRandom rnd;

    static {
    }

    public ECIESKeyEncapsulation(DerivationFunction derivationFunction0, SecureRandom secureRandom0) {
    }

    public ECIESKeyEncapsulation(DerivationFunction derivationFunction0, SecureRandom secureRandom0, boolean z, boolean z1, boolean z2) {
    }

    protected ECMultiplier createBasePointMultiplier() {
        return new FixedPointCombMultiplier();
    }

    public CipherParameters decrypt(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.KeyEncapsulation
    public CipherParameters decrypt(byte[] arr_b, int v, int v1, int v2) throws IllegalArgumentException {
    }

    protected KeyParameter deriveKey(int v, byte[] arr_b, byte[] arr_b1) {
    }

    public CipherParameters encrypt(byte[] arr_b, int v) {
        return this.encrypt(arr_b, 0, v);
    }

    @Override  // org.bouncycastle.crypto.KeyEncapsulation
    public CipherParameters encrypt(byte[] arr_b, int v, int v1) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.KeyEncapsulation
    public void init(CipherParameters cipherParameters0) throws IllegalArgumentException {
    }
}

