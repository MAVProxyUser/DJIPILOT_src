package com.drew.lang;

public class ByteConvert {
    public static int Illllllllllllllllll(byte[] arr_b) {
        return arr_b[3] << 24 & 0xFF000000 | (arr_b[0] & 0xFF | arr_b[1] << 8 & 0xFF00 | arr_b[2] << 16 & 0xFF0000);
    }

    public static int Illlllllllllllllllll(byte[] arr_b) {
        return arr_b[3] & 0xFF | (arr_b[0] << 24 & 0xFF000000 | arr_b[1] << 16 & 0xFF0000 | arr_b[2] << 8 & 0xFF00);
    }
}

