package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitArray;

abstract class Token {
    static final Token EMPTY;
    private final Token previous;

    static {
        Token.EMPTY = new SimpleToken(null, 0, 0);
    }

    Token(Token token0) {
    }

    final Token add(int v, int v1) {
    }

    final Token addBinaryShift(int v, int v1) {
        return new BinaryShiftToken(this, v, v1);
    }

    abstract void appendTo(BitArray arg1, byte[] arg2);

    final Token getPrevious() {
        return this.previous;
    }
}

