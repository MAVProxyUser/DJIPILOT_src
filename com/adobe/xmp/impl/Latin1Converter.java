package com.adobe.xmp.impl;

import java.io.UnsupportedEncodingException;

public class Latin1Converter {
    private static final int aYB;
    private static final int aYH;

    public static ByteBuffer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0) {
    }

    private static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte b) {
        if((b & 0xFF) >= 0x80) {
            switch(b & 0xFF) {
                case 0x81: 
                case 0x8D: 
                case 0x8F: 
                case 0x90: 
                case 0x9D: {
                    return new byte[]{0x20};
                }
                default: {
                    try {
                        return new String(new byte[]{b}, "cp1252").getBytes("UTF-8");
                    }
                    catch(UnsupportedEncodingException unused_ex) {
                        return new byte[]{b};
                    }
                }
            }
        }
        return new byte[]{b};
    }
}

