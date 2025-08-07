package com.loc;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public abstract class bx {
    bz a;
    private ByteBuffer b;

    bx(int v) {
        this.b = ByteBuffer.allocate(v);
        this.b.order(ByteOrder.LITTLE_ENDIAN);
        this.a = new bz(this.b);
    }

    public final bx a() {
    }
}

