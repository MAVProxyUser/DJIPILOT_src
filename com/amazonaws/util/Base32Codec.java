package com.amazonaws.util;

class Base32Codec extends AbstractBase32Codec {
    static class LazyHolder {
        private static final byte[] DECODED;

        static {
        }

        static byte[] access$000() {
            return LazyHolder.DECODED;
        }

        private static byte[] decodeTable() {
        }
    }

    private static final int OFFSET;
    private static final int OFFSET_OF_2;

    private static byte[] alphabets() {
    }

    @Override  // com.amazonaws.util.AbstractBase32Codec
    protected int pos(byte b) {
    }
}

