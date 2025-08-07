package org.objectweb.asm;

public final class Handle {
    final int a;
    final String b;
    final String c;
    final String d;
    final boolean e;

    public Handle(int v, String s, String s1, String s2) {
        this(v, s, s1, s2, v == 9);
    }

    public Handle(int v, String s, String s1, String s2, boolean z) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getDesc() {
    }

    public String getName() {
        return this.c;
    }

    public String getOwner() {
        return this.b;
    }

    public int getTag() {
        return this.a;
    }

    @Override
    public int hashCode() {
    }

    public boolean isInterface() {
    }

    @Override
    public String toString() {
    }
}

