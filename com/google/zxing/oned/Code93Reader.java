package com.google.zxing.oned;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import java.util.Map;

public final class Code93Reader extends OneDReader {
    private static final char[] ALPHABET;
    static final String ALPHABET_STRING;
    private static final int ASTERISK_ENCODING;
    static final int[] CHARACTER_ENCODINGS;
    private final int[] counters;
    private final StringBuilder decodeRowResult;

    static {
    }

    private static void checkChecksums(CharSequence charSequence0) throws ChecksumException {
    }

    private static void checkOneChecksum(CharSequence charSequence0, int v, int v1) throws ChecksumException {
    }

    private static String decodeExtended(CharSequence charSequence0) throws FormatException {
        int v4;
        int v = charSequence0.length();
        StringBuilder stringBuilder0 = new StringBuilder(v);
        int v1 = 0;
        while(v1 < v) {
            int v2 = charSequence0.charAt(v1);
            if(v2 >= 97 && v2 <= 100) {
                if(v1 < v - 1) {
                    ++v1;
                    int v3 = charSequence0.charAt(v1);
                    switch(v2) {
                        case 97: {
                            if(v3 >= 65 && v3 <= 90) {
                                v4 = (char)(v3 - 0x40);
                                break;
                            }
                            throw FormatException.getFormatInstance();
                        }
                        case 98: {
                            if(v3 >= 65 && v3 <= 69) {
                                v4 = (char)(v3 - 38);
                            }
                            else if(v3 >= 70 && v3 <= 74) {
                                v4 = (char)(v3 - 11);
                            }
                            else if(v3 >= 75 && v3 <= 0x4F) {
                                v4 = (char)(v3 + 16);
                            }
                            else if(v3 >= 80 && v3 <= 83) {
                                v4 = (char)(v3 + 43);
                            }
                            else {
                                if(v3 >= 84 && v3 <= 90) {
                                    v4 = 0x7F;
                                    break;
                                }
                                throw FormatException.getFormatInstance();
                            }
                            break;
                        }
                        case 99: {
                            if(v3 >= 65 && v3 <= 0x4F) {
                                v4 = (char)(v3 - 0x20);
                            }
                            else {
                                if(v3 == 90) {
                                    v4 = 58;
                                    break;
                                }
                                throw FormatException.getFormatInstance();
                            }
                            break;
                        }
                        case 100: {
                            if(v3 < 65 || v3 > 90) {
                                throw FormatException.getFormatInstance();
                            }
                            v4 = (char)(v3 + 0x20);
                            break;
                        }
                        default: {
                            v4 = 0;
                        }
                    }
                    stringBuilder0.append(((char)v4));
                    goto label_61;
                }
                throw FormatException.getFormatInstance();
            }
            else {
                stringBuilder0.append(((char)v2));
            }
        label_61:
            ++v1;
        }
        return stringBuilder0.toString();
    }

    @Override  // com.google.zxing.oned.OneDReader
    public Result decodeRow(int v, BitArray bitArray0, Map map0) throws NotFoundException, ChecksumException, FormatException {
    }

    private int[] findAsteriskPattern(BitArray bitArray0) throws NotFoundException {
    }

    private static char patternToChar(int v) throws NotFoundException {
        for(int v1 = 0; true; ++v1) {
            int[] arr_v = Code93Reader.CHARACTER_ENCODINGS;
            if(v1 >= arr_v.length) {
                throw NotFoundException.getNotFoundInstance();
            }
            if(arr_v[v1] == v) {
                return Code93Reader.ALPHABET[v1];
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static int toPattern(int[] arr_v) {
    }
}

