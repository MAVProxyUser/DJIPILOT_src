package org.bouncycastle.crypto.prng;

import java.security.SecureRandom;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.prng.drbg.SP80090DRBG;

public class SP800SecureRandomBuilder {
    static class CTRDRBGProvider implements DRBGProvider {
        private final BlockCipher blockCipher;
        private final int keySizeInBits;
        private final byte[] nonce;
        private final byte[] personalizationString;
        private final int securityStrength;

        public CTRDRBGProvider(BlockCipher blockCipher0, int v, byte[] arr_b, byte[] arr_b1, int v1) {
        }

        @Override  // org.bouncycastle.crypto.prng.DRBGProvider
        public SP80090DRBG get(EntropySource entropySource0) {
        }
    }

    static class HMacDRBGProvider implements DRBGProvider {
        private final Mac hMac;
        private final byte[] nonce;
        private final byte[] personalizationString;
        private final int securityStrength;

        public HMacDRBGProvider(Mac mac0, byte[] arr_b, byte[] arr_b1, int v) {
        }

        @Override  // org.bouncycastle.crypto.prng.DRBGProvider
        public SP80090DRBG get(EntropySource entropySource0) {
        }
    }

    static class HashDRBGProvider implements DRBGProvider {
        private final Digest digest;
        private final byte[] nonce;
        private final byte[] personalizationString;
        private final int securityStrength;

        public HashDRBGProvider(Digest digest0, byte[] arr_b, byte[] arr_b1, int v) {
        }

        @Override  // org.bouncycastle.crypto.prng.DRBGProvider
        public SP80090DRBG get(EntropySource entropySource0) {
        }
    }

    private int entropyBitsRequired;
    private final EntropySourceProvider entropySourceProvider;
    private byte[] personalizationString;
    private final SecureRandom random;
    private int securityStrength;

    public SP800SecureRandomBuilder() {
        this(new SecureRandom(), false);
    }

    public SP800SecureRandomBuilder(SecureRandom secureRandom0, boolean z) {
    }

    public SP800SecureRandomBuilder(EntropySourceProvider entropySourceProvider0) {
    }

    public SP800SecureRandom buildCTR(BlockCipher blockCipher0, int v, byte[] arr_b, boolean z) {
    }

    public SP800SecureRandom buildHMAC(Mac mac0, byte[] arr_b, boolean z) {
    }

    public SP800SecureRandom buildHash(Digest digest0, byte[] arr_b, boolean z) {
    }

    public SP800SecureRandomBuilder setEntropyBitsRequired(int v) {
    }

    public SP800SecureRandomBuilder setPersonalizationString(byte[] arr_b) {
    }

    public SP800SecureRandomBuilder setSecurityStrength(int v) {
    }
}

