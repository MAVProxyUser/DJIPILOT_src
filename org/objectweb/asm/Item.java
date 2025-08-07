package org.objectweb.asm;

final class Item {
    int a;
    int b;
    int c;
    long d;
    String g;
    String h;
    String i;
    int j;
    Item k;

    Item() {
    }

    Item(int v) {
    }

    Item(int v, Item item0) {
        this.a = v;
        this.b = item0.b;
        this.c = item0.c;
        this.d = item0.d;
        this.g = item0.g;
        this.h = item0.h;
        this.i = item0.i;
        this.j = item0.j;
    }

    void a(double f) {
        this.b = 6;
        this.d = Double.doubleToRawLongBits(f);
        this.j = 0x7FFFFFFF & this.b + ((int)f);
    }

    void a(float f) {
    }

    void a(int v) {
    }

    void a(int v, int v1) {
    }

    void a(int v, String s, String s1, String s2) {
    }

    void a(long v) {
    }

    void a(String s, String s1, int v) {
    }

    boolean a(Item item0) {
        switch(this.b) {
            case 3: 
            case 4: {
                return item0.c == this.c;
            }
            case 12: {
                return (item0.g.equals(this.g)) && (item0.h.equals(this.h));
            }
            case 18: {
                return item0.d == this.d && (item0.g.equals(this.g)) && (item0.h.equals(this.h));
            }
            case 1: 
            case 7: 
            case 8: 
            case 16: 
            case 30: {
                return item0.g.equals(this.g);
            }
            case 0x1F: {
                return item0.c == this.c && (item0.g.equals(this.g));
            }
            case 5: 
            case 6: 
            case 0x20: {
                return item0.d == this.d;
            }
            default: {
                return (item0.g.equals(this.g)) && (item0.h.equals(this.h)) && (item0.i.equals(this.i));
            }
        }
    }
}

