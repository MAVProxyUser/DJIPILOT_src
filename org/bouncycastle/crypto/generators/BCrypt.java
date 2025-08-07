package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;

public final class BCrypt {
    private static final int[] KP;
    private static final int[] KS0;
    private static final int[] KS1;
    private static final int[] KS2;
    private static final int[] KS3;
    private static final int[] MAGIC_STRING;
    static final int MAGIC_STRING_LENGTH;
    static final int MAX_COST;
    static final int MAX_PASSWORD_BYTES;
    static final int MIN_COST;
    private final int[] P;
    private static final int P_SZ;
    private static final int ROUNDS;
    private final int[] S;
    static final int SALT_SIZE_BYTES;
    private static final int SBOX_SK;
    private static final int SBOX_SK2;
    private static final int SBOX_SK3;

    static {
    }

    private int F(int v) {
        return (this.S[v >>> 24] + this.S[(v >>> 16 & 0xFF) + 0x100] ^ this.S[(v >>> 8 & 0xFF) + 0x200]) + this.S[(v & 0xFF) + 0x300];
    }

    private final void cyclicXorKey(byte[] arr_b) {
    }

    private final byte[] deriveRawKey(int v, byte[] arr_b, byte[] arr_b1) {
        if(arr_b.length == 16) {
            if(v >= 4 && v <= 0x1F) {
                if(arr_b1.length == 0) {
                    arr_b1 = new byte[4];
                }
                this.initState();
                int[] arr_v = new int[4];
                Pack.bigEndianToInt(arr_b, 0, arr_v);
                int[] arr_v1 = new int[arr_b.length];
                arr_v1[0] = arr_v[2];
                arr_v1[1] = arr_v[3];
                arr_v1[2] = arr_v[0];
                arr_v1[3] = arr_v[1];
                this.cyclicXorKey(arr_b1);
                this.processTableWithSalt(this.P, arr_v, 0, 0);
                Arrays.fill(arr_v, 0);
                this.processTableWithSalt(this.S, arr_v1, this.P[this.P.length - 2], this.P[this.P.length - 1]);
                Arrays.fill(arr_v1, 0);
                for(int v1 = 0; v1 != 1 << v; ++v1) {
                    this.cyclicXorKey(arr_b1);
                    this.processTable(0, 0, this.P);
                    this.processTable(this.P[16], this.P[17], this.S);
                    this.cyclicXorKey(arr_b);
                    this.processTable(0, 0, this.P);
                    this.processTable(this.P[16], this.P[17], this.S);
                }
                return this.encryptMagicString();
            }
            throw new IllegalArgumentException("Illegal cost factor: 4 - 31 expected.");
        }
        throw new DataLengthException("Invalid salt size: 16 bytes expected.");
    }

    private byte[] encryptMagicString() {
    }

    public static byte[] generate(byte[] arr_b, byte[] arr_b1, int v) {
    }

    private void initState() {
        System.arraycopy(BCrypt.KS0, 0, this.S, 0, 0x100);
        System.arraycopy(BCrypt.KS1, 0, this.S, 0x100, 0x100);
        System.arraycopy(BCrypt.KS2, 0, this.S, 0x200, 0x100);
        System.arraycopy(BCrypt.KS3, 0, this.S, 0x300, 0x100);
        System.arraycopy(BCrypt.KP, 0, this.P, 0, 18);
    }

    private void processTable(int v, int v1, int[] arr_v) {
    }

    private void processTableWithSalt(int[] arr_v, int[] arr_v1, int v, int v1) {
    }
}

