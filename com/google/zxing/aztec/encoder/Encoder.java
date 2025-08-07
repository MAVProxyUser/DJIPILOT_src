package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.reedsolomon.GenericGF;

public final class Encoder {
    public static final int DEFAULT_AZTEC_LAYERS;
    public static final int DEFAULT_EC_PERCENT;
    private static final int MAX_NB_BITS;
    private static final int MAX_NB_BITS_COMPACT;
    private static final int[] WORD_SIZE;

    static {
    }

    private static int[] bitsToWords(BitArray bitArray0, int v, int v1) {
    }

    private static void drawBullsEye(BitMatrix bitMatrix0, int v, int v1) {
    }

    private static void drawModeMessage(BitMatrix bitMatrix0, boolean z, int v, BitArray bitArray0) {
    }

    public static AztecCode encode(byte[] arr_b) {
    }

    public static AztecCode encode(byte[] arr_b, int v, int v1) {
        int v16;
        BitArray bitArray1;
        int v9;
        int v8;
        int v7;
        boolean z;
        BitArray bitArray0 = new HighLevelEncoder(arr_b).encode();
        int v2 = 11;
        int v3 = bitArray0.getSize() * v / 100 + 11;
        int v4 = bitArray0.getSize() + v3;
        int v5 = 0x20;
        if(v1 != 0) {
            z = v1 < 0;
            v7 = Math.abs(v1);
            if(z) {
                v5 = 4;
            }
            if(v7 <= v5) {
                v8 = Encoder.totalBitsInLayer(v7, z);
                v9 = Encoder.WORD_SIZE[v7];
                bitArray1 = Encoder.stuffBits(bitArray0, v9);
                if(bitArray1.getSize() + v3 <= v8 - v8 % v9) {
                    if(!z || bitArray1.getSize() <= v9 << 6) {
                        goto label_37;
                    }
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
            throw new IllegalArgumentException(String.format("Illegal value %s for layers", v1));
        }
        BitArray bitArray2 = null;
        v9 = 0;
        int v10 = 0;
        while(v10 <= 0x20) {
            boolean z1 = v10 <= 3;
            int v11 = z1 ? v10 + 1 : v10;
            int v12 = Encoder.totalBitsInLayer(v11, z1);
            if(v4 <= v12) {
                int[] arr_v = Encoder.WORD_SIZE;
                if(v9 != arr_v[v11]) {
                    v9 = arr_v[v11];
                    bitArray2 = Encoder.stuffBits(bitArray0, v9);
                }
                if((z1) && bitArray2.getSize() > v9 << 6 || bitArray2.getSize() + v3 > v12 - v12 % v9) {
                    goto label_113;
                }
                bitArray1 = bitArray2;
                z = z1;
                v7 = v11;
                v8 = v12;
            label_37:
                BitArray bitArray3 = Encoder.generateCheckWords(bitArray1, v8, v9);
                int v13 = bitArray1.getSize() / v9;
                BitArray bitArray4 = Encoder.generateModeMessage(z, v7, v13);
                if(!z) {
                    v2 = 14;
                }
                int v14 = v2 + (v7 << 2);
                int[] arr_v1 = new int[v14];
                if(z) {
                    for(int v15 = 0; v15 < arr_v1.length; ++v15) {
                        arr_v1[v15] = v15;
                    }
                    v16 = v14;
                }
                else {
                    v16 = v14 + 1 + (v14 / 2 - 1) / 15 * 2;
                    for(int v17 = 0; v17 < v14 / 2; ++v17) {
                        int v18 = v17 / 15 + v17;
                        arr_v1[v14 / 2 - v17 - 1] = v16 / 2 - v18 - 1;
                        arr_v1[v14 / 2 + v17] = v18 + v16 / 2 + 1;
                    }
                }
                BitMatrix bitMatrix0 = new BitMatrix(v16);
                int v20 = 0;
                for(int v19 = 0; v19 < v7; ++v19) {
                    int v21 = (v7 - v19 << 2) + (z ? 9 : 12);
                    int v22 = 0;
                    for(int v6 = 0; v22 < v21; v6 = 0) {
                        while(v6 < 2) {
                            if(bitArray3.get(v20 + (v22 << 1) + v6)) {
                                bitMatrix0.set(arr_v1[(v19 << 1) + v6], arr_v1[(v19 << 1) + v22]);
                            }
                            if(bitArray3.get((v21 << 1) + v20 + (v22 << 1) + v6)) {
                                bitMatrix0.set(arr_v1[(v19 << 1) + v22], arr_v1[v14 - 1 - (v19 << 1) - v6]);
                            }
                            if(bitArray3.get((v21 << 2) + v20 + (v22 << 1) + v6)) {
                                int v23 = v14 - 1 - (v19 << 1);
                                bitMatrix0.set(arr_v1[v23 - v6], arr_v1[v23 - v22]);
                            }
                            if(bitArray3.get(v21 * 6 + v20 + (v22 << 1) + v6)) {
                                bitMatrix0.set(arr_v1[v14 - 1 - (v19 << 1) - v22], arr_v1[(v19 << 1) + v6]);
                            }
                            ++v6;
                        }
                        ++v22;
                    }
                    v20 += v21 << 3;
                }
                Encoder.drawModeMessage(bitMatrix0, z, v16, bitArray4);
                if(z) {
                    Encoder.drawBullsEye(bitMatrix0, v16 / 2, 5);
                }
                else {
                    Encoder.drawBullsEye(bitMatrix0, v16 / 2, 7);
                    int v24 = 0;
                    for(int v25 = 0; v24 < v14 / 2 - 1; v25 += 16) {
                        for(int v26 = v16 / 2 & 1; v26 < v16; v26 += 2) {
                            int v27 = v16 / 2 - v25;
                            bitMatrix0.set(v27, v26);
                            int v28 = v16 / 2 + v25;
                            bitMatrix0.set(v28, v26);
                            bitMatrix0.set(v26, v27);
                            bitMatrix0.set(v26, v28);
                        }
                        v24 += 15;
                    }
                }
                AztecCode aztecCode0 = new AztecCode();
                aztecCode0.setCompact(z);
                aztecCode0.setSize(v16);
                aztecCode0.setLayers(v7);
                aztecCode0.setCodeWords(v13);
                aztecCode0.setMatrix(bitMatrix0);
                return aztecCode0;
            }
        label_113:
            ++v10;
        }
        throw new IllegalArgumentException("Data too large for an Aztec code");
    }

    private static BitArray generateCheckWords(BitArray bitArray0, int v, int v1) {
    }

    static BitArray generateModeMessage(boolean z, int v, int v1) {
    }

    private static GenericGF getGF(int v) {
    }

    static BitArray stuffBits(BitArray bitArray0, int v) {
    }

    private static int totalBitsInLayer(int v, boolean z) {
    }
}

