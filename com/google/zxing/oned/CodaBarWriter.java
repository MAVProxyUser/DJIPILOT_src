package com.google.zxing.oned;

public final class CodaBarWriter extends OneDimensionalCodeWriter {
    private static final char[] ALT_START_END_CHARS;
    private static final char[] CHARS_WHICH_ARE_TEN_LENGTH_EACH_AFTER_DECODED;
    private static final char DEFAULT_GUARD;
    private static final char[] START_END_CHARS;

    static {
    }

    @Override  // com.google.zxing.oned.OneDimensionalCodeWriter
    public boolean[] encode(String s) {
        int v8;
        if(s.length() < 2) {
            s = CodaBarWriter.DEFAULT_GUARD + s + CodaBarWriter.DEFAULT_GUARD;
            goto label_16;
        }
        int v = Character.toUpperCase(s.charAt(0));
        int v1 = Character.toUpperCase(s.charAt(s.length() - 1));
        boolean z = CodaBarReader.arrayContains(CodaBarWriter.START_END_CHARS, ((char)v1));
        boolean z1 = CodaBarReader.arrayContains(CodaBarWriter.ALT_START_END_CHARS, ((char)v));
        boolean z2 = CodaBarReader.arrayContains(CodaBarWriter.ALT_START_END_CHARS, ((char)v1));
        if(CodaBarReader.arrayContains(CodaBarWriter.START_END_CHARS, ((char)v))) {
            if(z) {
                goto label_16;
            }
            throw new IllegalArgumentException("Invalid start/end guards: " + s);
        }
        if(z1) {
            if(z2) {
                goto label_16;
            }
            throw new IllegalArgumentException("Invalid start/end guards: " + s);
        }
        if(!z && !z2) {
            s = CodaBarWriter.DEFAULT_GUARD + s + CodaBarWriter.DEFAULT_GUARD;
        label_16:
            int v2 = 1;
            int v3 = 20;
            while(v2 < s.length() - 1) {
                if(!Character.isDigit(s.charAt(v2))) {
                    switch(s.charAt(v2)) {
                        case 36: 
                        case 45: {
                            goto label_25;
                        }
                    }
                    if(CodaBarReader.arrayContains(CodaBarWriter.CHARS_WHICH_ARE_TEN_LENGTH_EACH_AFTER_DECODED, s.charAt(v2))) {
                        v3 += 10;
                        goto label_26;
                    }
                    throw new IllegalArgumentException("Cannot encode : \'" + s.charAt(v2) + '\'');
                }
            label_25:
                v3 += 9;
            label_26:
                ++v2;
            }
            boolean[] arr_z = new boolean[v3 + (s.length() - 1)];
            int v4 = 0;
            int v5 = 0;
            while(v4 < s.length()) {
                int v6 = Character.toUpperCase(s.charAt(v4));
                if(v4 == 0 || v4 == s.length() - 1) {
                    switch(v6) {
                        case 42: {
                            v6 = 67;
                            break;
                        }
                        case 69: {
                            v6 = 68;
                            break;
                        }
                        case 78: {
                            v6 = 66;
                            break;
                        }
                        case 84: {
                            v6 = 65;
                        }
                    }
                }
                int v7 = 0;
                while(v7 < CodaBarReader.ALPHABET.length) {
                    if(v6 == CodaBarReader.ALPHABET[v7]) {
                        v8 = CodaBarReader.CHARACTER_ENCODINGS[v7];
                        goto label_52;
                    }
                    ++v7;
                }
                v8 = 0;
            label_52:
                int v9 = v5;
                int v10 = 0;
                int v11 = 1;
            alab1:
                while(true) {
                    int v12 = 0;
                    while(true) {
                    label_56:
                        if(v10 >= 7) {
                            break alab1;
                        }
                        arr_z[v9] = v11;
                        ++v9;
                        if((v8 >> 6 - v10 & 1) != 0 && v12 != 1) {
                            ++v12;
                            goto label_56;
                        }
                        v11 ^= 1;
                        ++v10;
                        break;
                    }
                }
                if(v4 < s.length() - 1) {
                    arr_z[v9] = false;
                    ++v9;
                }
                v5 = v9;
                ++v4;
            }
            return arr_z;
        }
        throw new IllegalArgumentException("Invalid start/end guards: " + s);
    }
}

