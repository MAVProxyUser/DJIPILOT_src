package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;

public class ThreefishEngine implements BlockCipher {
    static final class Threefish1024Cipher extends ThreefishCipher {
        private static final int ROTATION_0_0;
        private static final int ROTATION_0_1;
        private static final int ROTATION_0_2;
        private static final int ROTATION_0_3;
        private static final int ROTATION_0_4;
        private static final int ROTATION_0_5;
        private static final int ROTATION_0_6;
        private static final int ROTATION_0_7;
        private static final int ROTATION_1_0;
        private static final int ROTATION_1_1;
        private static final int ROTATION_1_2;
        private static final int ROTATION_1_3;
        private static final int ROTATION_1_4;
        private static final int ROTATION_1_5;
        private static final int ROTATION_1_6;
        private static final int ROTATION_1_7;
        private static final int ROTATION_2_0;
        private static final int ROTATION_2_1;
        private static final int ROTATION_2_2;
        private static final int ROTATION_2_3;
        private static final int ROTATION_2_4;
        private static final int ROTATION_2_5;
        private static final int ROTATION_2_6;
        private static final int ROTATION_2_7;
        private static final int ROTATION_3_0;
        private static final int ROTATION_3_1;
        private static final int ROTATION_3_2;
        private static final int ROTATION_3_3;
        private static final int ROTATION_3_4;
        private static final int ROTATION_3_5;
        private static final int ROTATION_3_6;
        private static final int ROTATION_3_7;
        private static final int ROTATION_4_0;
        private static final int ROTATION_4_1;
        private static final int ROTATION_4_2;
        private static final int ROTATION_4_3;
        private static final int ROTATION_4_4;
        private static final int ROTATION_4_5;
        private static final int ROTATION_4_6;
        private static final int ROTATION_4_7;
        private static final int ROTATION_5_0;
        private static final int ROTATION_5_1;
        private static final int ROTATION_5_2;
        private static final int ROTATION_5_3;
        private static final int ROTATION_5_4;
        private static final int ROTATION_5_5;
        private static final int ROTATION_5_6;
        private static final int ROTATION_5_7;
        private static final int ROTATION_6_0;
        private static final int ROTATION_6_1;
        private static final int ROTATION_6_2;
        private static final int ROTATION_6_3;
        private static final int ROTATION_6_4;
        private static final int ROTATION_6_5;
        private static final int ROTATION_6_6;
        private static final int ROTATION_6_7;
        private static final int ROTATION_7_0;
        private static final int ROTATION_7_1;
        private static final int ROTATION_7_2;
        private static final int ROTATION_7_3;
        private static final int ROTATION_7_4;
        private static final int ROTATION_7_5;
        private static final int ROTATION_7_6;
        private static final int ROTATION_7_7;

        public Threefish1024Cipher(long[] arr_v, long[] arr_v1) {
        }

        @Override  // org.bouncycastle.crypto.engines.ThreefishEngine$ThreefishCipher
        void decryptBlock(long[] arr_v, long[] arr_v1) {
        }

        @Override  // org.bouncycastle.crypto.engines.ThreefishEngine$ThreefishCipher
        void encryptBlock(long[] arr_v, long[] arr_v1) {
        }
    }

    static final class Threefish256Cipher extends ThreefishCipher {
        private static final int ROTATION_0_0;
        private static final int ROTATION_0_1;
        private static final int ROTATION_1_0;
        private static final int ROTATION_1_1;
        private static final int ROTATION_2_0;
        private static final int ROTATION_2_1;
        private static final int ROTATION_3_0;
        private static final int ROTATION_3_1;
        private static final int ROTATION_4_0;
        private static final int ROTATION_4_1;
        private static final int ROTATION_5_0;
        private static final int ROTATION_5_1;
        private static final int ROTATION_6_0;
        private static final int ROTATION_6_1;
        private static final int ROTATION_7_0;
        private static final int ROTATION_7_1;

        public Threefish256Cipher(long[] arr_v, long[] arr_v1) {
        }

        @Override  // org.bouncycastle.crypto.engines.ThreefishEngine$ThreefishCipher
        void decryptBlock(long[] arr_v, long[] arr_v1) {
        }

        @Override  // org.bouncycastle.crypto.engines.ThreefishEngine$ThreefishCipher
        void encryptBlock(long[] arr_v, long[] arr_v1) {
        }
    }

