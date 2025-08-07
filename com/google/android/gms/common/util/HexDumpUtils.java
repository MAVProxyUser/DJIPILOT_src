package com.google.android.gms.common.util;

public final class HexDumpUtils {
    public static String dump(byte[] arr_b, int v, int v1, boolean z) {
        if(arr_b != null && arr_b.length != 0 && v >= 0 && v1 > 0 && v + v1 <= arr_b.length) {
            StringBuilder stringBuilder0 = new StringBuilder((z ? 75 : 57) * ((v1 + 15) / 16));
            int v2 = v;
            int v3 = v1;
            int v4 = 0;
            int v5 = 0;
            while(v3 > 0) {
                switch(v4) {
                    case 0: {
                        if(v1 < 0x10000) {
                            stringBuilder0.append(String.format("%04X:", v2));
                        }
                        else {
                            stringBuilder0.append(String.format("%08X:", v2));
                        }
                        v5 = v2;
                        break;
                    }
                    case 8: {
                        stringBuilder0.append(" -");
                    }
                }
                stringBuilder0.append(String.format(" %02X", ((int)(arr_b[v2] & 0xFF))));
                --v3;
                ++v4;
                if((z) && (v4 == 16 || v3 == 0)) {
                    if(16 - v4 > 0) {
                        for(int v6 = 0; v6 < 16 - v4; ++v6) {
                            stringBuilder0.append("   ");
                        }
                    }
                    if(16 - v4 >= 8) {
                        stringBuilder0.append("  ");
                    }
                    stringBuilder0.append("  ");
                    for(int v7 = 0; v7 < v4; ++v7) {
                        int v8 = (char)arr_b[v5 + v7];
                        if(v8 < 0x20 || v8 > 0x7E) {
                            v8 = 46;
                        }
                        stringBuilder0.append(((char)v8));
                    }
                }
                if(v4 == 16 || v3 == 0) {
                    stringBuilder0.append('\n');
                    v4 = 0;
                }
                ++v2;
            }
            return stringBuilder0.toString();
        }
        return null;
    }
}

