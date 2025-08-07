package com.amazonaws.util;

interface Codec {
    byte[] decode(byte[] arg1, int arg2);

    byte[] encode(byte[] arg1);
}