    static final class Threefish512Cipher extends ThreefishCipher {
        private static final int ROTATION_0_0;
        private static final int ROTATION_0_1;
        private static final int ROTATION_0_2;
        private static final int ROTATION_0_3;
        private static final int ROTATION_1_0;
        private static final int ROTATION_1_1;
        private static final int ROTATION_1_2;
        private static final int ROTATION_1_3;
        private static final int ROTATION_2_0;
        private static final int ROTATION_2_1;
        private static final int ROTATION_2_2;
        private static final int ROTATION_2_3;
        private static final int ROTATION_3_0;
        private static final int ROTATION_3_1;
        private static final int ROTATION_3_2;
        private static final int ROTATION_3_3;
        private static final int ROTATION_4_0;
        private static final int ROTATION_4_1;
        private static final int ROTATION_4_2;
        private static final int ROTATION_4_3;
        private static final int ROTATION_5_0;
        private static final int ROTATION_5_1;
        private static final int ROTATION_5_2;
        private static final int ROTATION_5_3;
        private static final int ROTATION_6_0;
        private static final int ROTATION_6_1;
        private static final int ROTATION_6_2;
        private static final int ROTATION_6_3;
        private static final int ROTATION_7_0;
        private static final int ROTATION_7_1;
        private static final int ROTATION_7_2;
        private static final int ROTATION_7_3;

        protected Threefish512Cipher(long[] arr_v, long[] arr_v1) {
        }

        @Override  // org.bouncycastle.crypto.engines.ThreefishEngine$ThreefishCipher
        public void decryptBlock(long[] arr_v, long[] arr_v1) {
        }

        @Override  // org.bouncycastle.crypto.engines.ThreefishEngine$ThreefishCipher
        public void encryptBlock(long[] arr_v, long[] arr_v1) {
        }
    }

    static abstract class ThreefishCipher {
        protected final long[] kw;
        protected final long[] t;

        protected ThreefishCipher(long[] arr_v, long[] arr_v1) {
        }

        abstract void decryptBlock(long[] arg1, long[] arg2);

        abstract void encryptBlock(long[] arg1, long[] arg2);
    }

    public static final int BLOCKSIZE_1024;
    public static final int BLOCKSIZE_256;
    public static final int BLOCKSIZE_512;
    private static final long C_240;
    private static final int MAX_ROUNDS;
    private static int[] MOD17;
    private static int[] MOD3;
    private static int[] MOD5;
    private static int[] MOD9;
    private static final int ROUNDS_1024;
    private static final int ROUNDS_256;
    private static final int ROUNDS_512;
    private static final int TWEAK_SIZE_BYTES;
    private static final int TWEAK_SIZE_WORDS;
    private int blocksizeBytes;
    private int blocksizeWords;
    private ThreefishCipher cipher;
    private long[] currentBlock;
    private boolean forEncryption;
    private long[] kw;
    private long[] t;

    static {
    }

    public ThreefishEngine(int v) {
    }

    static int[] access$000() {
    }

    static int[] access$100() {
        return ThreefishEngine.MOD3;
    }

    static int[] access$200() {
    }

    static int[] access$300() {
    }

    public static long bytesToWord(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    public void init(boolean z, long[] arr_v, long[] arr_v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
    }

    public int processBlock(long[] arr_v, long[] arr_v1) throws DataLengthException, IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    static long rotlXor(long v, int v1, long v2) {
    }

    private void setKey(long[] arr_v) {
    }

    private void setTweak(long[] arr_v) {
        if(arr_v.length == 2) {
            long[] arr_v1 = this.t;
            arr_v1[0] = arr_v[0];
            arr_v1[1] = arr_v[1];
            arr_v1[2] = arr_v1[0] ^ arr_v1[1];
            arr_v1[3] = arr_v1[0];
            arr_v1[4] = arr_v1[1];
            return;
        }
        throw new IllegalArgumentException("Tweak must be 2 words.");
    }

    public static void wordToBytes(long v, byte[] arr_b, int v1) {
        if(v1 + 8 <= arr_b.length) {
            arr_b[v1] = (byte)(((int)v));
            arr_b[v1 + 1] = (byte)(((int)(v >> 8)));
            arr_b[v1 + 2] = (byte)(((int)(v >> 16)));
            arr_b[v1 + 3] = (byte)(((int)(v >> 24)));
            arr_b[v1 + 4] = (byte)(((int)(v >> 0x20)));
            arr_b[v1 + 5] = (byte)(((int)(v >> 40)));
            arr_b[v1 + 6] = (byte)(((int)(v >> 0x30)));
            arr_b[v1 + 7] = (byte)(((int)(v >> 56)));
            return;
        }
        throw new IllegalArgumentException();
    }

    static long xorRotr(long v, int v1, long v2) {
    }
}

