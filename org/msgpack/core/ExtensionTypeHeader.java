package org.msgpack.core;

public class ExtensionTypeHeader {
    private final int length;
    private final byte type;

    public ExtensionTypeHeader(byte b, int v) {
        Preconditions.checkArgument(v >= 0, "length must be >= 0");
        this.type = b;
        this.length = v;
    }

    public static byte checkedCastToByte(int v) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getLength() {
        return this.length;
    }

    public byte getType() {
    }

    @Override
    public int hashCode() {
        return (this.type + 0x1F) * 0x1F + this.length;
    }

    @Override
    public String toString() {
    }
}

