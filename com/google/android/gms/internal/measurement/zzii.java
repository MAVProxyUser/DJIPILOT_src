package com.google.android.gms.internal.measurement;

final class zzii extends zzif {
    @Override  // com.google.android.gms.internal.measurement.zzif
    final int zza(int v, byte[] arr_b, int v1, int v2) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzif
    final int zza(CharSequence charSequence0, byte[] arr_b, int v, int v1) {
        int v2 = charSequence0.length();
        int v3 = v1 + v;
        int v4;
        for(v4 = 0; v4 < v2; ++v4) {
            int v5 = v4 + v;
            if(v5 >= v3) {
                break;
            }
            int v6 = charSequence0.charAt(v4);
            if(v6 >= 0x80) {
                break;
            }
            arr_b[v5] = (byte)v6;
        }
        if(v4 == v2) {
            return v + v2;
        }
        int v7 = v + v4;
        while(v4 < v2) {
            int v8 = charSequence0.charAt(v4);
            if(v8 < 0x80 && v7 < v3) {
                arr_b[v7] = (byte)v8;
                ++v7;
            }
            else if(v8 < 0x800 && v7 <= v3 - 2) {
                int v9 = v7 + 1;
                arr_b[v7] = (byte)(v8 >>> 6 | 960);
                v7 = v9 + 1;
                arr_b[v9] = (byte)(v8 & 0x3F | 0x80);
            }
            else if((v8 < 0xD800 || 0xDFFF < v8) && v7 <= v3 - 3) {
                arr_b[v7] = (byte)(v8 >>> 12 | 480);
                arr_b[v7 + 1] = (byte)(v8 >>> 6 & 0x3F | 0x80);
                arr_b[v7 + 2] = (byte)(v8 & 0x3F | 0x80);
                v7 += 3;
            }
            else {
                if(v7 > v3 - 4) {
                    goto label_52;
                }
                if(v4 + 1 == charSequence0.length()) {
                    throw new zzih(v4 - 1, v2);
                }
                int v10 = charSequence0.charAt(v4 + 1);
                if(!Character.isSurrogatePair(((char)v8), ((char)v10))) {
                    ++v4;
                    throw new zzih(v4 - 1, v2);
                }
                int v11 = Character.toCodePoint(((char)v8), ((char)v10));
                arr_b[v7] = (byte)(v11 >>> 18 | 0xF0);
                int v12 = v7 + 2;
                arr_b[v7 + 1] = (byte)(v11 >>> 12 & 0x3F | 0x80);
                arr_b[v12] = (byte)(v11 >>> 6 & 0x3F | 0x80);
                v7 = v12 + 2;
                arr_b[v12 + 1] = (byte)(v11 & 0x3F | 0x80);
                ++v4;
            }
            ++v4;
            continue;
        label_52:
            if(0xD800 <= v8 && v8 <= 0xDFFF && (v4 + 1 == charSequence0.length() || !Character.isSurrogatePair(((char)v8), charSequence0.charAt(v4 + 1)))) {
                throw new zzih(v4, v2);
            }
            throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char)v8) + " at index " + v7);
        }
        return v7;
    }

    @Override  // com.google.android.gms.internal.measurement.zzif
    final String zzb(byte[] arr_b, int v, int v1) throws zzfo {
    }
}

