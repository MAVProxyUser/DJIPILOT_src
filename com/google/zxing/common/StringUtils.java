package com.google.zxing.common;

import com.google.zxing.DecodeHintType;
import java.util.Map;

public final class StringUtils {
    private static final boolean ASSUME_SHIFT_JIS;
    private static final String EUC_JP;
    public static final String GB2312;
    private static final String ISO88591;
    private static final String PLATFORM_DEFAULT_ENCODING;
    public static final String SHIFT_JIS;
    private static final String UTF8;

    static {
    }

    public static String guessEncoding(byte[] arr_b, Map map0) {
        byte[] arr_b1 = arr_b;
        if(map0 != null && (map0.containsKey(DecodeHintType.CHARACTER_SET))) {
            return map0.get(DecodeHintType.CHARACTER_SET).toString();
        }
        int v = arr_b1.length;
        int v1 = 0;
        int v2 = arr_b1.length <= 3 || arr_b1[0] != -17 || arr_b1[1] != -69 || arr_b1[2] != -65 ? 0 : 1;
        int v3 = 0;
        int v4 = 0;
        int v5 = 1;
        int v6 = 1;
        int v7 = 1;
        int v8 = 0;
        int v9 = 0;
        int v10 = 0;
        int v11 = 0;
        int v12 = 0;
        int v13 = 0;
        int v14 = 0;
        int v15 = 0;
        int v16 = 0;
        while(v4 < v && (v5 != 0 || v6 != 0 || v7 != 0)) {
            int v17 = arr_b1[v4] & 0xFF;
            if(v7 != 0) {
                if(v8 <= 0) {
                    if((v17 & 0x80) != 0) {
                        if((v17 & 0x40) == 0) {
                            v7 = 0;
                        }
                        else {
                            ++v8;
                            if((v17 & 0x20) == 0) {
                                ++v10;
                            }
                            else {
                                ++v8;
                                if((v17 & 16) == 0) {
                                    ++v11;
                                }
                                else {
                                    ++v8;
                                    if((v17 & 8) == 0) {
                                        ++v12;
                                    }
                                    else {
                                        v7 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
                else if((v17 & 0x80) != 0) {
                    --v8;
                }
                else {
                    v7 = 0;
                }
            }
            if(v5 != 0) {
                if(v17 > 0x7F && v17 < 0xA0) {
                    v5 = 0;
                }
                else if(v17 > 0x9F) {
                    if(v17 >= 0xC0) {
                        switch(v17) {
                            case 0xD7: 
                            case 0xF7: {
                                ++v14;
                            }
                        }
                    }
                    else {
                        ++v14;
                    }
                }
            }
            if(v6 != 0) {
                if(v9 <= 0) {
                    switch(v17) {
                        case 0x80: 
                        case 0xA0: {
                            v6 = 0;
                            break;
                        }
                        default: {
                            if(v17 > 0xEF) {
                                v6 = 0;
                            }
                            else if(v17 > 0xA0 && v17 < 0xE0) {
                                ++v3;
                                if(v16 + 1 > v13) {
                                    v13 = v16 + 1;
                                    v16 = v13;
                                }
                                else {
                                    ++v16;
                                }
                                v15 = 0;
                            }
                            else {
                                if(v17 > 0x7F) {
                                    ++v9;
                                    if(v15 + 1 > v1) {
                                        v1 = v15 + 1;
                                        v15 = v1;
                                    }
                                    else {
                                        ++v15;
                                    }
                                }
                                else {
                                    v15 = 0;
                                }
                                v16 = 0;
                            }
                        }
                    }
                }
                else if(v17 >= 0x40 && v17 != 0x7F && v17 <= 0xFC) {
                    --v9;
                }
                else {
                    v6 = 0;
                }
            }
            ++v4;
            arr_b1 = arr_b;
        }
        if(v7 != 0 && v8 > 0) {
            v7 = 0;
        }
        if(v6 != 0 && v9 > 0) {
            v6 = 0;
        }
        if(v7 != 0 && (v2 != 0 || v10 + v11 + v12 > 0)) {
            return "UTF8";
        }
        if(v6 != 0 && ((StringUtils.ASSUME_SHIFT_JIS) || v13 >= 3 || v1 >= 3)) {
            return "SJIS";
        }
        if(v5 != 0 && v6 != 0) {
            return (v13 != 2 || v3 != 2) && v14 * 10 < v ? "ISO8859_1" : "SJIS";
        }
        if(v5 != 0) {
            return "ISO8859_1";
        }
        if(v6 != 0) {
            return "SJIS";
        }
        return v7 == 0 ? StringUtils.PLATFORM_DEFAULT_ENCODING : "UTF8";
    }
}

