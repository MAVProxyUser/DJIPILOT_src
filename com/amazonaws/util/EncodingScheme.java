package com.amazonaws.util;

public interface EncodingScheme {
    byte[] decode(String arg1);

    String encodeAsString(byte[] arg1);
}

