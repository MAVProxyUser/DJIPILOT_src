package org.objectweb.asm;

class Frame {
    static final int[] a;
    Label b;
    int[] c;
    int[] d;
    private int[] e;
    private int[] f;
    int g;
    private int h;
    private int[] i;

    static {
        int[] arr_v = new int[202];
        for(int v = 0; v < 202; ++v) {
            arr_v[v] = "EFFFFFFFFGGFFFGGFFFEEFGFGFEEEEEEEEEEEEEEEEEEEEDEDEDDDDDCDCDEEEEEEEEEEEEEEEEEEEEBABABBBBDCFFFGGGEDCDCDCDCDCDCDCDCDCDCEEEEDDDDDDDCDCDCEFEFDDEEFFDEDEEEBDDBBDDDDDDCCCCCCCCEFEDDDCDCDEEEEEEEEEEFEEEEEEDDEEDDEE".charAt(v) - 69;
        }
        Frame.a = arr_v;
    }

    static void _clinit_() {
    }

    private int a() {
    }

    private int a(int v) {
    }

    private int a(ClassWriter classWriter0, int v) {
    }

    private static int a(ClassWriter classWriter0, int v, Object[] arr_object, int[] arr_v) {
    }

    private void a(int v, int v1) {
        if(this.e == null) {
            this.e = new int[10];
        }
        int v2 = this.e.length;
        if(v >= v2) {
            int[] arr_v = new int[Math.max(v + 1, v2 * 2)];
            System.arraycopy(this.e, 0, arr_v, 0, v2);
            this.e = arr_v;
        }
        this.e[v] = v1;
    }

    private void a(String s) {
        int v = s.charAt(0);
        if(v == 40) {
            this.c((Type.getArgumentsAndReturnSizes(s) >> 2) - 1);
            return;
        }
        switch(v) {
            case 68: 
            case 74: {
                this.c(2);
                return;
            }
            default: {
                this.c(1);
                return;
            }
        }
    }

    private void a(ClassWriter classWriter0, String s) {
    }

    private static boolean a(ClassWriter classWriter0, int v, int[] arr_v, int v1) {
    }

    void a(int v, int v1, ClassWriter classWriter0, Item item0) {
    }

    final void a(ClassWriter classWriter0, int v, Object[] arr_object, int v1, Object[] arr_object1) {
        for(int v2 = Frame.a(classWriter0, v, arr_object, this.c); v2 < arr_object.length; ++v2) {
            this.c[v2] = 0x1000000;
        }
        int v4 = 0;
        for(int v3 = 0; v3 < v1; ++v3) {
            if(arr_object1[v3] == Opcodes.LONG || arr_object1[v3] == Opcodes.DOUBLE) {
                ++v4;
            }
        }
        this.d = new int[v4 + v1];
        Frame.a(classWriter0, v1, arr_object1, this.d);
        this.g = 0;
        this.h = 0;
    }

    final void a(ClassWriter classWriter0, int v, Type[] arr_type, int v1) {
    }

    final boolean a(ClassWriter classWriter0, Frame frame0, int v) {
    }

    private static int b(ClassWriter classWriter0, String s) {
    }

    private void b(int v) {
        if(this.f == null) {
            this.f = new int[10];
        }
        int v1 = this.f.length;
        int v2 = this.g;
        if(v2 >= v1) {
            int[] arr_v = new int[Math.max(v2 + 1, v1 * 2)];
            System.arraycopy(this.f, 0, arr_v, 0, v1);
            this.f = arr_v;
        }
        int v3 = this.g;
        this.g = v3 + 1;
        this.f[v3] = v;
        int v4 = this.b.f + this.g;
        if(v4 > this.b.g) {
            this.b.g = v4;
        }
    }

    final void b(Frame frame0) {
    }

    private void c(int v) {
    }

    private void d(int v) {
        if(this.i == null) {
            this.i = new int[2];
        }
        int v1 = this.i.length;
        int v2 = this.h;
        if(v2 >= v1) {
            int[] arr_v = new int[Math.max(v2 + 1, v1 * 2)];
            System.arraycopy(this.i, 0, arr_v, 0, v1);
            this.i = arr_v;
        }
        int v3 = this.h;
        this.h = v3 + 1;
        this.i[v3] = v;
    }
}

