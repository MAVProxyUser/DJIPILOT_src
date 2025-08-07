package com.amazonaws.util;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CodecUtils extends Enum {
    private static final CodecUtils[] $VALUES;

    static {
        CodecUtils.$VALUES = new CodecUtils[0];
    }

    private CodecUtils(String s, int v) {
        super(s, v);
    }

    static int sanitize(String s, byte[] arr_b) {
        char[] arr_c = s.toCharArray();
        int v1 = 0;
        for(int v = 0; v < arr_b.length; ++v) {
            int v2 = arr_c[v];
            switch(v2) {
                case 10: 
                case 13: 
                case 0x20: {
                    break;
                }
                default: {
                    if(v2 <= 0x7F) {
                        arr_b[v1] = (byte)v2;
                        ++v1;
                        break;
                    }
                    throw new IllegalArgumentException("Invalid character found at position " + v + " for " + s);
                }
            }
        }
        return v1;
    }

    static void sanityCheckLastPos(int v, int v1) {
    }

    public static byte[] toBytesDirect(String s) {
    }

    public static String toStringDirect(byte[] arr_b) {
    }

    public static CodecUtils valueOf(String s) {
        return (CodecUtils)Enum.valueOf(CodecUtils.class, s);
    }

    public static CodecUtils[] values() {
    }
}

