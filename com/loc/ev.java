package com.loc;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;

public class ev {
    ByteBuffer a;
    int b;
    static final Charset c;
    int d;
    int[] e;
    int f;
    boolean g;
    boolean h;
    int i;
    int[] j;
    int k;
    int l;
    boolean m;
    CharsetEncoder n;
    ByteBuffer o;
    static final boolean p;

    static {
    }

    private ev() {
        this.d = 1;
        this.e = null;
        this.f = 0;
        this.g = false;
        this.h = false;
        this.j = new int[16];
        this.k = 0;
        this.l = 0;
        this.m = false;
        this.n = ev.c.newEncoder();
        this.b = 0x400;
        this.a = ev.d(0x400);
    }

    public ev(ByteBuffer byteBuffer0) {
    }

    private void a(short v) {
    }

    public final int a() {
        if(this.g) {
            this.g = false;
            this.f(this.l);
            return this.d();
        }
        throw new AssertionError("FlatBuffers: endVector called without startVector");
    }

    public int a(CharSequence charSequence0) {
    }

    public final ev a(ByteBuffer byteBuffer0) {
        this.a = byteBuffer0;
        this.a.clear();
        this.a.order(ByteOrder.LITTLE_ENDIAN);
        this.d = 1;
        this.b = this.a.capacity();
        this.f = 0;
        this.g = false;
        this.h = false;
        this.i = 0;
        this.k = 0;
        this.l = 0;
        return this;
    }

    public final void a(byte b) {
        this.c(1, 0);
        int v = this.b - 1;
        this.b = v;
        this.a.put(v, b);
    }

    public final void a(int v) {
    }

    public final void a(int v, byte b) {
    }

    public final void a(int v, int v1) {
        if((this.m) || v1 != 0) {
            this.g(v1);
            this.h(v);
        }
    }

    public final void a(int v, int v1, int v2) {
    }

    public final void a(int v, long v1) {
    }

    public final void a(int v, short v1) {
    }

    public final void a(boolean z) {
    }

    public final int b() {
        int v7;
        if(this.e != null && (this.g)) {
            this.g(0);
            int v = this.d();
            for(int v1 = this.f - 1; v1 >= 0; --v1) {
                this.a(((short)(this.e[v1] == 0 ? 0 : v - this.e[v1])));
            }
            this.a(((short)(v - this.i)));
            this.a(((short)((this.f + 2) * 2)));
            int v2 = 0;
            while(v2 < this.k) {
                int v3 = this.a.capacity() - this.j[v2];
                int v4 = this.b;
                int v5 = this.a.getShort(v3);
                if(v5 == this.a.getShort(v4)) {
                    int v6 = 2;
                    while(v6 < v5) {
                        if(this.a.getShort(v3 + v6) != this.a.getShort(v4 + v6)) {
                            goto label_23;
                        }
                        v6 += 2;
                    }
                    v7 = this.j[v2];
                    goto label_26;
                }
            label_23:
                ++v2;
            }
            v7 = 0;
        label_26:
            if(v7 == 0) {
                int v8 = this.k;
                int[] arr_v = this.j;
                if(v8 == arr_v.length) {
                    this.j = Arrays.copyOf(arr_v, v8 * 2);
                }
                int v9 = this.k;
                this.k = v9 + 1;
                this.j[v9] = this.d();
                this.a.putInt(this.a.capacity() - v, this.d() - v);
            }
            else {
                this.b = this.a.capacity() - v;
                this.a.putInt(this.b, v7 - v);
            }
            this.g = false;
            return v;
        }
        throw new AssertionError("FlatBuffers: endObject called without startObject");
    }

    public final void b(int v) {
    }

    public final void b(int v, int v1) {
    }

    private void c(int v, int v1) {
        if(v > this.d) {
            this.d = v;
        }
        int v2 = -(this.a.capacity() - this.b + v1) & v - 1;
        while(this.b < v2 + v + v1) {
            int v3 = this.a.capacity();
            ByteBuffer byteBuffer0 = this.a;
            int v4 = byteBuffer0.capacity();
            if((0xC0000000 & v4) == 0) {
                byteBuffer0.position(0);
                ByteBuffer byteBuffer1 = ev.d(v4 << 1);
                byteBuffer1.position((v4 << 1) - v4);
                byteBuffer1.put(byteBuffer0);
                this.a = byteBuffer1;
                this.b += this.a.capacity() - v3;
                continue;
            }
            throw new AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
        }
        this.e(v2);
    }

    public final void c(int v) {
    }

    public final byte[] c() {
    }

    private int d() {
        return this.a.capacity() - this.b;
    }

    private static ByteBuffer d(int v) {
        ByteBuffer byteBuffer0 = ByteBuffer.allocate(v);
        byteBuffer0.order(ByteOrder.LITTLE_ENDIAN);
        return byteBuffer0;
    }

    private void e() {
        if(!this.g) {
            return;
        }
        throw new AssertionError("FlatBuffers: object serialization must not be nested.");
    }

    private void e(int v) {
    }

    private void f(int v) {
    }

    private void g(int v) {
    }

    private void h(int v) {
    }
}

