package com.loc;

import java.util.ArrayList;
import java.util.List;

public final class cx {
    public static final class a implements cv {
        private int a;
        private int b;
        private int c;

        a(int v, int v1, int v2) {
            this.a = v;
            this.b = v1;
            this.c = v2;
        }

        @Override  // com.loc.cv
        public final long a() {
        }

        @Override  // com.loc.cv
        public final int b() {
        }
    }

    public static final class b implements cv {
        private long a;
        private int b;

        b(long v, int v1) {
            this.a = v;
            this.b = v1;
        }

        @Override  // com.loc.cv
        public final long a() {
        }

        @Override  // com.loc.cv
        public final int b() {
            return this.b;
        }
    }

    public static long a(int v, int v1) {
    }

    public static short a(long v) {
    }

    public static void a(List list0) {
    }

    public static short b(long v) {
        short v1;
        Class class0 = cx.class;
        synchronized(class0) {
            v1 = cw.a().b(v);
        }
        return v1;
    }

    public static void b(List list0) {
        Class class0 = cx.class;
        __monitor_enter(class0);
        if(list0 != null) {
            try {
                if(!list0.isEmpty()) {
                    ArrayList arrayList0 = new ArrayList(list0.size());
                    for(Object object0: list0) {
                        arrayList0.add(new b(((dh)object0).a, ((dh)object0).c));
                    }
                    cw.a().b(arrayList0);
                    goto label_15;
                }
                goto label_17;
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
        label_15:
            __monitor_exit(class0);
            return;
        }
    label_17:
        __monitor_exit(class0);
    }
}

