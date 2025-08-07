package com.adobe.xmp.impl;

import com.adobe.xmp.XMPConst;

public class Utils implements XMPConst {
    public static final int aZd;
    public static final int aZe;
    private static boolean[] aZf;
    private static boolean[] aZg;

    static {
    }

    public static boolean IIl(String s) {
    }

    static boolean IIll(String s) {
        if(s == null) {
            return false;
        }
        int v = 0;
        int v1 = 1;
        int v2 = 0;
        while(v < s.length()) {
            if(s.charAt(v) == 45) {
                ++v2;
                if(v1 == 0) {
                    v1 = 0;
                }
                else {
                    switch(v) {
                        case 8: 
                        case 13: 
                        case 18: 
                        case 23: {
                            v1 = 1;
                            break;
                        }
                        default: {
                            v1 = 0;
                        }
                    }
                }
            }
            ++v;
        }
        return v1 != 0 && 4 == v2 && 36 == v;
    }

    static String[] IIlll(String s) {
        int v = s.indexOf(61);
        String s1 = s.substring((s.charAt(1) == 0x3F ? 2 : 1), v);
        int v1 = s.charAt(v + 1);
        int v2 = v + 2;
        int v3 = s.length() - 2;
        StringBuffer stringBuffer0 = new StringBuffer(v3 - v);
        while(v2 < v3) {
            stringBuffer0.append(s.charAt(v2));
            ++v2;
            if(s.charAt(v2) != v1) {
                continue;
            }
            ++v2;
        }
        return new String[]{s1, stringBuffer0.toString()};
    }

    public static String IIllll(String s) {
    }

    static String O000000000(String s) {
        StringBuffer stringBuffer0 = new StringBuffer(s);
        for(int v = 0; v < stringBuffer0.length(); ++v) {
            if(Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stringBuffer0.charAt(v))) {
                stringBuffer0.setCharAt(v, ' ');
            }
        }
        return stringBuffer0.toString();
    }

    public static boolean O0000000000(String s) {
    }

    static boolean Wwwwwwwwwwwww(String s, String s1) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char c) {
        return c <= 0xFF && (Utils.aZg[c]) || (Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(c)) || c >= 0x300 && c <= 0x36F || c >= 0x203F && c <= 0x2040;
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char c) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char c) {
        if(c <= 0x1F || c == 0x7F) {
            switch(c) {
                case 9: 
                case 10: 
                case 13: {
                    return false;
                }
                default: {
                    return true;
                }
            }
        }
        return false;
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, boolean z1) {
    }

    private static void sf() {
    }
}

