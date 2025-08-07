package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.CramerShoupKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithRandom;

public class CramerShoupCoreEngine {
    public static class CramerShoupCiphertextException extends Exception {
        private static final long serialVersionUID;

        public CramerShoupCiphertextException(String s) {
            super(s);
        }
    }

    private static final BigInteger ONE;
    private boolean forEncryption;
    private CramerShoupKeyParameters key;
    private String label;
    private SecureRandom random;

    static {
    }

    public BigInteger convertInput(byte[] arr_b, int v, int v1) {
    }

    public byte[] convertOutput(BigInteger bigInteger0) {
    }

    public BigInteger decryptBlock(CramerShoupCiphertext cramerShoupCiphertext0) throws CramerShoupCiphertextException {
    }

    public CramerShoupCiphertext encryptBlock(BigInteger bigInteger0) {
    }

    private BigInteger generateRandomElement(BigInteger bigInteger0, SecureRandom secureRandom0) {
    }

    public int getInputBlockSize() {
    }

    public int getOutputBlockSize() {
    }

    public void init(boolean z, CipherParameters cipherParameters0) {
        SecureRandom secureRandom0;
        if((cipherParameters0 instanceof ParametersWithRandom)) {
            this.key = (CramerShoupKeyParameters)((ParametersWithRandom)cipherParameters0).getParameters();
            secureRandom0 = ((ParametersWithRandom)cipherParameters0).getRandom();
        }
        else {
            this.key = (CramerShoupKeyParameters)cipherParameters0;
            secureRandom0 = null;
        }
        this.random = this.initSecureRandom(z, secureRandom0);
        this.forEncryption = z;
    }

    public void init(boolean z, CipherParameters cipherParameters0, String s) {
    }

    protected SecureRandom initSecureRandom(boolean z, SecureRandom secureRandom0) {
    }

    private boolean isValidMessage(BigInteger bigInteger0, BigInteger bigInteger1) {
        return bigInteger0.compareTo(bigInteger1) < 0;
    }
}

